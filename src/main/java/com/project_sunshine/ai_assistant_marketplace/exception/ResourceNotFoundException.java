package com.project_sunshine.ai_assistant_marketplace.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resourceName, Long resourceId) {
        super(resourceName + " not found of Id:" + resourceId);
    }
}
