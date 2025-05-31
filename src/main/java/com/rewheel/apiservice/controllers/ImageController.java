package com.rewheel.apiservice.controllers;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import static com.rewheel.apiservice.common.ApiConstant.IMAGE_BASE_PATH;

import java.io.IOException;


@RestController
@RequestMapping(IMAGE_BASE_PATH)
@RequiredArgsConstructor
public class ImageController {
     private final ImageService imageService;

     @PostMapping("/upload")
     public ResponseEntity<String> uploadImage(@RequestParam("image") MultipartFile image,
                                               @AuthenticationPrincipal User user) throws IOException {
         return ResponseEntity.ok(imageService.uploadImage(image.getBytes(), image.getContentType(), user.getUuid()));
     }
}
