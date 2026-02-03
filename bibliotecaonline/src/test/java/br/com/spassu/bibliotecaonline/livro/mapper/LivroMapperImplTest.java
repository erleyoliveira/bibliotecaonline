package br.com.spassu.bibliotecaonline.livro.mapper;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroResumidoDto;
import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

class LivroMapperImplTest {

    private final LivroMapper livroMapper = Mappers.getMapper(LivroMapper.class);

    @Test
    void toEntity() {
        LivroDto livroDto = new LivroDto(
                1L,
                "Harry Potter",
                "Editora",
                2,
                2005,
                BigDecimal.valueOf(50.45),
                List.of(new AutorDto(1L, "João", null)),
                List.of(new AssuntoDto(1L, "Drama", null)));

        Livro livro = this.livroMapper.toEntity(livroDto);
        Assertions.assertThat(livro).isNotNull();
        Assertions.assertThat(livro.getId()).isEqualTo(1L);
        Assertions.assertThat(livro.getTitulo()).isEqualTo("Harry Potter");
        Assertions.assertThat(livro.getEditora()).isEqualTo("Editora");
        Assertions.assertThat(livro.getEdicao()).isEqualTo(2);
        Assertions.assertThat(livro.getAnoPublicacao()).isEqualTo(String.valueOf(2005));
        Assertions.assertThat(livro.getValor()).isEqualTo(BigDecimal.valueOf(50.45));
        Assertions.assertThat(livro.getAutores().getFirst().getId()).isEqualTo(1L);
        Assertions.assertThat(livro.getAssuntos().getFirst().getId()).isEqualTo(1L);
    }

    @Test
    void toDto() {
        Livro livro = new Livro(
                1L,
                "Harry Potter",
                "Editora",
                2,
                "2005",
                BigDecimal.valueOf(50.45),
                List.of(new Autor(1L, "João", null)),
                List.of(new Assunto(1L, "Drama", null)));

        LivroDto livroDto = this.livroMapper.toDto(livro);
        Assertions.assertThat(livroDto).isNotNull();
        Assertions.assertThat(livroDto.getId()).isEqualTo(1L);
        Assertions.assertThat(livroDto.getTitulo()).isEqualTo("Harry Potter");
        Assertions.assertThat(livroDto.getEditora()).isEqualTo("Editora");
        Assertions.assertThat(livroDto.getEdicao()).isEqualTo(2);
        Assertions.assertThat(livroDto.getAnoPublicacao()).isEqualTo(2005);
        Assertions.assertThat(livroDto.getValor()).isEqualTo(BigDecimal.valueOf(50.45));
        Assertions.assertThat(livroDto.getAutores()).isNull();
        Assertions.assertThat(livroDto.getAssuntos()).isNull();
    }

    @Test
    void updateToEntity() {
        Livro livro = new Livro(
                1L,
                "Harry Potter",
                "Editora",
                2,
                "2005",
                BigDecimal.valueOf(50.45),
                new ArrayList<>(List.of(new Autor(1L, "João", null))),
                new ArrayList<>(List.of(new Assunto(1L, "Drama", null))));

        LivroDto livroDto = new LivroDto(
                2L,
                "Duna",
                "Teste",
                3,
                2025,
                BigDecimal.valueOf(50.45),
                new ArrayList<>(List.of(new AutorDto(1L, "Duda", null))),
                new ArrayList<>(List.of(new AssuntoDto(1L, "Romance", null))));

        this.livroMapper.updateToEntity(livroDto, livro);
        Assertions.assertThat(livro).isNotNull();
        Assertions.assertThat(livro.getId()).isEqualTo(1L);
        Assertions.assertThat(livro.getTitulo()).isEqualTo("Duna");
        Assertions.assertThat(livro.getEditora()).isEqualTo("Teste");
        Assertions.assertThat(livro.getEdicao()).isEqualTo(3);
        Assertions.assertThat(livro.getAnoPublicacao()).isEqualTo(String.valueOf(2025));
        Assertions.assertThat(livro.getValor()).isEqualTo(BigDecimal.valueOf(50.45));
        Assertions.assertThat(livro.getAutores().getFirst().getNome()).isEqualTo("Duda");
        Assertions.assertThat(livro.getAssuntos().getFirst().getDescricao()).isEqualTo("Romance");
    }

    @Test
    void toDtoFromDtoResumido() {
        LivroResumidoDto livroResumidoDto =
                new LivroResumidoDto(1L, "Harry Potter", "Editora", 2, "2005", BigDecimal.valueOf(50.45));

        LivroDto livroDto = this.livroMapper.toDtoFromDtoResumido(livroResumidoDto);

        Assertions.assertThat(livroDto).isNotNull();
        Assertions.assertThat(livroDto.getId()).isEqualTo(1L);
        Assertions.assertThat(livroDto.getTitulo()).isEqualTo("Harry Potter");
        Assertions.assertThat(livroDto.getEditora()).isEqualTo("Editora");
        Assertions.assertThat(livroDto.getEdicao()).isEqualTo(2);
        Assertions.assertThat(livroDto.getAnoPublicacao()).isEqualTo(2005);
        Assertions.assertThat(livroDto.getValor()).isEqualTo(BigDecimal.valueOf(50.45));
        Assertions.assertThat(livroDto.getAutores()).isNull();
        Assertions.assertThat(livroDto.getAssuntos()).isNull();
    }

    @Test
    void toEntityFromDtoResumido() {
        LivroResumidoDto livroResumidoDto =
                new LivroResumidoDto(1L, "Harry Potter", "Editora", 2, "2005", BigDecimal.valueOf(50.45));

        Livro livroDto = this.livroMapper.toEntityFromDtoResumido(livroResumidoDto);

        Assertions.assertThat(livroDto).isNotNull();
        Assertions.assertThat(livroDto.getId()).isEqualTo(1L);
        Assertions.assertThat(livroDto.getTitulo()).isEqualTo("Harry Potter");
        Assertions.assertThat(livroDto.getEditora()).isEqualTo("Editora");
        Assertions.assertThat(livroDto.getEdicao()).isEqualTo(2);
        Assertions.assertThat(livroDto.getAnoPublicacao()).isEqualTo(String.valueOf(2005));
        Assertions.assertThat(livroDto.getValor()).isEqualTo(BigDecimal.valueOf(50.45));
        Assertions.assertThat(livroDto.getAutores()).isNull();
        Assertions.assertThat(livroDto.getAssuntos()).isNull();
    }

}