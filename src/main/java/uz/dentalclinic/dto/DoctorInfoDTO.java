package uz.dentalclinic.dto;

public record DoctorInfoDTO(String fullName,
                            String specialization,
                            String experienceYears,
                            int acceptedAppointments) {
}
