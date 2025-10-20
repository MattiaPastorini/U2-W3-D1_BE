package mattiapastorini.U2_W3_D1_BE.Controllers;

import mattiapastorini.U2_W3_D1_BE.DTO.ViaggioDTO;
import mattiapastorini.U2_W3_D1_BE.Entities.Viaggio;
import mattiapastorini.U2_W3_D1_BE.Exceptions.*;
import mattiapastorini.U2_W3_D1_BE.Services.ViaggioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/viaggi")
public class ViaggioController {
    @Autowired
    private ViaggioService viaggioService;

    @GetMapping
    public Page<Viaggio> findAll(Pageable pageable){
        return viaggioService.findAll(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Viaggio createViaggio(@RequestBody @Validated ViaggioDTO payload, BindingResult validationResult){
        if (validationResult.hasErrors()){
            throw new BadRequestException("Ci sono stati errori nella validazione");
        }
        return viaggioService.save(payload);
    }

    @GetMapping("/{viaggioId}")
    public Viaggio findById(@PathVariable Long viaggioId){
        return viaggioService.findById(viaggioId);
    }

    @PutMapping("/{viaggioId}")
    public Viaggio findByIdAndUpdate(@PathVariable Long viaggioId, @RequestBody @Validated ViaggioDTO payload, BindingResult validationResult){
        if (validationResult.hasErrors()){
            throw new BadRequestException("Ci sono stati errori nella validazione");
        }
        return viaggioService.findByIdAndUpdate(viaggioId, payload);
    }

    @DeleteMapping("/{viaggioId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable Long viaggioId){
        viaggioService.findByIdAndDelete(viaggioId);
    }

}
