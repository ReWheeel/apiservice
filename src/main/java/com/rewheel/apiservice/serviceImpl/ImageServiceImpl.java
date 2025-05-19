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

    public String uploadImage(byte[] imageBytes, String imageName, String imageType, String userId) {
        try {
            String fileName = imageName;

            WebClient client = WebClient.builder()
                    .baseUrl(supabaseUrl + "/storage/v1/object")
                    .defaultHeader("Authorization", "Bearer " + supabaseKey)
                    .defaultHeader("apikey", supabaseKey)
                    .build();

            String path = supabaseBucket + "/" + userId + "/" + fileName;

            System.out.println("Uploading image:");
            System.out.println("Supabase URL: " + supabaseUrl);
            System.out.println("Bucket: " + supabaseBucket);
            System.out.println("Path: " + path);
            System.out.println("Image type: " + imageType);
//            System.out.println("File exists: " + Files.exists(Paths.get(imagePath)));
//            System.out.println("File size: " + Files.size(Paths.get(imagePath)));

            client.put()
                    .uri("/" + path)
                    .contentType(MediaType.parseMediaType(imageType))
                    .bodyValue(imageBytes)
                    .retrieve()
                    .toBodilessEntity()
                    .block();

            return supabaseUrl + "/storage/v1/object/public/" + path;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error uploading image: " + e.getMessage(), e);
        }
    }

}
