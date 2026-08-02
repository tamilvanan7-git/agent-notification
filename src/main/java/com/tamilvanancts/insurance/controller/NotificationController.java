package com.tamilvanancts.insurance.controller;

import com.tamilvanancts.insurance.model.Notification;
import com.tamilvanancts.insurance.repository.NotificationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // Create a new notification (POST)
    // Example Postman: POST /api/notifications with JSON {"agentId":1,"message":"Hello"}
    @PostMapping
    public Notification createNotification(@RequestBody Notification notification) {
        // Save and return the created notification
        return notificationRepository.save(notification);
    }

    // Get all notifications (GET)
    // Example Postman: GET /api/notifications
    @GetMapping
    public List<Notification> getAllNotifications() {
        // Return list of all notifications
        return notificationRepository.findAll();
    }

    // Get a notification by ID (GET)
    // Example Postman: GET /api/notifications/1
    @GetMapping("/{id}")
    public ResponseEntity<Notification> getNotificationById(@PathVariable Long id) {
        Optional<Notification> opt = notificationRepository.findById(id);
        // If found return 200 with body, else return 404
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update an existing notification (PUT)
    // Example Postman: PUT /api/notifications/1 with JSON payload
    @PutMapping("/{id}")
    public ResponseEntity<Notification> updateNotification(@PathVariable Long id, @RequestBody Notification notification) {
        return notificationRepository.findById(id).map(existing -> {
            // Update fields; agentId is treated as a plain Long (no FK)
            existing.setAgentId(notification.getAgentId());
            existing.setMessage(notification.getMessage());
            existing.setSent(notification.isSent());
            Notification saved = notificationRepository.save(existing);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete a notification by ID (DELETE)
    // Example Postman: DELETE /api/notifications/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        return notificationRepository.findById(id).map(existing -> {
            notificationRepository.deleteById(id);
            return ResponseEntity.noContent().<Void>build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
