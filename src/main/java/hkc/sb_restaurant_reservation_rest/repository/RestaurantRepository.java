package hkc.sb_restaurant_reservation_rest.repository;

import hkc.sb_restaurant_reservation_rest.model.RestaurantModel;
import org.springframework.data.repository.CrudRepository;

import java.math.BigInteger;

public interface RestaurantRepository extends CrudRepository<RestaurantModel, BigInteger> {
}
