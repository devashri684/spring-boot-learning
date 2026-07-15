package HospitalManagement.System.Spring.Data.JPA.Service;

import HospitalManagement.System.Spring.Data.JPA.DTO.PatientDTO;
import HospitalManagement.System.Spring.Data.JPA.Entity.Patient;
import HospitalManagement.System.Spring.Data.JPA.Repository.PatientRepository;
import HospitalManagement.System.Spring.Data.JPA.mapper.PatientMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserserviceImpl implements UserService {

    private PatientRepository patientRepository;

    // ✅ GET by ID
    @Override
    public PatientDTO getPatientById(long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

        return PatientMapper.toDTO(patient);
    }

    // ✅ SAVE / CREATE (POST)
    @Override
    public PatientDTO createPatient(PatientDTO patientDTO) {

        // Convert DTO → Entity
        Patient patient = PatientMapper.toEntity(patientDTO);

        // Save to DB
        Patient savedPatient = patientRepository.save(patient);

        // Convert back to DTO
        return PatientMapper.toDTO(savedPatient);
    }
}