package com.randommenu.controller;

import com.randommenu.dto.DailyMenuDTO;
import com.randommenu.dto.MenuDTO;
import com.randommenu.entity.Menu;
import com.randommenu.service.MenuService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/menus")
@CrossOrigin(origins = {"http://localhost:12000", "https://work-1-lhmciuydylkointm.prod-runtime.all-hands.dev"})
public class MenuController {

    @Autowired
    private MenuService menuService;

    @GetMapping
    public ResponseEntity<List<MenuDTO>> getAllMenus() {
        List<MenuDTO> menus = menuService.getAllMenus();
        return ResponseEntity.ok(menus);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<MenuDTO>> getMenusByType(@PathVariable Menu.MenuType type) {
        List<MenuDTO> menus = menuService.getMenusByType(type);
        return ResponseEntity.ok(menus);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuDTO> getMenuById(@PathVariable Long id) {
        return menuService.getMenuById(id)
                .map(menu -> ResponseEntity.ok(menu))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MenuDTO> createMenu(@Valid @RequestBody MenuDTO menuDTO) {
        MenuDTO createdMenu = menuService.createMenu(menuDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMenu);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuDTO> updateMenu(@PathVariable Long id, @Valid @RequestBody MenuDTO menuDTO) {
        return menuService.updateMenu(id, menuDTO)
                .map(menu -> ResponseEntity.ok(menu))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {
        if (menuService.deleteMenu(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/random/daily")
    public ResponseEntity<DailyMenuDTO> generateRandomDailyMenu() {
        DailyMenuDTO dailyMenu = menuService.generateRandomDailyMenu();
        return ResponseEntity.ok(dailyMenu);
    }

    @GetMapping("/random/daily/{date}")
    public ResponseEntity<DailyMenuDTO> generateRandomDailyMenuForDate(@PathVariable String date) {
        try {
            LocalDate localDate = LocalDate.parse(date);
            DailyMenuDTO dailyMenu = menuService.generateRandomDailyMenuForDate(localDate);
            return ResponseEntity.ok(dailyMenu);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/types")
    public ResponseEntity<Menu.MenuType[]> getMenuTypes() {
        return ResponseEntity.ok(Menu.MenuType.values());
    }
}