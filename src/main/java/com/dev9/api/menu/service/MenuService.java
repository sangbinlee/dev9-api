package com.dev9.api.menu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev9.api.menu.entity.Menu;
import com.dev9.api.menu.repository.MenuRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuService {
	private final MenuRepository repository;


	public Menu getMenu(Long id) {
		return repository.findById(id).orElse(null);
	}

	public List<Menu> findAll() {
		return repository.findAll();
	}

	public Menu findById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Menu save(Menu menu) {
		return repository.save(menu);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
	
}
