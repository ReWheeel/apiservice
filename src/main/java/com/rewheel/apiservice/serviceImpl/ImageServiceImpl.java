package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.exception.InvalidArgument;
import com.rewheel.apiservice.service.ImageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.UUID;

@Service
public class ImageServiceImpl implements ImageService {

    private static final Map<String, String> EXTENSIONS = Map.of(
            "image/jpeg", "jpg",
            "image/png", "png",
            "image/webp", "webp"
    );

    @Value("${supabase.url}")
    private String supabaseUrl;

    @Value("${supabase.key}")
    private String supabaseKey;

    @Value("${supabase.bucket}")
    private String supabaseBucket;

    @Override
    public String uploadImage(byte[] imageBytes, String imageType, UUID userUuid) {
        String extension = imageType == null ? null : EXTENSIONS.get(imageType);
        if (extension == null) {
            throw new InvalidArgument("Only JPG, PNG and WEBP images are allowed");
        }
        if (supabaseUrl.isBlank() || supabaseKey.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Image storage is not configured");
        }

        // The file name is generated here, the one sent by the client is not trusted
        String path = supabaseBucket + "/" + userUuid + "/" + UUID.randomUUID() + "." + extension;
        try {
            RestClient.create().put()
                    .uri(supabaseUrl + "/storage/v1/object/" + path)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + supabaseKey)
                    .header("apikey", supabaseKey)
                    .contentType(MediaType.parseMediaType(imageType))
                    .body(imageBytes)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "The image could not be stored", e);
        }
        return supabaseUrl + "/storage/v1/object/public/" + path;
    }
}
