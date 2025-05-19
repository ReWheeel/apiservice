package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import com.fasterxml.jackson.annotation.JsonIgnore;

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

    private BigInteger points;

    private String placeName;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "start_date")
    private Date startDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "end_date")
    private Date endDate;
    private String image_url;

    @ManyToOne
    @JoinColumn(name = "suscription_uuid", referencedColumnName = "uuid")
    private Suscription suscription;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @ToString.Exclude
    @JsonIgnore
    private List<UserEvent> userEvents;

}
