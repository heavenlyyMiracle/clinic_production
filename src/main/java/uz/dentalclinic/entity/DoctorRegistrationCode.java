package uz.dentalclinic.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "doctor_registration_codes")
public class DoctorRegistrationCode {

    @Id
    private String code;

    private LocalDateTime date;


}