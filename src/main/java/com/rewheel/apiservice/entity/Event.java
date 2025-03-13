package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "events")
public class Event extends BaseEntity{
    private String name;
    private String description;
    private String location;
    private String points_reward;
    private Date start_date;
    private Date end_date;
    private String image_url;

    @ManyToOne
    @JoinColumn(name = "suscription_uuid", referencedColumnName = "uuid")
    private Suscription suscription;

}
