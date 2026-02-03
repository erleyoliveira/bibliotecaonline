package br.com.spassu.bibliotecaonline.relatorio.mapper;

import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.relatorio.dto.RelatorioDto;

import java.util.List;
import java.util.stream.Collectors;

public class RelatorioMapper {

    private RelatorioMapper() {
        throw new UnsupportedOperationException("Classe utilitária não deve ser instanciada");
    }

    public static List<RelatorioDto> toDtoFromLivroAutorAssuntoDto(List<LivroAutorAssuntoDto> livroAutorAssuntoDto) {
        return livroAutorAssuntoDto.stream()
                .collect(Collectors.groupingBy(
                        LivroAutorAssuntoDto::getAutor,
                        Collectors.mapping(item -> new RelatorioDto.RelatorioLivroDto(
                                item.getLivro(),
                                item.getAssuntos()
                        ), Collectors.toList())
                ))
                .entrySet().stream()
                .map(entry -> new RelatorioDto(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }
}
