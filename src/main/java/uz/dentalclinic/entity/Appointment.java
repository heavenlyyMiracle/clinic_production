package uz.dentalclinic.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.dentalclinic.enums.AppointmentStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String fullName;
    private String phoneNumber;

    private String service;
    private String comment;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    private LocalDateTime date;


}
