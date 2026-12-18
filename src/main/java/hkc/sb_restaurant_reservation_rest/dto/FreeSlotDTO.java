package hkc.sb_restaurant_reservation_rest.dto;
import java.time.LocalTime;

public class FreeSlotDTO {

    private LocalTime startHour;

    public FreeSlotDTO(LocalTime startHour) {
        this.startHour = startHour;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        this.startHour = startHour;
    }
}
