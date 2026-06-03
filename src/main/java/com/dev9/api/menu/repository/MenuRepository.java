package com.dev9.api.menu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dev9.api.menu.entity.Menu;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
}
