//package mk.ukim.finki.wp.labb.repository.impl;
//
//import mk.ukim.finki.wp.labb.bootstrap.DataHolder;
//import mk.ukim.finki.wp.labb.model.Chef;
//import mk.ukim.finki.wp.labb.repository.ChefRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class InMemoryChefRepository implements ChefRepository {
//    @Override
//    public List<Chef> findAll() {
//        return DataHolder.chefs;
//    }
//
//    @Override
//    public Optional<Chef> findById(Long id) {
//        return DataHolder.chefs.stream()
//                .filter(c -> c.getId().equals(id))
//                .findFirst();
//    }
//
//    @Override
//    public Chef save(Chef chef) {
//        Optional<Chef> optionalChef = findById(chef.getId());
//
//        if (optionalChef.isPresent()){
//            Chef c = optionalChef.get();
//
//            c.setFirstName(chef.getFirstName());
//            c.setLastName(chef.getLastName());
//            c.setBio(chef.getBio());
//            c.setDishes(chef.getDishes());
//            return c;
//        }else{
//            DataHolder.chefs.add(chef);
//            return chef;
//        }
////        for (Chef c : DataHolder.chefs){
////            if(c.getId().equals(chef.getId())){
////                c.setFirstName(chef.getFirstName());
////                c.setLastName(chef.getLastName());
////                c.setBio(chef.getBio());
////                c.setDishes(chef.getDishes());
////                return c;
////            }
////        }
////        DataHolder.chefs.add(chef);
////        return chef;
//    }
//}
