package com.airfranceklm.repository;
import com.airfranceklm.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface NotificationRepository extends JpaRepository<Notification, UUID> {}
