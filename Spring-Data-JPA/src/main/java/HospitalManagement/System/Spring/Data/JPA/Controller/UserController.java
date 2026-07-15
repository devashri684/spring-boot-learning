package HospitalManagement.System.Spring.Data.JPA.Controller;

import HospitalManagement.System.Spring.Data.JPA.DTO.PatientDTO;
import HospitalManagement.System.Spring.Data.JPA.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/mypatientt")
public class UserController {

    private UserService userService;

    @GetMapping("/{id}")
    public PatientDTO getPatientById(@PathVariable long id) {
        return userService.getPatientById(id);
    }

    @PostMapping
    public  PatientDTO createPatient(PatientDTO patientDTO) {
        return userService.createPatient(patientDTO);
    }
}