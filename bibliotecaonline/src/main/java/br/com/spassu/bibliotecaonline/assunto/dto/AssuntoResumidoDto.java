package br.com.spassu.bibliotecaonline.assunto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AssuntoResumidoDto {

    private Long id;
    private String descricao;
}
