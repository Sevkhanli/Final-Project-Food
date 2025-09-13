package az.edu.itbrains.food.services.impl;

import az.edu.itbrains.food.DTOs.response.MenuItemResponseDTO;
import az.edu.itbrains.food.repositories.MenuItemRepository;
import az.edu.itbrains.food.services.IMenuItemService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements IMenuItemService {


    private final MenuItemRepository menuItemRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<MenuItemResponseDTO> getAllMenuItem() {
        return menuItemRepository.findAll()
                .stream()
                .map(item -> modelMapper.map(item, MenuItemResponseDTO.class))
                .toList();
    }
}



