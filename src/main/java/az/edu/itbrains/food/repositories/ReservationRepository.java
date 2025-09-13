package az.edu.itbrains.food.repositories;

import az.edu.itbrains.food.models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
}
