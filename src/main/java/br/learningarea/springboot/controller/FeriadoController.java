package br.learningarea.springboot.controller;

import br.learningarea.springboot.model.FeriadoModel;
import br.learningarea.springboot.service.FeriadoService;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feriado")
public class FeriadoController {

    private final FeriadoService feriadoService;

    public FeriadoController(FeriadoService feriadoService) {
        this.feriadoService = feriadoService;
    }

    @GetMapping
    public List<FeriadoModel> listFeriado(){
        return feriadoService.listFeriado();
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
