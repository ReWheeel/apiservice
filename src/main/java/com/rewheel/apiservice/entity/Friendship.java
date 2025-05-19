package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;
import com.rewheel.apiservice.enums.FriendshipStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "friendships")
@Getter
public class Friendship extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private FriendshipStatus status;

    @Column(name = "status_detail", nullable = true)
    private String statusDetail;

    @ManyToOne
    @JoinColumn(name = "user_uuid", referencedColumnName = "uuid")
    private User user;

    @ManyToOne
    @JoinColumn(name = "friend_uuid", referencedColumnName = "uuid")
    private User friend;

}
