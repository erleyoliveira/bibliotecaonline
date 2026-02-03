package br.com.spassu.bibliotecaonline.assunto.entity;

import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Assunto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_as")
    private Long id;

    @Column(length = 20, nullable = false)
    private String descricao;

    @ManyToMany
    @JoinTable(
            name = "livro_assunto",
            joinColumns = @JoinColumn(name = "cod_as"),
            inverseJoinColumns = @JoinColumn(name = "cod_l"))
    private List<Livro> livros;

}
