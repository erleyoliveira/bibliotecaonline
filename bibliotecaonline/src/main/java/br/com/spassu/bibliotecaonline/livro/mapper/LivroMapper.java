package br.com.spassu.bibliotecaonline.livro.mapper;

import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroResumidoDto;
import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import br.com.spassu.bibliotecaonline.util.MapperGenerico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LivroMapper extends MapperGenerico<Livro, LivroDto> {

    @Mapping(target = "autores", ignore = true)
    @Mapping(target = "assuntos", ignore = true)
    LivroDto toDto(Livro livro);

    LivroDto toDtoFromDtoResumido(LivroResumidoDto livroResumidoDto);

    Livro toEntityFromDtoResumido(LivroResumidoDto livroResumidoDto);
}
