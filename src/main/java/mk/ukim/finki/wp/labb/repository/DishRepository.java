package mk.ukim.finki.wp.labb.repository;

import mk.ukim.finki.wp.labb.model.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DishRepository extends JpaRepository<Dish, Long> {
    List<Dish> findAllByChefId(Long chefId);

    Optional<Dish> findByDishId(String dishId);
}
