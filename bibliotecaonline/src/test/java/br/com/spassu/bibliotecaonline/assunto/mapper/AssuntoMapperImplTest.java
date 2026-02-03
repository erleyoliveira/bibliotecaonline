package br.com.spassu.bibliotecaonline.assunto.mapper;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoResumidoDto;
import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class AssuntoMapperImplTest {

    private final AssuntoMapper assuntoMapper = Mappers.getMapper(AssuntoMapper.class);

    @Test
    void toEntity() {
        AssuntoDto assuntoDto = new AssuntoDto(1L, "Carla", null);

        Assunto assunto = this.assuntoMapper.toEntity(assuntoDto);
        Assertions.assertThat(assunto).isNotNull();
        Assertions.assertThat(assunto.getId()).isEqualTo(1L);
        Assertions.assertThat(assunto.getDescricao()).isEqualTo("Carla");
    }

    @Test
    void toDto() {
        Assunto assunto = new Assunto(1L, "Ana", null);

        AssuntoDto assuntoDto = this.assuntoMapper.toDto(assunto);
        Assertions.assertThat(assuntoDto).isNotNull();
        Assertions.assertThat(assuntoDto.getId()).isEqualTo(1L);
        Assertions.assertThat(assuntoDto.getDescricao()).isEqualTo("Ana");
    }

    @Test
    void updateToEntity() {
        Assunto assunto = new Assunto(1L, "Ana", null);
        AssuntoDto assuntoDto = new AssuntoDto(2L, "Carla", null);

        this.assuntoMapper.updateToEntity(assuntoDto, assunto);
        Assertions.assertThat(assunto).isNotNull();
        Assertions.assertThat(assunto.getId()).isEqualTo(1L);
        Assertions.assertThat(assunto.getDescricao()).isEqualTo("Carla");
    }

    @Test
    void toDtoFromDtoResumido() {
        AssuntoDto assuntoDto = this.assuntoMapper.toDtoFromDtoResumido(new AssuntoResumidoDto(1L, "Júlio"));

        Assertions.assertThat(assuntoDto).isNotNull();
        Assertions.assertThat(assuntoDto.getId()).isEqualTo(1L);
        Assertions.assertThat(assuntoDto.getDescricao()).isEqualTo("Júlio");
    }

    @Test
    void toEntityFromDtoResumido() {
        Assunto assuntoDto = this.assuntoMapper.toEntityFromDtoResumido(new AssuntoResumidoDto(1L, "Maria"));

        Assertions.assertThat(assuntoDto).isNotNull();
        Assertions.assertThat(assuntoDto.getId()).isEqualTo(1L);
        Assertions.assertThat(assuntoDto.getDescricao()).isEqualTo("Maria");
    }

}