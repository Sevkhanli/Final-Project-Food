package az.edu.itbrains.food.Controllers;

import az.edu.itbrains.food.DTOs.response.CategoryResponseDTO;
import az.edu.itbrains.food.DTOs.response.MenuItemResponseDTO;
import az.edu.itbrains.food.models.Category;
import az.edu.itbrains.food.repositories.CategoryRepository;
import az.edu.itbrains.food.services.ICategoryService;
import az.edu.itbrains.food.services.IMenuItemService;
import az.edu.itbrains.food.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final ICategoryService iCategoryService;
    private final IMenuItemService iMenuItemService;

    @GetMapping("/")

    public String home(Model model) {
        List<MenuItemResponseDTO> menuItemResponseDTOList =iMenuItemService.getAllMenuItem();
        model.addAttribute("menuItems",menuItemResponseDTOList);
        return "index";
    }

    @GetMapping("/book")
    public String contact(){
        return "book.html";
    }
    @GetMapping("/about")
    public String about(){
        return "about";
    }
    @GetMapping("/menu")
    public String menu(Model model) {
        List< MenuItemResponseDTO> menuItemResponseDTOList =iMenuItemService.getAllMenuItem();
        model.addAttribute("menuItems",menuItemResponseDTOList);
        return "menu";
    }

    @GetMapping("/categories")
    public  String CategoryName(Model model){
        List<CategoryResponseDTO> categoryResponseDTOList=iCategoryService.getAllCategory();
        model.addAttribute("categoryItems",categoryResponseDTOList);
        return "menu";
    }
}


