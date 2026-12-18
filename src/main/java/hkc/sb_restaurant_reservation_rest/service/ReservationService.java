package hkc.sb_restaurant_reservation_rest.service;

import hkc.sb_restaurant_reservation_rest.dto.*;
import hkc.sb_restaurant_reservation_rest.model.ReservationModel;
import hkc.sb_restaurant_reservation_rest.model.RestaurantModel;
import hkc.sb_restaurant_reservation_rest.repository.ReservationRepository;
import hkc.sb_restaurant_reservation_rest.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RestaurantRepository restaurantRepository;

    @Autowired
    public ReservationService(ReservationRepository reservationRepository, RestaurantRepository restaurantRepository) {
        this.reservationRepository = reservationRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public FreeSlotsResponseDTO getFreeSlotsFilteredByService(ReservationDetailsRequestDTO reservationDetailsRequestDTO) {
        FreeSlotsResponseDTO freeSlotsResponseDTO = null;

        BigInteger restaurantId = reservationDetailsRequestDTO.getId();
        LocalDate reservationDate = reservationDetailsRequestDTO.getReservationDate();
        Integer reservationSize = reservationDetailsRequestDTO.getSize();

        Optional<RestaurantModel> selectedRestaurant = restaurantRepository.findById(restaurantId);

        if (selectedRestaurant.isPresent()) {

            Integer restaurantMaxSizePerHour = selectedRestaurant.get().getMaxCapacityPerHour();
            LocalTime openingTime = selectedRestaurant.get().getOpeningTime();
            LocalTime closingTime = selectedRestaurant.get().getClosingTime();

            List<LocalDateTime> freeSlots = new ArrayList<>();
            List<ReservationModel> selectedReservations =
                    reservationRepository.getAllReservationsByParameters(restaurantId, reservationDate);

            Map<LocalDateTime, Integer> freeSlotsWithSizeCounterMap = new HashMap<>();

            for (ReservationModel reservation : selectedReservations) {

                LocalDateTime indexResDate = reservation.getReservationDate().withMinute(0);
                Integer indexResSize = reservation.getSize();
                Integer currentSize =
                        freeSlotsWithSizeCounterMap.getOrDefault(indexResDate, 0);

                freeSlotsWithSizeCounterMap.put(indexResDate, currentSize + indexResSize);
            }

            LocalDateTime currentHour = reservationDate.atTime(openingTime);
            LocalDateTime closingDateTime = reservationDate.atTime(closingTime);

            while (currentHour.plusHours(1).compareTo(closingDateTime) <= 0) {

                Integer currentSize = freeSlotsWithSizeCounterMap.getOrDefault(
                        currentHour,
                        0
                );

                if (currentSize + reservationSize <= restaurantMaxSizePerHour) {
                    freeSlots.add(currentHour);
                }
                currentHour = currentHour.plusHours(1);
            }
            freeSlotsResponseDTO = new FreeSlotsResponseDTO(freeSlots);
        }
        return freeSlotsResponseDTO;
    }

    public FreeSlotsResponseDTO getFreeSlotsFilteredByDB(ReservationDetailsRequestDTO requestDTO) {
        FreeSlotsResponseDTO freeSlotsResponseDTO = null;

        List<LocalDateTime> freeSlots = reservationRepository.getAllFreeSlotsByRestaurant(
                requestDTO.getId(),
                requestDTO.getReservationDate(),
                requestDTO.getSize()
        );
        if (!freeSlots.isEmpty()) {
            freeSlotsResponseDTO = new FreeSlotsResponseDTO(freeSlots);
        }
        return freeSlotsResponseDTO;
    }

    public ReservationSaveResponseDTO saveReservation(ReservationConfirmRequestDTO reservationConfirmRequestDTO) {
        ReservationSaveResponseDTO reservationSaveResponseDTO = new ReservationSaveResponseDTO("Reservation save failed");

        ReservationModel reservationForSave = new ReservationModel(
                null,
                reservationConfirmRequestDTO.getRestaurantId(),
                reservationConfirmRequestDTO.getReservationName(),
                reservationConfirmRequestDTO.getReservationDate(),
                reservationConfirmRequestDTO.getSize()
        );
        ReservationModel savedReservation = reservationRepository.save(reservationForSave);
        if (savedReservation != null) {
            reservationSaveResponseDTO.setResponse("Reservation saved successfully");
        }
        return reservationSaveResponseDTO;
    }
}
