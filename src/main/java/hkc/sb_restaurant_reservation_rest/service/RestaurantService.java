package hkc.sb_restaurant_reservation_rest.service;

import hkc.sb_restaurant_reservation_rest.dto.AllRestaurantsResponseDTO;
import hkc.sb_restaurant_reservation_rest.dto.FreeSlotsResponseDTO;
import hkc.sb_restaurant_reservation_rest.dto.ReservationDetailsRequestDTO;
import hkc.sb_restaurant_reservation_rest.dto.RestaurantDTO;
import hkc.sb_restaurant_reservation_rest.model.RestaurantModel;
import hkc.sb_restaurant_reservation_rest.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    @Autowired
    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public AllRestaurantsResponseDTO getAllRestaurants() {
        AllRestaurantsResponseDTO allRestaurantsResponseDTO = null;
        List<RestaurantDTO> restaurantsListDTOS = new ArrayList<>();

        Iterable<RestaurantModel> restaurantOpt = restaurantRepository.findAll();
        for (RestaurantModel restaurantModel : restaurantOpt) {

            RestaurantDTO restaurantDTO = new RestaurantDTO(
                    restaurantModel.getId(),
                    restaurantModel.getName(),
                    restaurantModel.getOpeningTime(),
                    restaurantModel.getClosingTime(),
                    restaurantModel.getMaxCapacityPerHour()
            );
            restaurantsListDTOS.add(restaurantDTO);
        }
        allRestaurantsResponseDTO = new AllRestaurantsResponseDTO(restaurantsListDTOS);
        return allRestaurantsResponseDTO;
    }


}
