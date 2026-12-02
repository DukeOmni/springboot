package br.learningarea.springboot.service;

import br.learningarea.springboot.model.FeriadoModel;
import br.learningarea.springboot.repository.FeriadoRepository;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class FeriadoService {

    private final FeriadoRepository feriadoRepository;

    public FeriadoService(FeriadoRepository feriadoRepository) {
        this.feriadoRepository = feriadoRepository;
    }

    public Page<FeriadoModel> listFeriado(Pageable pageable){
        return feriadoRepository.findAll(pageable);
    }
    public FeriadoModel findFeriado(final Long id) throws NotFoundException {
        return feriadoRepository.findById(id).orElseThrow(NotFoundException::new);
    }
    public FeriadoModel createFeriado(final FeriadoModel feriadoModel) {
        return feriadoRepository.save(feriadoModel);
    }
    public FeriadoModel updateFeriado(final Long id,final FeriadoModel newFeriado) throws NotFoundException {
        if (this.feriadoRepository.existsById(id)){
            newFeriado.setId(id);
            return feriadoRepository.save(newFeriado);
        }else {
            throw new NotFoundException();
        }
    }
    //TODO
    public FeriadoModel patchFeriado(final Long id) throws NotFoundException {
        return feriadoRepository.findById(id).orElseThrow(NotFoundException::new);
    }
    public void deleteFeriado(final Long id)  {
            feriadoRepository.deleteById(id);
    }
}
