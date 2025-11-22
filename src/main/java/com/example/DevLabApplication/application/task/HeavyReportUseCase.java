package com.example.DevLabApplication.application.task;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class HeavyReportUseCase {

    @Cacheable("heavyReport")
    public byte[] generateHeavyReport() {
        return new byte[100 * 1024 * 1024];
    }
}
