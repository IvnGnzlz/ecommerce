package com.ecommerce.demo.storage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix="storage.s3")
public class StorageProperties {

    private String bucket;
    private String endpoint;
    private String region;
    private String accessKey;
    private String secretKey;
}
