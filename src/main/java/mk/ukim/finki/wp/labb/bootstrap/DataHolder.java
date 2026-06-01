package mk.ukim.finki.wp.labb.bootstrap;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.labb.model.Chef;
import mk.ukim.finki.wp.labb.model.Dish;
import mk.ukim.finki.wp.labb.repository.ChefRepository;
import mk.ukim.finki.wp.labb.repository.DishRepository;
import org.springframework.stereotype.Component;


@RequiredArgsConstructor
@Component
public class DataHolder {
    private final DishRepository dishRepository;
    private final ChefRepository chefRepository;

    @PostConstruct
    public void initializeData() {
        for (int i = 0; i < 5; i++) {
            Chef chef = new Chef(
                    "FirstName" + i,
                    "LastName" + i,
                    "Bio" + i);
            chefRepository.save(chef);

            Dish dish = new Dish(Integer.toString(i),
                    "DishName" + i,
                    "Cuisine" + i,
                    i,
                    chef);
            dishRepository.save(dish);
        }
    }
}
