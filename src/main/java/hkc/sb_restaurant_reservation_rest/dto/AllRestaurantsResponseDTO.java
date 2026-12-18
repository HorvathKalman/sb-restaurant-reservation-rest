package hkc.sb_restaurant_reservation_rest.dto;

import java.util.List;

public class AllRestaurantsResponseDTO {
    private List<RestaurantDTO> restaurants;

    public AllRestaurantsResponseDTO(List<RestaurantDTO> restaurants) {
        this.restaurants = restaurants;
    }

    public List<RestaurantDTO> getRestaurants() {
        return restaurants;
    }

    public void setRestaurants(List<RestaurantDTO> restaurants) {
        this.restaurants = restaurants;
    }
}
