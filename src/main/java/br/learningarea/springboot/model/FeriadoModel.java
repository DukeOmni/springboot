package br.learningarea.springboot.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity(name = "feriado_entity")
@Table(name = "feriado_table")
public class FeriadoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(
            name = "feriado_seq_gen",      // name used by @GeneratedValue
            sequenceName = "feriado_seq",  // actual sequence in the DB
            allocationSize = 1              // must match the sequence's INCREMENT BY
    )
    private Long id;
    private LocalDate data;
    private String descricao;

    public FeriadoModel() {
    }

    public FeriadoModel(Long id, LocalDate data, String descricao) {
        this.id = id;
        this.data = data;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "FeriadoModel{" +
                "id=" + id +
                ", data=" + data +
                ", descricao='" + descricao + '\'' +
                '}';
    }
}
