package com.rewheel.apiservice.common;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseEntity {
    // ! IMPORTANT
    // ! I did some research in various repositories
    // ! and their best practices, and there was always a "base" for the entities
    // ! and  I had noticed was that the uuid and timestamps are repeated
    // ! in most models, so that's why I created this file.
    // ! 1 I hope it's okay, if not, please let me know.
    // !  @itsDragon99 (Oliver)

    @Id
    @GeneratedValue
    private UUID uuid;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
