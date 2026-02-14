package ru.kpfu.itis.snetkov.service;

import java.io.File;
import java.io.IOException;

public interface FileUploadService {
    String upload(File file) throws IOException;
}
