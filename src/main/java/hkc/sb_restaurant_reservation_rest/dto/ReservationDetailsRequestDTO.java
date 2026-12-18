package hkc.sb_restaurant_reservation_rest.dto;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReservationDetailsRequestDTO {
    private BigInteger id;
    private LocalDate reservationDate;
    private Integer size;

    public ReservationDetailsRequestDTO(BigInteger id, LocalDate reservationDate, Integer size) {
        this.id = id;
        this.reservationDate = reservationDate;
        this.size = size;
    }

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }
}
