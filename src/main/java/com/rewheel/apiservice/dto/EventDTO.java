package com.rewheel.apiservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.rewheel.apiservice.entity.Suscription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventDTO {
    private UUID uuid;
    private String name;
    private String description;
    @Schema(description = "JSON text with the points of the route", example = "[{\"lat\":19.7045,\"lng\":-101.192}]")
    private String location;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private String place_name;
    private BigInteger points;
    private Date start_date;
    private Date end_date;
    private String image_url;
    @Schema(description = "Plan the event belongs to, required to create it")
    private UUID suscription_uuid = null;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private SuscriptionDTO suscription = null;

}
