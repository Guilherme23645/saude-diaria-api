package br.com.depaula.saude.api.model;

import br.com.depaula.saude.api.utils.Qualidade;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "sono")
public class Sono {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Integer horasDormidas;
    private Qualidade qualidade;
    private LocalDate data;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getHorasDormidas() {
        return horasDormidas;
    }

    public void setHorasDormidas(Integer horasDormidas) {
        this.horasDormidas = horasDormidas;
    }

    public Qualidade getQualidade() {
        return qualidade;
    }

    public void setQualidade(Qualidade qualidade) {
        this.qualidade = qualidade;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}
