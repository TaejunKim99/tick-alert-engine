package com.taejun.tickalertengine.infra.persistence.user;

import com.taejun.tickalertengine.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
