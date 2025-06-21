package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.exception.ErrorDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import static com.rewheel.apiservice.common.ApiConstant.IMAGE_BASE_PATH;

import java.io.IOException;


@Tag(name = "Images", description = "Profile photos")
@RestController
@RequestMapping(IMAGE_BASE_PATH)
@RequiredArgsConstructor
public class ImageController {
     private final ImageService imageService;

     @Operation(summary = "Upload a profile photo and get its URL")
     @ApiResponse(responseCode = "200", description = "OK")
     @ApiResponse(responseCode = "503", description = "Supabase is not configured", content = @Content(schema = @Schema(implementation = ErrorDetails.class)))
     @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
     public ResponseEntity<String> uploadImage(@RequestParam("image") MultipartFile image,
                                               @AuthenticationPrincipal User user) throws IOException {
         return ResponseEntity.ok(imageService.uploadImage(image.getBytes(), image.getContentType(), user.getUuid()));
     }
}
