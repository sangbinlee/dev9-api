package com.dev9.api.notification.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Notification {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private int updates;
	private int messages;
	private int tasks;
	private int comments;
	private int payments;
	private int projects;

    private String title;
    private String content;
    private boolean isRead;

}
