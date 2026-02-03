package br.com.spassu.bibliotecaonline.autor.entity;

import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_au")
    private Long id;

    @Column(length = 40, nullable = false)
    private String nome;

    @ManyToMany
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "cod_au"),
            inverseJoinColumns = @JoinColumn(name = "cod_l"))
    private List<Livro> livros;
}
