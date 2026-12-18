package hkc.sb_restaurant_reservation_rest.repository;

import hkc.sb_restaurant_reservation_rest.model.ReservationModel;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends CrudRepository<ReservationModel, BigInteger> {

    @Query("""
    SELECT slots.slot
    FROM (
        SELECT
            ADDTIME(
                CONCAT(DATE(:reservationDate), ' ', rest.opening_time),
                SEC_TO_TIME(hours.hour * 3600)
            ) AS slot
        FROM restaurant rest

        CROSS JOIN (
            SELECT 0 AS hour
            UNION ALL SELECT 1
            UNION ALL SELECT 2
            UNION ALL SELECT 3
            UNION ALL SELECT 4
            UNION ALL SELECT 5
            UNION ALL SELECT 6
            UNION ALL SELECT 7
            UNION ALL SELECT 8
            UNION ALL SELECT 9
            UNION ALL SELECT 10
            UNION ALL SELECT 11
            UNION ALL SELECT 12
            UNION ALL SELECT 13
            UNION ALL SELECT 14
            UNION ALL SELECT 15
            UNION ALL SELECT 16
            UNION ALL SELECT 17
            UNION ALL SELECT 18
            UNION ALL SELECT 19
            UNION ALL SELECT 20
            UNION ALL SELECT 21
            UNION ALL SELECT 22
            UNION ALL SELECT 23
        ) hours

        WHERE rest.id = :restaurantId
    ) slots

    JOIN restaurant rest ON rest.id = :restaurantId

    WHERE TIME(slots.slot) >= rest.opening_time

      AND ADDTIME(TIME(slots.slot), '01:00:00')
          <= rest.closing_time

      AND DATE(slots.slot) = DATE(:reservationDate)

      AND :size <= rest.max_capacity_per_hour

      AND (
          SELECT COALESCE(SUM(res.size), 0)
          FROM reservations res
          WHERE res.restaurant_id = rest.id
            AND DATE(res.reservation_date) = DATE(slots.slot)
            AND HOUR(res.reservation_date) = HOUR(slots.slot)
      ) + :size <= rest.max_capacity_per_hour

    ORDER BY slots.slot
    """)
    List<LocalDateTime> getAllFreeSlotsByRestaurant(
            @Param("restaurantId") BigInteger restaurantId,
            @Param("reservationDate") LocalDate reservationDate,
            @Param("size") Integer size
    );

    @Query("""
    SELECT * FROM reservations
    WHERE restaurant_id = :restaurantId
      AND DATE(reservation_date) = DATE(:reservationDate)
    ORDER BY reservation_date
    """)
    List<ReservationModel> getAllReservationsByParameters(
            @Param("restaurantId") BigInteger restaurantId,
            @Param("reservationDate") LocalDate reservationDate
    );

}


