package gt.edu.umg.automovil_microservice.repository;

import gt.edu.umg.automovil_microservice.entity.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutomovilRepository extends JpaRepository<Automovil, Long> {
}