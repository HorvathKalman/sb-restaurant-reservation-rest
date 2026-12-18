package hkc.sb_restaurant_reservation_rest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigInteger;
import java.time.LocalTime;

@Table("restaurant")
public class RestaurantModel {

    @Id
    private BigInteger id;

    private String name;

    private LocalTime openingTime;

    private LocalTime closingTime;

    private Integer maxCapacityPerHour;

    public RestaurantModel(BigInteger id, String name, LocalTime openingTime, LocalTime closingTime, Integer maxCapacityPerHour) {
        this.id = id;
        this.name = name;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.maxCapacityPerHour = maxCapacityPerHour;
    }

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public void setOpeningTime(LocalTime openingTime) {
        this.openingTime = openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public void setClosingTime(LocalTime closingTime) {
        this.closingTime = closingTime;
    }

    public Integer getMaxCapacityPerHour() {
        return maxCapacityPerHour;
    }

    public void setMaxCapacityPerHour(Integer maxCapacityPerHour) {
        this.maxCapacityPerHour = maxCapacityPerHour;
    }
}
