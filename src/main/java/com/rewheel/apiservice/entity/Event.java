package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name = "events")
public class Events extends BaseEntity{
    private String name;
    private String description;
    private String location;
    private String points_reward;
    private Date start_date;
    private Date end_date;
    private String image_url;

}
