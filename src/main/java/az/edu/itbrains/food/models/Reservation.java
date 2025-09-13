package az.edu.itbrains.food.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "current_time")
    private LocalTime currentTime; // currentTime request atilan  vaxt goturulecek yeni avtomatik qoyulacaq date.now ile
    @Column(name = "reservations_date")
    private LocalTime reservationDate; // gelecke ucun hacana erzervasiya eletdirmek isteyiemse onu gosterecek
}
