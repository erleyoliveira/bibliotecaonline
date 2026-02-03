package br.com.spassu.bibliotecaonline.autor.mapper;

import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorResumidoDto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class AutorMapperImplTest {

    private final AutorMapper autorMapper = Mappers.getMapper(AutorMapper.class);

    @Test
    void toEntity() {
        AutorDto autorDto = new AutorDto(1L, "Carla", null);

        Autor autor = this.autorMapper.toEntity(autorDto);
        Assertions.assertThat(autor).isNotNull();
        Assertions.assertThat(autor.getId()).isEqualTo(1L);
        Assertions.assertThat(autor.getNome()).isEqualTo("Carla");
    }

    @Test
    void toDto() {
        Autor autor = new Autor(1L, "Ana", null);

        AutorDto autorDto = this.autorMapper.toDto(autor);
        Assertions.assertThat(autorDto).isNotNull();
        Assertions.assertThat(autorDto.getId()).isEqualTo(1L);
        Assertions.assertThat(autorDto.getNome()).isEqualTo("Ana");
    }

    @Test
    void updateToEntity() {
        Autor autor = new Autor(1L, "Ana", null);
        AutorDto autorDto = new AutorDto(2L, "Carla", null);

        this.autorMapper.updateToEntity(autorDto, autor);
        Assertions.assertThat(autor).isNotNull();
        Assertions.assertThat(autor.getId()).isEqualTo(1L);
        Assertions.assertThat(autor.getNome()).isEqualTo("Carla");
    }

    @Test
    void toDtoFromDtoResumido() {
        AutorDto autorDto = this.autorMapper.toDtoFromDtoResumido(new AutorResumidoDto(1L, "Júlio"));

        Assertions.assertThat(autorDto).isNotNull();
        Assertions.assertThat(autorDto.getId()).isEqualTo(1L);
        Assertions.assertThat(autorDto.getNome()).isEqualTo("Júlio");
    }

    @Test
    void toEntityFromDtoResumido() {
        Autor autorDto = this.autorMapper.toEntityFromDtoResumido(new AutorResumidoDto(1L, "Maria"));

        Assertions.assertThat(autorDto).isNotNull();
        Assertions.assertThat(autorDto.getId()).isEqualTo(1L);
        Assertions.assertThat(autorDto.getNome()).isEqualTo("Maria");
    }
}