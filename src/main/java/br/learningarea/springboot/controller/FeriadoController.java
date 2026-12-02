package br.learningarea.springboot.controller;

import br.learningarea.springboot.model.FeriadoModel;
import br.learningarea.springboot.service.FeriadoService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feriado")
public class FeriadoController {

    private final FeriadoService feriadoService;

    public FeriadoController(FeriadoService feriadoService) {
        this.feriadoService = feriadoService;
    }

    @GetMapping
    public Page<FeriadoModel> listFeriado(@ParameterObject Pageable pageable){
        return feriadoService.listFeriado(pageable);
    }
    @PostMapping
    public FeriadoModel createFeriado(@RequestBody FeriadoModel feriadoModel){
        return feriadoService.createFeriado(feriadoModel);
    }
    @PutMapping("/{id}")
    public FeriadoModel updateFeriado(@PathVariable Long id, @RequestBody FeriadoModel feriadoModel) throws NotFoundException {
        return this.feriadoService.updateFeriado(id,feriadoModel);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deleteFeriado(@PathVariable Long id){
        this.feriadoService.deleteFeriado(id);
        return ResponseEntity.ok().build();
    }
}
