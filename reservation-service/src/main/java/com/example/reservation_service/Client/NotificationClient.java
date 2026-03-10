package com.example.reservation_service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notification-service", url = "${services.notification.url}")
public interface NotificationClient {

    @PostMapping("/api/notifications")
    void envoyerNotification(@RequestBody NotificationRequest request);
}