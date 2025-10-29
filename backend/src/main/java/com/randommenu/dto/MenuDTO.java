package com.randommenu.dto;

import com.randommenu.entity.Menu;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class MenuDTO {
    private Long id;
    
    @NotBlank(message = "菜名不能为空")
    private String name;
    
    private String description;
    
    @NotNull(message = "菜品类型不能为空")
    private Menu.MenuType type;

    // Constructors
    public MenuDTO() {}

    public MenuDTO(String name, String description, Menu.MenuType type) {
        this.name = name;
        this.description = description;
        this.type = type;
    }

    public MenuDTO(Menu menu) {
        this.id = menu.getId();
        this.name = menu.getName();
        this.description = menu.getDescription();
        this.type = menu.getType();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Menu.MenuType getType() {
        return type;
    }

    public void setType(Menu.MenuType type) {
        this.type = type;
    }

    public Menu toEntity() {
        Menu menu = new Menu();
        menu.setId(this.id);
        menu.setName(this.name);
        menu.setDescription(this.description);
        menu.setType(this.type);
        return menu;
    }
}