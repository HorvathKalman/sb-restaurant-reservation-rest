package hkc.sb_restaurant_reservation_rest.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class FreeSlotsResponseDTO {

    private List<LocalDateTime> freeSlots;

    public FreeSlotsResponseDTO(List<LocalDateTime> freeSlots) {
        this.freeSlots = freeSlots;
    }

    public List<LocalDateTime> getFreeSlots() {
        return freeSlots;
    }

    public void setFreeSlots(List<LocalDateTime> freeSlots) {
        this.freeSlots = freeSlots;
    }
}
