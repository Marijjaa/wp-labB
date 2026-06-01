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
    public String getDishesPage(@RequestParam(required = false) String error,
                                @RequestParam(required = false) Long chefId,
                                Model model){
        List<Dish> dishes = dishService.listDishes(chefId);
        model.addAttribute("dishes", dishes);
        model.addAttribute("chefs", chefService.listChefs());
        return "listDishes";
    }

    @GetMapping("/dishes/dish-form")
    public String getAddDishPage(Model model){
        model.addAttribute("chefs", chefService.listChefs());
        return "dish-form";
    }

    @PostMapping("/dishes/add")
    public String saveDish(@RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime,
                           @RequestParam Long chefId){
        dishService.create(dishId, name, cuisine, preparationTime, chefId);
        return "redirect:/dishes";
    }

    @GetMapping("dishes/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model){
        model.addAttribute("dish", dishService.findById(id));
        model.addAttribute("chefs", chefService.listChefs());
        return "dish-form";
    }

    @PostMapping("/dishes/edit/{id}")
    public String editDish(@PathVariable Long id, @RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime, @RequestParam Long chefId){
        dishService.update(id, dishId, name, cuisine, preparationTime, chefId);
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
