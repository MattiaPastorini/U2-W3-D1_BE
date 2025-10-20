package mattiapastorini.U2_W3_D1_BE.Controllers;

import mattiapastorini.U2_W3_D1_BE.DTO.DipendenteDTO;
import mattiapastorini.U2_W3_D1_BE.Entities.Dipendente;
import mattiapastorini.U2_W3_D1_BE.Services.DipendenteService;
import mattiapastorini.U2_W3_D1_BE.Exceptions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@RestController
@RequestMapping("/dipendenti")
public class DipendenteController {
    @Autowired
    private DipendenteService dipendenteService;

    @GetMapping
    public Page<Dipendente> findAll(Pageable pageable) {
        return dipendenteService.findAll(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente createDipendente(@RequestBody @Validated DipendenteDTO payload, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            throw new BadRequestException("Ci sono stati errori nella validazione");
        }
        return dipendenteService.save(payload);
    }

    @GetMapping("/{dipendenteId}")
    public Dipendente findById(@PathVariable Long dipendenteId) {
        return this.dipendenteService.findById(dipendenteId);
    }

    @PutMapping("/{dipendenteId}")
    public Dipendente findByIdAndUpdate(@PathVariable Long dipendenteId, @RequestBody DipendenteDTO payload) {
        return this.dipendenteService.findByIdAndUpdate(dipendenteId, payload);
    }

    @DeleteMapping("/{dipendenteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable Long dipendenteId) {
        this.dipendenteService.findByIdAndDelete(dipendenteId);
    }

    @PostMapping("/{dipendenteId}/avatar")
    public String uploadAvatar(@RequestParam("avatar")MultipartFile file) throws IOException{
        System.out.println(file.getSize());
        System.out.println(file.getOriginalFilename());

        return this.dipendenteService.uploadAvatar(file);
    }
}
