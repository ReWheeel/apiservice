package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.service.ImageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class ImageServiceImpl implements ImageService {
    @Value("${supabase.url}")
    private String supabaseUrl;

    @Value("${supabase.key}")
    private String supabaseKey;

    @Value("${supabase.bucket}")
    private String supabaseBucket;

    @Override
    public String uploadImage(String imagePath, String imageName, String imageType, String userId) {
        try {
            String fileName = imageName;

            WebClient client = WebClient.builder()
                    .baseUrl(supabaseUrl + "/storage/v1/object")
                    .defaultHeader("Authorization", "Bearer " + supabaseKey)
                    .defaultHeader("apikey", supabaseKey)
                    .build();

            String path = supabaseBucket + "/" + userId + "/" + fileName;

            client.put()
                    .uri("/" + path)
                    .contentType(MediaType.parseMediaType(imageType))
                    .bodyValue(Files.readAllBytes(Paths.get(imagePath)))
                    .retrieve()
                    .toBodilessEntity()
                    .block();

            return supabaseUrl + "/storage/v1/object/public/" + path;
        } catch (Exception e) {
            throw new RuntimeException("Error uploading image: " + e.getMessage(), e);
        }
    }
}
