package HospitalManagement.System.Spring.Data.JPA.Repository;

import HospitalManagement.System.Spring.Data.JPA.Entity.Patient;
import org.hibernate.boot.jaxb.mapping.spi.JaxbPersistentAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long>  {
}

