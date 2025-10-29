package com.randommenu.repository;

import com.randommenu.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    
    List<Menu> findByType(Menu.MenuType type);
    
    @Query("SELECT m FROM Menu m ORDER BY RANDOM()")
    List<Menu> findAllRandomly();
    
    @Query("SELECT m FROM Menu m WHERE m.type = :type ORDER BY RANDOM()")
    List<Menu> findByTypeRandomly(Menu.MenuType type);
}