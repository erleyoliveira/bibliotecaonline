package br.com.spassu.bibliotecaonline.util;

import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

public interface MapperGenerico<E, D> {

    D toDto(E entity);
    E toEntity(D dto);
    List<D> toDto(List<E> entities);

    @Mapping(target = "id", ignore = true)
    void updateToEntity(D dto, @MappingTarget E entity);
}
