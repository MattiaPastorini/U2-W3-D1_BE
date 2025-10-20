package mattiapastorini.U2_W3_D1_BE.Services;

import lombok.extern.slf4j.Slf4j;
import mattiapastorini.U2_W3_D1_BE.DTO.*;
import mattiapastorini.U2_W3_D1_BE.Entities.*;
import mattiapastorini.U2_W3_D1_BE.Exceptions.*;
import mattiapastorini.U2_W3_D1_BE.Repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@Slf4j
public class PrenotazioneService {
    @Autowired
    private PrenotazioneRepository prenotazioneRepository;
    @Autowired
    private DipendenteRepository dipendenteRepository;
    @Autowired
    private ViaggioRepository viaggioRepository;

    public Page<Prenotazione> findAll(Pageable pageable) {
        return prenotazioneRepository.findAll(pageable);
    }

    public Prenotazione save(PrenotazioneDTO payload) {
        Dipendente dipendente = dipendenteRepository.findById(payload.dipendenteId()).orElseThrow(() -> new NotFoundException(payload.dipendenteId()));
        Viaggio viaggio = viaggioRepository.findById(payload.viaggioId()).orElseThrow(() -> new NotFoundException(payload.viaggioId()));

        if (prenotazioneRepository.existsByDipendenteAndDataRichiesta(dipendente, payload.dataRichiesta())){
            throw new BadRequestException("Il dipendente ha già una prenotazione per questa data");
        }

        Prenotazione newPrenotazione = new Prenotazione(payload.dataRichiesta(), payload.nota(), dipendente, viaggio);
        Prenotazione savePrenotazione = prenotazioneRepository.save(newPrenotazione);

        log.info("La prenotazione con ID: " + savePrenotazione.getId() + " è stata salvata correttamente");

        return savePrenotazione;
    }

    public Prenotazione findById(Long prenotazioneId) {
        return prenotazioneRepository.findById(prenotazioneId).orElseThrow(() -> new NotFoundException(prenotazioneId));
    }

    public void findByIdAndDelete(Long prenotazioneId) {
        Prenotazione found = findById(prenotazioneId);
        prenotazioneRepository.delete(found);

        log.info("La Prenotazione con ID: " + prenotazioneId + " è stata eliminata");
    }
}
