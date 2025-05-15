package com.rewheel.apiservice.dto;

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
    private String location;
    private String place_name;
    private BigInteger points;
    private Date start_date;
    private Date end_date;
    private String image_url;
    private UUID suscription_uuid = null;
    private SuscriptionDTO suscription = null;

}
