package com.dev9.api.notification.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev9.api.notification.entity.Notification;
import com.dev9.api.notification.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {
	private final NotificationRepository repository;


	public Notification getNotification(Long id) {
		return repository.findById(id).orElse(null);
	}

	public List<Notification> findAll() {
		return repository.findAll();
	}

	public Notification findById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Notification save(Notification notification) {
		return repository.save(notification);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
	
}
