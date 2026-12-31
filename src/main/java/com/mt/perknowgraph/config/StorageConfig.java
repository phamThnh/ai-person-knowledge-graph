package com.mt.perknowgraph.config;

import com.mt.perknowgraph.exception.FileStorageException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class StorageConfig {
    @Value("${app.uppload.dir:./data/upload}")
    private String uploadDir;

    //: Tự động tạo thư mục ./data/uploads nếu chưa tồn tại.
    @PostConstruct
    public void init() {
        try {
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            if(!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            else System.out.println("Thư mục đã tồn tại: "+ uploadPath);
        } catch (IOException e) {
            throw new FileStorageException("Không thể khởi tạo thư mục lưu trữ file: " + uploadDir);
        }
    }
}
