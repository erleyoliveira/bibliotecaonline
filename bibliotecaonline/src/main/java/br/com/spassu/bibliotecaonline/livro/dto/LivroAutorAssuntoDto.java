package br.com.spassu.bibliotecaonline.livro.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivroAutorAssuntoDto {

    private String autor;
    private String livro;
    private String assuntos;
}
