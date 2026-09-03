package uz.dentalclinic.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.dentalclinic.enums.DoctorState;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String fullName_uz;
    private String fullName_ru;
    private String specialization_uz;
    private String specialization_ru;
    private int experienceYears;
    private String photoUrl;
    private long chatId;
    private long telegramId;

    @Enumerated(EnumType.STRING)
    private DoctorState state;



}
