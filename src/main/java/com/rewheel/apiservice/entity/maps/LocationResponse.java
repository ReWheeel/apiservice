package com.rewheel.apiservice.entity.maps;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class LocationResponse {
    private String display_name;

    public LocationResponse() {}
}