package hkc.sb_restaurant_reservation_rest.controller;

import hkc.sb_restaurant_reservation_rest.dto.*;
import hkc.sb_restaurant_reservation_rest.service.ReservationService;
import hkc.sb_restaurant_reservation_rest.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
public class AppController {

    private final ReservationService reservationService;
    private final RestaurantService restaurantService;

    public AppController(ReservationService reservationService, RestaurantService restaurantService) {
        this.reservationService = reservationService;
        this.restaurantService = restaurantService;
    }
    // 1. Összes étterem lekérdezése
    @GetMapping("/restaurants")
    public ResponseEntity<AllRestaurantsResponseDTO> getAllRestaurants() {
        AllRestaurantsResponseDTO allRestaurantsResponseDTO = restaurantService.getAllRestaurants();

        return ResponseEntity.ok(allRestaurantsResponseDTO);
    }

    // 2. Szabad idősávok lekérdezése
    @PostMapping("/reservations/available-slots")
    public ResponseEntity<FreeSlotsResponseDTO> getAvailableSlots(
            @RequestBody ReservationDetailsRequestDTO requestDTO
    ) {

        FreeSlotsResponseDTO response = reservationService.getFreeSlotsFilteredByService(requestDTO);

        return ResponseEntity.ok(response);
    }

    // 3. Foglalás véglegesítése
    @PostMapping("/reservations/confirm")
    public ResponseEntity<ReservationSaveResponseDTO> saveReservation(
            @RequestBody ReservationConfirmRequestDTO reservationConfirmRequestDTO
    ) {
        ReservationSaveResponseDTO reservationSaveResponseDTO = reservationService.saveReservation(reservationConfirmRequestDTO);

        return ResponseEntity.ok(reservationSaveResponseDTO);
    }
}

