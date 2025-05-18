package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.LocationDTO;
import com.rewheel.apiservice.service.MapService;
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
        ResponseEntity<LocationDTO> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, LocationDTO.class);

        LocationDTO location = response.getBody();
        if (location != null) {
            return location.getDisplay_name();
        } else {
            throw new RuntimeException("Location not found");
        }
    }

}



