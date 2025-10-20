package mattiapastorini.U2_W3_D1_BE.Services;

import lombok.extern.slf4j.Slf4j;
import mattiapastorini.U2_W3_D1_BE.DTO.ViaggioDTO;
import mattiapastorini.U2_W3_D1_BE.Entities.Viaggio;
import mattiapastorini.U2_W3_D1_BE.Exceptions.NotFoundException;
import mattiapastorini.U2_W3_D1_BE.Repositories.ViaggioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@Slf4j
public class ViaggioService {
    @Autowired
    private ViaggioRepository viaggioRepository;

    public Page<Viaggio> findAll(Pageable pageable) {
        return viaggioRepository.findAll(pageable);
    }

    public Viaggio save(ViaggioDTO payload) {
        Viaggio newViaggio = new Viaggio(payload.destinazione(), payload.dataViaggio(), payload.statoViaggio());

        Viaggio saveViaggio = viaggioRepository.save(newViaggio);

        log.info("Viaggio con ID " + saveViaggio.getId() + " salvato correttamente");

        return saveViaggio;
    }

    public Viaggio findById(Long viaggioId) {
        return viaggioRepository.findById(viaggioId).orElseThrow(() -> new NotFoundException(viaggioId));
    }

    public Viaggio findByIdAndUpdate(Long viaggioId, ViaggioDTO payload) {
        Viaggio found = findById(viaggioId);

        found.setStatoViaggio(payload.statoViaggio());
        found.setDestinazione(payload.destinazione());
        found.setDataViaggio(payload.dataViaggio());

        Viaggio updateViaggio = viaggioRepository.save(found);

        log.info("Viaggio con ID: " + updateViaggio.getId() + " è stato modificato correttamente");

        return updateViaggio;
    }

    public void findByIdAndDelete(Long viaggioId) {
        Viaggio found = findById(viaggioId);
        viaggioRepository.delete(found);

        log.info("Viaggio con ID: " + viaggioId + " eliminato");
    }


}
