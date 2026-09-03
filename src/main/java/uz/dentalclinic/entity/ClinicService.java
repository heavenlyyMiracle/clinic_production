package uz.dentalclinic.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import uz.dentalclinic.enums.ServiceState;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity


public class ClinicService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name_uz;
    private String name_ru;
    private String description_uz;
    private String description_ru;
    private int priceFrom;
    private ServiceState serviceState;

}
