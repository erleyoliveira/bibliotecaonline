package br.com.spassu.bibliotecaonline.assunto.mapper;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoResumidoDto;
import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import br.com.spassu.bibliotecaonline.util.MapperGenerico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AssuntoMapper extends MapperGenerico<Assunto, AssuntoDto> {

    @Mapping(target = "livros", ignore = true)
    Assunto toEntity(AssuntoDto assuntoDto);

    AssuntoDto toDtoFromDtoResumido(AssuntoResumidoDto assuntoResumidoDto);

    List<AssuntoDto> toDtoFromDtoResumido(List<AssuntoResumidoDto> assuntosResumidoDto);

    Assunto toEntityFromDtoResumido(AssuntoResumidoDto assuntoResumidoDto);
}
