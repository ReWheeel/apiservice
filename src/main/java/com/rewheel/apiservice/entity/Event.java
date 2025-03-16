package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor

@Table(name = "events")
public class Event extends BaseEntity{
    private String name;
    private String description;
    private String location;
    private BigInteger points_reward;
    private Date start_date;
    private Date end_date;
    private String image_url;

    @ManyToOne
    @JoinColumn(name = "suscription_uuid", referencedColumnName = "uuid")
    private Suscription suscription;


}
