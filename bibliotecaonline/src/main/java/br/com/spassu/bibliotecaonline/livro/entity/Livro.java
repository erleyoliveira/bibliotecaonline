package br.com.spassu.bibliotecaonline.livro.entity;

import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_l")
    private Long id;

    @Column(length = 40, nullable = false)
    private String titulo;

    @Column(length = 40, nullable = false)
    private String editora;

    @Column(nullable = false)
    private Integer edicao;

    @Column(length = 4, nullable = false)
    private String anoPublicacao;

    @Column(precision = 7, scale = 2, nullable = false)
    private BigDecimal valor;

    @ManyToMany
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "cod_l"),
            inverseJoinColumns = @JoinColumn(name = "cod_au"))
    private List<Autor> autores;

    @ManyToMany
    @JoinTable(
            name = "livro_assunto",
            joinColumns = @JoinColumn(name = "cod_l"),
            inverseJoinColumns = @JoinColumn(name = "cod_as"))
    private List<Assunto> assuntos;
}
