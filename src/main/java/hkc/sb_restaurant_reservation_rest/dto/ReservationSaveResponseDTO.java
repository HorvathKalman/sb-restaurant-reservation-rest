package hkc.sb_restaurant_reservation_rest.dto;

public class ReservationSaveResponseDTO {
    private String response;

    public ReservationSaveResponseDTO(String response) {
        this.response = response;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
