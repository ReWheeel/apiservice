package com.rewheel.apiservice.service;

public interface ImageService {
    String uploadImage(byte[] imageBytes, String imageName, String imageType, String userId);
}
