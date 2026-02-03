package br.com.spassu.bibliotecaonline.autor.mapper;

import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorResumidoDto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import br.com.spassu.bibliotecaonline.util.MapperGenerico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AutorMapper extends MapperGenerico<Autor, AutorDto> {

    @Mapping(target = "livros", ignore = true)
    Autor toEntity(AutorDto autorDto);

    AutorDto toDtoFromDtoResumido(AutorResumidoDto autorResumidoDto);

    List<AutorDto> toDtoFromDtoResumido(List<AutorResumidoDto> autoresResumidoDto);

    Autor toEntityFromDtoResumido(AutorResumidoDto autorResumidoDto);
}
