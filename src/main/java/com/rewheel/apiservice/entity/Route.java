package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigInteger;
import java.util.List;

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


    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<GeoPoint> geoPoints;

    private BigInteger points;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_uuid" , referencedColumnName = "uuid", nullable = false)
    @ToString.Exclude 
    @JsonIgnore 
    private User user;
}
