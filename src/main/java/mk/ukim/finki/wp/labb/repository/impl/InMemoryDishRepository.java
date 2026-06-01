//package mk.ukim.finki.wp.labb.repository.impl;
//
//import mk.ukim.finki.wp.labb.bootstrap.DataHolder;
//import mk.ukim.finki.wp.labb.model.Dish;
//import mk.ukim.finki.wp.labb.repository.DishRepository;
//import org.springframework.stereotype.Repository;
//
//import javax.xml.crypto.Data;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class InMemoryDishRepository implements DishRepository {
//    @Override
//    public List<Dish> findAll() {
//        return DataHolder.dishes;
//    }
//
//    @Override
//    public Dish findByDishId(String dishId) {
//        return DataHolder.dishes.stream()
//                .filter(dish -> dish.getDishId().equals(dishId))
//                .findFirst()
//                .orElse(null);
//    }
//
//    @Override
//    public Optional<Dish> findById(Long id) {
//        return DataHolder.dishes.stream()
//                .filter(dish -> dish.getId().equals(id))
//                .findFirst();
//    }
//
//    @Override
//    public Dish save(Dish dish) {
//        return findById(dish.getId())
//                .map(d -> {
//                    d.setDishId(dish.getDishId());
//                    d.setName(dish.getName());
//                    d.setCuisine(dish.getCuisine());
//                    d.setPreparationTime(dish.getPreparationTime());
//                    return d;
//                })
//                .orElseGet(() -> {
//                    DataHolder.dishes.add(dish);
//                    return dish;
//                });
//    }
//
//    @Override
//    public void deleteById(Long id) {
//        Dish dish = findById(id).get();
//        findAll().remove(dish);
//    }
//}
