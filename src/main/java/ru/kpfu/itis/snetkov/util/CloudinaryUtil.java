package ru.kpfu.itis.snetkov.util;

import com.cloudinary.Cloudinary;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CloudinaryUtil {
    private static Cloudinary cloudinary;

    public static String generateUuidFileName(String filename) {
        String uuid = UUID.randomUUID().toString();
        return uuid + "." + getFileExtension(filename);
    }

    private static String getFileExtension(String fileName) {
        if (fileName == null || fileName.lastIndexOf(".") == -1) {
            return "jpg";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    }

    public static Cloudinary getInstance() {
        if (cloudinary == null) {
            Map<String, String> config = new HashMap<>();
            config.put("cloud_name", System.getenv("CLOUD_NAME"));
            config.put("api_key", System.getenv("API_KEY"));
            config.put("api_secret", System.getenv("API_SECRET"));
            cloudinary = new Cloudinary(config);
        }
        return cloudinary;
    }
}