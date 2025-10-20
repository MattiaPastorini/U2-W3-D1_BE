package mattiapastorini.U2_W3_D1_BE.Repositories;

import jakarta.validation.constraints.NotNull;
import mattiapastorini.U2_W3_D1_BE.Entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {
    boolean existsByDipendenteAndDataRichiesta(Dipendente dipendente, @NotNull(message = "La data di richiesta è obbligatoria") LocalDate viaggio);
}
