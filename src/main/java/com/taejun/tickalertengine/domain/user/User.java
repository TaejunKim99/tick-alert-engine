package com.taejun.tickalertengine.domain.user;

import com.taejun.tickalertengine.domain.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "users",
        indexes = {
            @Index(name = "ux_users_email", columnList = "email", unique = true)
        })
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255, unique = true)
    private String email;

    protected User() {}

    public User(String email) {
        this.email = email;
    }

}
