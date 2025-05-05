package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.service.ImageService;
import com.rewheel.apiservice.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static com.rewheel.apiservice.common.ApiConstant.IMAGE_BASE_PATH;

@RestController
@RequestMapping(IMAGE_BASE_PATH)
@RequiredArgsConstructor
public class ImageController {
     private final ImageService imageService;
     private final JwtService jwtService;

     @PostMapping("/upload")
     public ResponseEntity<String> uploadImage(@RequestParam("image") MultipartFile image,
                                               @RequestHeader("Authorization") String token) {
         String userUUID = jwtService.extractUsername(token.substring(7));
         String imagePath = imageService.uploadImage(image.getOriginalFilename(), image.getName(), image.getContentType(), userUUID);
         return ResponseEntity.ok(imagePath);
     }
}
