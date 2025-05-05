package com.rewheel.apiservice.service;

public interface ImageService {
    String uploadImage(String imagePath, String imageName, String imageType, String userUUID);
}
