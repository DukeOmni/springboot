package br.learningarea.springboot.repository;

import br.learningarea.springboot.model.FeriadoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeriadoRepository extends JpaRepository<FeriadoModel,Long> {
}
