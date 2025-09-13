package az.edu.itbrains.food.services;

import az.edu.itbrains.food.DTOs.response.MenuItemResponseDTO;

import java.util.List;

public interface IMenuItemService {
    List<MenuItemResponseDTO> getAllMenuItem();
}
