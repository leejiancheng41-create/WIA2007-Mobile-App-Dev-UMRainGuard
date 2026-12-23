package com.um.rainguard.cloud;

import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Shares report photos between phones. Photos are kept apart from the reports in the cloud, because
 * the reports are read every few seconds and must stay small. It has no Android code, so it can be
 * unit tested on a computer.
 */
final class PhotoSync {

    interface Phone {
        /** Photo key to its address on this phone, or "" when this phone does not have the photo. */
        Map<String, String> photos();

        /** A smaller copy of the photo as text. Fails when the photo cannot be read any more. */
        String encode(String address) throws IOException;

        /** Fails when the text is not a photo. */
        void save(String key, String encoded) throws IOException;
    }

    interface Cloud {
        Set<String> photoKeys() throws IOException;

        String downloadPhoto(String key) throws IOException;

        void uploadPhoto(String key, String encoded) throws IOException;
    }

    /** Photos moved in one round, so a long list cannot hold up the reports. */
    static final int MAX_PER_ROUND = 4;

    private final Phone phone;
    private final Cloud cloud;
    /** Photos that cannot be read. Trying them again every few seconds would not help. */
    private final Set<String> unreadable = new HashSet<>();

    PhotoSync(Phone phone, Cloud cloud) {
        this.phone = phone;
        this.cloud = cloud;
    }

    /** Returns how many photos were sent or received. */
    int sync() throws IOException {
        Map<String, String> here = phone.photos();
        if (here.isEmpty()) return 0;
        Set<String> there = cloud.photoKeys();
        int moved = 0;
        for (Map.Entry<String, String> photo : here.entrySet()) {
            if (moved == MAX_PER_ROUND) break;
            String key = photo.getKey();
            boolean onPhone = !photo.getValue().isEmpty();
            if (onPhone == there.contains(key) || unreadable.contains(key)) continue;
            if (onPhone) {
                String encoded;
                try {
                    encoded = phone.encode(photo.getValue());
                } catch (IOException gone) {
                    unreadable.add(key);
                    continue;
                }
                cloud.uploadPhoto(key, encoded);
            } else {
                String encoded = cloud.downloadPhoto(key);
                try {
                    phone.save(key, encoded);
                } catch (IOException notAPhoto) {
                    unreadable.add(key);
                    continue;
                }
            }
            moved++;
        }
        return moved;
    }
}
