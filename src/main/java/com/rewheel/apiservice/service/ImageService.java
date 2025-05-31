package com.rewheel.apiservice.service;

import java.util.UUID;
public interface ImageService {
    String uploadImage(byte[] imageBytes, String imageType, UUID userUuid);
}
