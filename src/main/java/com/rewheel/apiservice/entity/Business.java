package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "businesses")
public class Business extends BaseEntity {
    private String name;
    private String email;
    private String category;
    private String location;
    private String phone;
    private String website;
    private Boolean status;

    @OneToMany(mappedBy = "rewards", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reward> rewards;

}
