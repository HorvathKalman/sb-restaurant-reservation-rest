package hkc.sb_restaurant_reservation_rest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Table("reservations")
public class ReservationModel {

    @Id
    private Long id;

    private Long restaurantId;

    private String name;

    private LocalDateTime reservationDate;

    private Integer size;


    public ReservationModel(Long restaurantId, Long id, String name, LocalDateTime reservationDate, Integer size) {
        this.restaurantId = restaurantId;
        this.id = id;
        this.name = name;
        this.reservationDate = reservationDate;
        this.size = size;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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