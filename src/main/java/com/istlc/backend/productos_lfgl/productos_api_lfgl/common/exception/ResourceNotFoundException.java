package com.istlc.backend.productos_lfgl.productos_api_lfgl.common.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}