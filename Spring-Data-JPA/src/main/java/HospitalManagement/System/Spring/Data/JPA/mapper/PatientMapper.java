package HospitalManagement.System.Spring.Data.JPA.mapper;

import HospitalManagement.System.Spring.Data.JPA.Entity.Patient;
import HospitalManagement.System.Spring.Data.JPA.DTO.PatientDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientMapper {

    // Convert Entity → DTO
    public static PatientDTO toDTO(Patient patient) {
        if (patient == null) {
            return null;
        }

        PatientDTO dto = new PatientDTO();
        dto.setId(patient.getId());
        dto.setName(patient.getName());
        dto.setEmail(patient.getEmail());

        return dto;
    }

    // Convert DTO → Entity
    public static Patient toEntity(PatientDTO dto) {
        if (dto == null) {
            return null;
        }

        Patient patient = new Patient();
        patient.setId(dto.getId());
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());

        return patient;
    }
}