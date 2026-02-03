package br.com.spassu.bibliotecaonline.autor.dto;

import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class AutorDto {

    private Long id;

    @NotBlank(message = "O campo Nome é obrigatório")
    @Size(min = 3, max = 40, message = "O campo Nome deve ter entre {min} e {max} caracteres")
    private String nome;

    private List<LivroDto> livros;
}
