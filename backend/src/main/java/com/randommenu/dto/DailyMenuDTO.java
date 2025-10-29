package com.randommenu.dto;

import java.time.LocalDate;
import java.util.List;

public class DailyMenuDTO {
    private LocalDate date;
    private MenuDTO breakfast;
    private MenuDTO lunch;
    private MenuDTO dinner;
    private List<MenuDTO> snacks;

    // Constructors
    public DailyMenuDTO() {}

    public DailyMenuDTO(LocalDate date) {
        this.date = date;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public MenuDTO getBreakfast() {
        return breakfast;
    }

    public void setBreakfast(MenuDTO breakfast) {
        this.breakfast = breakfast;
    }

    public MenuDTO getLunch() {
        return lunch;
    }

    public void setLunch(MenuDTO lunch) {
        this.lunch = lunch;
    }

    public MenuDTO getDinner() {
        return dinner;
    }

    public void setDinner(MenuDTO dinner) {
        this.dinner = dinner;
    }

    public List<MenuDTO> getSnacks() {
        return snacks;
    }

    public void setSnacks(List<MenuDTO> snacks) {
        this.snacks = snacks;
    }
}