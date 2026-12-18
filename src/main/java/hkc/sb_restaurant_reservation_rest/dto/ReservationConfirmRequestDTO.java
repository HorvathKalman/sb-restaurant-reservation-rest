package hkc.sb_restaurant_reservation_rest.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ReservationConfirmRequestDTO {
    private Long restaurantId;
    private String reservationName;
    private LocalDateTime reservationDate;
    private Integer size;

    public ReservationConfirmRequestDTO(Long restaurantId, String reservationName, LocalDateTime reservationDate, Integer size) {
        this.restaurantId = restaurantId;
        this.reservationName = reservationName;
        this.reservationDate = reservationDate;
        this.size = size;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getReservationName() {
        return reservationName;
    }

    public void setReservationName(String reservationName) {
        this.reservationName = reservationName;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDateTime reservationDate) {
        this.reservationDate = reservationDate;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }
}