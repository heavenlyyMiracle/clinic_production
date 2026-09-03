package uz.dentalclinic.service;

import uz.dentalclinic.dao.DoctorRegistrationCodeDAO;
import uz.dentalclinic.entity.DoctorRegistrationCode;

import java.time.LocalDateTime;
import java.util.Random;

public class GeneratedCodeService {


    private final DoctorRegistrationCodeDAO doctorRegistrationCodeDAO = new DoctorRegistrationCodeDAO();;



    public String getCreateDoctorCode() {

        String[] patterns = {"AB-", "AD-", "CD-", "AA-", "BA-"};
        String code = patterns[new Random().nextInt(patterns.length)].concat(String.valueOf(new Random().nextInt(1000,10000)));

        String formatted_code = """
        👨‍⚕️ Doktorni qo'shish uchun kod: %s
        
        📤 Ushbu kodni doktorga yuboring.
        
        ⚠️ Bu koddan faqat bir marta foydalanish mumkin.
        """.formatted(code);


        DoctorRegistrationCode doctorRegistrationCode = DoctorRegistrationCode.builder()
                .code(code)
                .date(LocalDateTime.now())
                .build();
        doctorRegistrationCodeDAO.save(doctorRegistrationCode);

        return formatted_code;
    }

    public boolean isUsed(String code) {
        return doctorRegistrationCodeDAO.findByCode(code).isPresent();
    }




}
