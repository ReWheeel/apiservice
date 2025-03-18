package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "rewards")
@Table(name = "businesses")
public class Business extends BaseEntity {
    private String name;
    private String email;
    private String category;
    private String location;
    private String phone;
    private String website;
    private Boolean status;

    @OneToMany(mappedBy = "business", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reward> rewards;

}
