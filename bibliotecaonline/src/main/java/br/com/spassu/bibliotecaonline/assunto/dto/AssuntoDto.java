package br.com.spassu.bibliotecaonline.assunto.dto;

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
public class AssuntoDto {

    private Long id;

    @NotBlank(message = "O campo Descrição é obrigatório")
    @Size(min = 3, max = 20, message = "O campo Descrição deve ter entre {min} e {max} caracteres")
    private String descricao;

    private List<LivroDto> livros;
}
