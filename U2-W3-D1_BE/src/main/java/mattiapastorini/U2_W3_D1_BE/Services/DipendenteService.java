package mattiapastorini.U2_W3_D1_BE.Services;

import lombok.extern.slf4j.Slf4j;
import mattiapastorini.U2_W3_D1_BE.DTO.DipendenteDTO;
import mattiapastorini.U2_W3_D1_BE.Entities.Dipendente;
import mattiapastorini.U2_W3_D1_BE.Exceptions.*;
import mattiapastorini.U2_W3_D1_BE.Repositories.DipendenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;


import java.io.IOException;
import java.util.Map;


@Service
@Slf4j
public class DipendenteService {
    @Autowired
    private DipendenteRepository dipendenteRepository;
    @Autowired
    private Cloudinary imageUploader;

    public Page<Dipendente> findAll(Pageable pageable) {
        return dipendenteRepository.findAll(pageable);
    }


    public Dipendente save(DipendenteDTO payload) {
        dipendenteRepository.findByEmail(payload.email()).ifPresent(dipendente -> {
            throw new BadRequestException("L'email: " + payload.email() + " è già in uso");
        });
        Dipendente newDipendente = new Dipendente(payload.nome(), payload.cognome(), payload.username(), payload.email());
        Dipendente saveDipendente = this.dipendenteRepository.save(newDipendente);
        log.info("L'utente con id: " + saveDipendente.getId() + " è stato salvato correttamente!");

        return saveDipendente;
    }

    public Dipendente findById(Long dipendenteId) {
        return this.dipendenteRepository.findById(dipendenteId).orElseThrow(() -> new NotFoundException(dipendenteId));
    }

    public Dipendente findByIdAndUpdate(Long dipendenteId, DipendenteDTO payload) {
        Dipendente found = this.findById(dipendenteId);

        if (!found.getEmail().equals(payload.email())) {
            this.dipendenteRepository.findByEmail(payload.email()).ifPresent(dipendente -> {
                throw new BadRequestException("L'email: " + payload.email() + " è già in uso");
            });
        }

        found.setNome(payload.nome());
        found.setCognome(payload.cognome());
        found.setUsername(payload.username());
        found.setEmail(payload.email());

        Dipendente updateDipendente = this.dipendenteRepository.save(found);

        log.info("Il dipendente con id " + updateDipendente.getId() + " è stato modificato correttamente");

        return updateDipendente;
    }

    public void findByIdAndDelete(Long dipendenteId) {
        Dipendente found = this.findById(dipendenteId);
        this.dipendenteRepository.delete(found);
    }

    public String uploadAvatar(MultipartFile file) {
        try {
            Map result = imageUploader.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String imageURL = (String) result.get("url");

            return imageURL;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
