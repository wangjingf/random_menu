package com.randommenu.service;

import com.randommenu.dto.DailyMenuDTO;
import com.randommenu.dto.MenuDTO;
import com.randommenu.entity.Menu;
import com.randommenu.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    private final Random random = new Random();

    public List<MenuDTO> getAllMenus() {
        return menuRepository.findAll().stream()
                .map(MenuDTO::new)
                .collect(Collectors.toList());
    }

    public List<MenuDTO> getMenusByType(Menu.MenuType type) {
        return menuRepository.findByType(type).stream()
                .map(MenuDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<MenuDTO> getMenuById(Long id) {
        return menuRepository.findById(id)
                .map(MenuDTO::new);
    }

    public MenuDTO createMenu(MenuDTO menuDTO) {
        Menu menu = menuDTO.toEntity();
        Menu savedMenu = menuRepository.save(menu);
        return new MenuDTO(savedMenu);
    }

    public Optional<MenuDTO> updateMenu(Long id, MenuDTO menuDTO) {
        return menuRepository.findById(id)
                .map(existingMenu -> {
                    existingMenu.setName(menuDTO.getName());
                    existingMenu.setDescription(menuDTO.getDescription());
                    existingMenu.setType(menuDTO.getType());
                    Menu updatedMenu = menuRepository.save(existingMenu);
                    return new MenuDTO(updatedMenu);
                });
    }

    public boolean deleteMenu(Long id) {
        if (menuRepository.existsById(id)) {
            menuRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public DailyMenuDTO generateRandomDailyMenu() {
        DailyMenuDTO dailyMenu = new DailyMenuDTO(LocalDate.now());

        // 获取各类型的菜单
        List<Menu> breakfastMenus = menuRepository.findByType(Menu.MenuType.BREAKFAST);
        List<Menu> lunchMenus = menuRepository.findByType(Menu.MenuType.LUNCH);
        List<Menu> dinnerMenus = menuRepository.findByType(Menu.MenuType.DINNER);
        List<Menu> snackMenus = menuRepository.findByType(Menu.MenuType.SNACK);

        // 随机选择早餐
        if (!breakfastMenus.isEmpty()) {
            Menu randomBreakfast = breakfastMenus.get(random.nextInt(breakfastMenus.size()));
            dailyMenu.setBreakfast(new MenuDTO(randomBreakfast));
        }

        // 随机选择午餐
        if (!lunchMenus.isEmpty()) {
            Menu randomLunch = lunchMenus.get(random.nextInt(lunchMenus.size()));
            dailyMenu.setLunch(new MenuDTO(randomLunch));
        }

        // 随机选择晚餐
        if (!dinnerMenus.isEmpty()) {
            Menu randomDinner = dinnerMenus.get(random.nextInt(dinnerMenus.size()));
            dailyMenu.setDinner(new MenuDTO(randomDinner));
        }

        // 随机选择小食（可以选择多个）
        if (!snackMenus.isEmpty()) {
            int snackCount = Math.min(2, snackMenus.size()); // 最多选择2个小食
            List<MenuDTO> selectedSnacks = snackMenus.stream()
                    .limit(snackCount)
                    .map(MenuDTO::new)
                    .collect(Collectors.toList());
            dailyMenu.setSnacks(selectedSnacks);
        }

        return dailyMenu;
    }

    public DailyMenuDTO generateRandomDailyMenuForDate(LocalDate date) {
        DailyMenuDTO dailyMenu = generateRandomDailyMenu();
        dailyMenu.setDate(date);
        return dailyMenu;
    }
}