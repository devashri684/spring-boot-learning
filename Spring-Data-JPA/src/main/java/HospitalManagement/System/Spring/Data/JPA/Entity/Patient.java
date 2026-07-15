package HospitalManagement.System.Spring.Data.JPA.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // ✅ VERY IMPORTANT
    @Column(name = "patientid")                           // match DB column
    private Long id;

    private String name;
    private String email;
}