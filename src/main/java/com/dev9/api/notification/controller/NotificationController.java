package com.dev9.api.notification.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev9.api.notification.entity.Notification;
import com.dev9.api.notification.service.NotificationService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;


//@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService service;

    // CREATE
    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        return service.save(notification);
    }

    // READ (전체 조회)
    @GetMapping
    public List<Notification> getAll() {
        return service.findAll();
    }

    // READ (단건 조회)
    @GetMapping("/{id}")
    public Notification getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Notification update(@PathVariable Long id, @RequestBody Notification notification) {
        Notification existing = service.findById(id);
        if (existing != null) {
            existing.setTitle(notification.getTitle());
            existing.setContent(notification.getContent());
            existing.setRead(notification.isRead());
            return service.save(existing);
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
