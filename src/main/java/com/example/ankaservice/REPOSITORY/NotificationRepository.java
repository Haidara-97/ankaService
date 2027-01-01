package com.example.ankaservice.REPOSITORY;

import com.example.ankaservice.ENTITY.Notification;
import com.example.ankaservice.ENUM.TypeNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    Optional<Notification> findByTypeNotification(TypeNotification typeNotification);

    boolean existsByTypeNotification(TypeNotification typeNotification);

}
