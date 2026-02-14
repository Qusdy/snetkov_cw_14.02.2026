package ru.kpfu.itis.snetkov.service.impl;

import com.cloudinary.Cloudinary;
import ru.kpfu.itis.snetkov.service.FileUploadService;
import ru.kpfu.itis.snetkov.util.CloudinaryUtil;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

public class FileUploadServiceImpl implements FileUploadService {
    private Cloudinary cloudinary;

    public FileUploadServiceImpl() {
        this.cloudinary = CloudinaryUtil.getInstance();
    }

    @Override
    public String upload(File file) throws IOException {
        return cloudinary.uploader().upload(file, new HashMap()).get("url").toString();
    }
}
