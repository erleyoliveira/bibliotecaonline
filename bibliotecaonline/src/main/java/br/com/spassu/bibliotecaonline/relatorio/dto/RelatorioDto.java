package br.com.spassu.bibliotecaonline.relatorio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelatorioDto {

    private String autor;
    private List<RelatorioLivroDto> livros;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RelatorioLivroDto {

        private String titulo;
        private String assuntos;
    }
}
