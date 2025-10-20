package mattiapastorini.U2_W3_D1_BE.Repositories;

import mattiapastorini.U2_W3_D1_BE.Entities.Viaggio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ViaggioRepository extends JpaRepository<Viaggio, Long> {
}
