package com.um.rainguard.cloud;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Base64;

import com.um.rainguard.data.model.Report;
import com.um.rainguard.database.RainGuardDatabase;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/** The photos on this phone. Call from a background thread only. */
final class PhotoFiles implements PhotoSync.Phone {
    /** Added to the report id for the photo of the finished repair. */
    static final String COMPLETION = "_done";
    private static final int LONGEST_SIDE = 1024;
    private static final int MAX_BYTES = 350_000;

    private final Context context;
    private final RainGuardDatabase db;

    PhotoFiles(Context context, RainGuardDatabase db) {
        this.context = context;
        this.db = db;
    }

    @Override
    public Map<String, String> photos() {
        Map<String, String> photos = new LinkedHashMap<>();
        for (Report report : db.cloudDao().allReports()) {
            if (!RoomStore.isShared(report.reportId)) continue;
            photos.put(report.reportId, report.photoUri == null ? "" : report.photoUri);
            photos.put(report.reportId + COMPLETION,
                    report.completionPhotoUri == null ? "" : report.completionPhotoUri);
        }
        return photos;
    }

    /** Saving the photo again also removes hidden details such as the GPS position. */
    @Override
    public String encode(String address) throws IOException {
        Uri uri = Uri.parse(address);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try (InputStream in = open(uri)) {
                BitmapFactory.decodeStream(in, null, options);
            }
            int longest = Math.max(options.outWidth, options.outHeight);
            if (longest <= 0) throw new IOException("Not a photo.");
            options.inSampleSize = 1;
            while (longest / (options.inSampleSize * 2) >= LONGEST_SIDE) options.inSampleSize *= 2;
            options.inJustDecodeBounds = false;
            Bitmap photo;
            try (InputStream in = open(uri)) {
                photo = BitmapFactory.decodeStream(in, null, options);
            }
            if (photo == null) throw new IOException("Not a photo.");

            Matrix change = new Matrix();
            float scale = Math.min(1f, (float) LONGEST_SIDE / Math.max(photo.getWidth(), photo.getHeight()));
            change.postScale(scale, scale);
            change.postRotate(rotation(uri));
            Bitmap small = Bitmap.createBitmap(photo, 0, 0, photo.getWidth(), photo.getHeight(), change, true);
            for (int quality = 75; quality >= 30; quality -= 15) {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                small.compress(Bitmap.CompressFormat.JPEG, quality, out);
                if (out.size() <= MAX_BYTES) return Base64.encodeToString(out.toByteArray(), Base64.NO_WRAP);
            }
            throw new IOException("The photo is too large.");
        } catch (SecurityException | OutOfMemoryError unavailable) {
            throw new IOException("The photo cannot be read.", unavailable);
        }
    }

    @Override
    public void save(String key, String encoded) throws IOException {
        byte[] bytes;
        try {
            bytes = Base64.decode(encoded, Base64.DEFAULT);
        } catch (IllegalArgumentException broken) {
            throw new IOException("Not a photo.", broken);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) throw new IOException("Not a photo.");

        File folder = new File(context.getFilesDir(), "report_photos");
        if (!folder.isDirectory() && !folder.mkdirs()) throw new IOException("No photo folder.");
        File file = new File(folder, "cloud_" + key + ".jpg");
        try (FileOutputStream out = new FileOutputStream(file)) {
            out.write(bytes);
        }
        String address = Uri.fromFile(file).toString();
        if (key.endsWith(COMPLETION)) {
            db.cloudDao().setCompletionPhoto(key.substring(0, key.length() - COMPLETION.length()), address);
        } else {
            db.cloudDao().setPhoto(key, address);
        }
    }

    private InputStream open(Uri uri) throws IOException {
        InputStream in = context.getContentResolver().openInputStream(uri);
        if (in == null) throw new FileNotFoundException("The photo is gone.");
        return in;
    }

    private int rotation(Uri uri) throws IOException {
        try (InputStream in = open(uri)) {
            switch (new ExifInterface(in).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    return 90;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    return 180;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    return 270;
                default:
                    return 0;
            }
        }
    }
}
