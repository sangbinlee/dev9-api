package com.dev9.api.menu.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev9.api.menu.entity.Menu;
import com.dev9.api.menu.service.MenuService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
public class MenuController {
    private final MenuService service;

    // CREATE
    @PostMapping
    public Menu create(@RequestBody Menu menu) {
        return service.save(menu);
    }

    // READ (전체 조회)
    @GetMapping
    public List<Menu> getAll() {
        return service.findAll();
    }

    // READ (단건 조회)
    @GetMapping("/{id}")
    public Menu getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Menu update(@PathVariable Long id, @RequestBody Menu menu) {
        Menu existing = service.findById(id);
        if (existing != null) {
            existing.setTitle(menu.getTitle());
            existing.setContent(menu.getContent());
            existing.setRead(menu.isRead());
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
