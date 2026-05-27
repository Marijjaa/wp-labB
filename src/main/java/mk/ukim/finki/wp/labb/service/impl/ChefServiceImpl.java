package mk.ukim.finki.wp.labb.service.impl;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.labb.model.Chef;
import mk.ukim.finki.wp.labb.model.Dish;
import mk.ukim.finki.wp.labb.repository.ChefRepository;
import mk.ukim.finki.wp.labb.service.ChefService;
import mk.ukim.finki.wp.labb.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ChefServiceImpl implements ChefService {
    private final ChefRepository chefRepository;
    private final DishService dishService;

    @Override
    public List<Chef> listChefs() {
        return chefRepository.findAll();
    }

    @Override
    public Chef findById(Long id) {
        Optional<Chef> optionalChef = chefRepository.findById(id);
        return optionalChef.orElse(null);
//        if(optionalChef.isPresent()){
//            return optionalChef.get();
//        }else {
//            return null;
//        }
    }

    @Override
    public Chef addDishToChef(Long chefId, String dishId) {
        //dishId
        //chefId
        //prvo najdi go jadenjeto spored dishId
        //najdi go chef spored chefId
        //potoa dodadi go vo listata na chef

        Dish dish = dishService.findByDishId(dishId);
        Chef chef = findById(chefId);
        chef.getDishes().add(dish);
        return chefRepository.save(chef);
    }
}
