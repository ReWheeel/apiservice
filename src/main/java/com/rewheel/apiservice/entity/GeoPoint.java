package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="geo_points")
public class GeoPoint extends BaseEntity {

    private Double latitude;
    private Double longitude;

    private Integer position;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_uuid")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Route route;
}