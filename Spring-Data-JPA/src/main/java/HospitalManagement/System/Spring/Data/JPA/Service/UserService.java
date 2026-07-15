package HospitalManagement.System.Spring.Data.JPA.Service;

import HospitalManagement.System.Spring.Data.JPA.DTO.PatientDTO;

public interface UserService {

    public PatientDTO getPatientById(long id);

    PatientDTO createPatient(PatientDTO patientDTO);
}