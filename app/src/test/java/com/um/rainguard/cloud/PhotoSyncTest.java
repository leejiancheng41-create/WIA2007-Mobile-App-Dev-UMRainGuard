package com.um.rainguard.cloud;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/** Two phones and one cloud, all in memory. */
public class PhotoSyncTest {
    private final Cloud cloud = new Cloud();
    private final Phone student = new Phone();
    private final Phone admin = new Phone();

    @Test
    public void photoReachesTheOtherPhoneOnce() throws IOException {
        student.photos.put("r1", "my-photo");
        admin.photos.put("r1", "");
        PhotoSync send = new PhotoSync(student, cloud);
        PhotoSync receive = new PhotoSync(admin, cloud);
        assertEquals(1, send.sync());
        assertEquals(1, receive.sync());
        assertEquals("saved:small my-photo", admin.photos.get("r1"));
        assertEquals("my-photo", student.photos.get("r1"));
        assertEquals(0, send.sync());
        assertEquals(0, receive.sync());
        assertEquals(1, cloud.uploads);
    }

    @Test
    public void reportWithoutPhotoMovesNothing() throws IOException {
        student.photos.put("r1", "");
        assertEquals(0, new PhotoSync(student, cloud).sync());
        assertTrue(cloud.photos.isEmpty());
    }

    @Test
    public void unreadablePhotoIsSkippedAndDoesNotBlockTheNext() throws IOException {
        student.photos.put("r1", "gone");
        student.photos.put("r2", "good");
        PhotoSync sync = new PhotoSync(student, cloud);
        assertEquals(1, sync.sync());
        assertEquals(0, sync.sync());
        assertEquals(1, student.failedReads);
        assertEquals("small good", cloud.photos.get("r2"));
    }

    @Test
    public void brokenDownloadIsSkipped() throws IOException {
        cloud.photos.put("r1", "broken");
        cloud.photos.put("r2", "ok");
        admin.photos.put("r1", "");
        admin.photos.put("r2", "");
        assertEquals(1, new PhotoSync(admin, cloud).sync());
        assertEquals("", admin.photos.get("r1"));
        assertEquals("saved:ok", admin.photos.get("r2"));
    }

    @Test
    public void uploadIsTriedAgainAfterTheInternetReturns() throws IOException {
        student.photos.put("r1", "my-photo");
        PhotoSync sync = new PhotoSync(student, cloud);
        cloud.offline = true;
        try {
            sync.sync();
            fail("Expected the upload to fail.");
        } catch (IOException expected) {
            assertTrue(cloud.photos.isEmpty());
        }
        cloud.offline = false;
        assertEquals(1, sync.sync());
    }

    @Test
    public void longListIsSentInSmallRounds() throws IOException {
        for (int i = 0; i < 6; i++) student.photos.put("r" + i, "photo" + i);
        PhotoSync sync = new PhotoSync(student, cloud);
        assertEquals(PhotoSync.MAX_PER_ROUND, sync.sync());
        assertEquals(6 - PhotoSync.MAX_PER_ROUND, sync.sync());
        assertEquals(6, cloud.photos.size());
    }

    private static final class Phone implements PhotoSync.Phone {
        final Map<String, String> photos = new LinkedHashMap<>();
        int failedReads;

        @Override
        public Map<String, String> photos() {
            return new LinkedHashMap<>(photos);
        }

        @Override
        public String encode(String address) throws IOException {
            if (address.equals("gone")) {
                failedReads++;
                throw new IOException("gone");
            }
            return "small " + address;
        }

        @Override
        public void save(String key, String encoded) throws IOException {
            if (encoded.equals("broken")) throw new IOException("broken");
            photos.put(key, "saved:" + encoded);
        }
    }

    private static final class Cloud implements PhotoSync.Cloud {
        final Map<String, String> photos = new HashMap<>();
        boolean offline;
        int uploads;

        @Override
        public Set<String> photoKeys() {
            return photos.keySet();
        }

        @Override
        public String downloadPhoto(String key) {
            return photos.get(key);
        }

        @Override
        public void uploadPhoto(String key, String encoded) throws IOException {
            if (offline) throw new IOException("offline");
            uploads++;
            photos.put(key, encoded);
        }
    }
}
