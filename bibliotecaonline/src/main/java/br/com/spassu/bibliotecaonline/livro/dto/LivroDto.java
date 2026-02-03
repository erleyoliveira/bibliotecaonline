package br.com.spassu.bibliotecaonline.livro.dto;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class LivroDto {

    private Long id;

    @NotBlank(message = "O campo Título é obrigatório")
    @Size(min = 3, max = 40, message = "O campo Título deve ter entre {min} e {max} caracteres")
    private String titulo;

    @NotBlank(message = "O campo Editora é obrigatório")
    @Size(min = 3, max = 40, message = "O campo Editora deve ter entre {min} e {max} caracteres")
    private String editora;

    @NotNull(message = "O campo Edição é obrigatório")
    @Max(value = 99, message = "O campo Edição não deve ser maior que {value}")
    private Integer edicao;

    @NotNull(message = "O campo Ano de Publicação é obrigatório")
    @Max(value = 2026, message = "O campo Ano de Publicação não deve ser maior que o ano atual")
    private Integer anoPublicacao;

    @NotNull(message = "O campo Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "O valor mínimo permitido é 0.01")
    @Digits(integer = 5, fraction = 2, message = "O campo Valor deve ter no máximo {integer} dígitos inteiros e {fraction} casas decimais")
    private BigDecimal valor;

    @NotEmpty(message = "O campo Autores deve possuir ao menos um autor")
    private List<AutorDto> autores;

    @NotEmpty(message = "O campo Assuntos deve possuir ao menos um assunto")
    private List<AssuntoDto> assuntos;
}
