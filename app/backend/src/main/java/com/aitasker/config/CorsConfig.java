package com.aitasker.config;

import org.springframework.context.annotation.Configuration;

/**
 * CORS đã được cấu hình tập trung tại SecurityConfig.corsConfigurationSource()
 * (bao gồm cả preflight OPTIONS) để tránh xung đột hai bean CORS.
 */
@Configuration
public class CorsConfig {
}
