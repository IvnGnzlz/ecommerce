package com.ecommerce.demo.storage.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.demo.common.exception.StorageException;
import com.ecommerce.demo.storage.config.StorageProperties;

import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
public class S3StorageService implements StorageService {

    private final S3Client s3Client;
    private final StorageProperties properties;

    @Override
    public String upload(MultipartFile file) {

        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(properties.getBucket())
                    .key(fileName)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));

            return fileName;
        } catch (Exception e) {
            e.printStackTrace();
            throw new StorageException("Error uploading file to MinIO", e);
        }
    }
    
    @Override
    public void delete(String fileName) {
        s3Client.deleteObject(
            DeleteObjectRequest.builder()
                .bucket(properties.getBucket())
                .key(fileName)
                .build()
        );
        
    }

}
