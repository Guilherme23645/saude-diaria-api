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
}
