package com.taejun.tickalertengine.infra.persistence.alert;

import com.taejun.tickalertengine.domain.alert.Alert;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
}
