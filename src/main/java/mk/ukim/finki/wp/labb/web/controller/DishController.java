package mk.ukim.finki.wp.labb.web.controller;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.labb.model.Chef;
import mk.ukim.finki.wp.labb.model.Dish;
import mk.ukim.finki.wp.labb.service.ChefService;
import mk.ukim.finki.wp.labb.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DishController {
    private final DishService dishService;
    private final ChefService chefService;

    @GetMapping("/dishes")
    public String getDishesPage(@RequestParam(required = false) String error, Model model){
        List<Dish> dishes = dishService.listDishes();
        model.addAttribute("dishes", dishes);
        return "listDishes";
    }

    @GetMapping("/dishes/dish-form")
    public String getAddDishPage(Model model){
        return "dish-form";
    }

    @GetMapping("dishes/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model){
        model.addAttribute("dish", dishService.findById(id));
        return "dish-form";
    }

    @PostMapping("/dishes/add")
    public String saveDish(@RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime){
        dishService.create(dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    @PostMapping("/dishes/edit/{id}")
    public String editDish(@PathVariable Long id, @RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime){
        dishService.update(id, dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    @PostMapping("/dishes/delete/{id}")
    public String deleteDish(@PathVariable Long id){
        dishService.delete(id);
        return "redirect:/dishes";
    }

    @PostMapping("/chefDetails")
    public String addDishToChef(@RequestParam Long chefId, @RequestParam String dishId, Model model){
        Chef chef = chefService.addDishToChef(chefId, dishId);
        model.addAttribute("chef", chef);
        return "chefDetails";
    }
}
