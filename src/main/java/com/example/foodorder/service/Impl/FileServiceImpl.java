package com.example.foodorder.service.Impl;

import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.foodorder.service.FileService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final String rootPath = "C:\\Users\\Admin\\Documents\\Project\\Food_Order_BE\\src\\main\\resources\\static";
    private Path root;
    private void init(String target) {
        try {
            root = Paths.get(rootPath + "\\" + target);
            if(Files.notExists(root)) {
                Files.createDirectories(root);
            }
        }catch (Exception e) {
            log.error("Error creating folder root: {}", e.getMessage(), e);
        }

    }

    @Override
    public boolean saveFile(MultipartFile file, String target) {

        try {
            init(target);
            Files.copy(file.getInputStream(),root.resolve(file.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (Exception e) {
            log.error("Error saving file: {}", e.getMessage(), e);
        }
        return false;
    }

    @Override
    public Resource loadFile(String fileName, String target) {

        try {
            init(target);
            Path file = root.resolve(fileName);
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read the file!");
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Error: " + e.getMessage());
        }
    }

    @Override
    public String uploadFile(MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return null;
            }
            String fileName = file.getOriginalFilename();
            if (saveFile(file, "uploads")) {
                return fileName;
            }
        } catch (Exception e) {
            log.error("Error uploading file: {}", e.getMessage(), e);
        }
        return null;
    }
}
