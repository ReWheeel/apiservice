package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigInteger;
import java.util.Map;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="routes")
public class Route extends BaseEntity {
    private String name;

    @Column(name = "distance_kilometers")
    private Double distanceKilometers;

    @Column(name = "duration_minutes")
    private Double durationMinutes;

//    private String start_point;
//    private String end_point;
    @Type(type = "jsonb")
    @Column(name="geo_points",columnDefinition = "jsonb")
    private String geoPoints;


    private BigInteger points;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_uuid" , referencedColumnName = "uuid", nullable = false)
    private User user;
}
