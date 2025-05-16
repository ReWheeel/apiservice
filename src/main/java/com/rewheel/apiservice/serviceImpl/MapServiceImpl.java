package com.rewheel.apiservice.serviceImpl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rewheel.apiservice.entity.maps.LocationResponse;
import com.rewheel.apiservice.service.MapService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class MapServiceImpl implements MapService {
    private final RestTemplate restTemplate = new RestTemplate();

    public String getLocationName(double lat, double lon) {
        String url = String.format("https://nominatim.openstreetmap.org/reverse?lat=%f&lon=%f&format=json", lat, lon);

        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "SpringBootApp");

        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<LocationResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, LocationResponse.class);

        LocationResponse location = response.getBody();
        if (location != null) {
            return location.getDisplay_name();
        } else {
            throw new RuntimeException("No se pudo obtener la ubicación");
        }
    }

}



