package br.com.spassu.bibliotecaonline.livro.service;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.service.AssuntoService;
import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.service.AutorService;
import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroResumidoDto;
import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import br.com.spassu.bibliotecaonline.livro.mapper.LivroMapper;
import br.com.spassu.bibliotecaonline.livro.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class LivroServiceTest {

    @Mock
    private LivroRepository livroRepository;

    @Mock
    private LivroMapper livroMapper;

    @Mock
    private AutorService autorService;

    @Mock
    private AssuntoService assuntoService;

    @InjectMocks
    private LivroService livroService;

    private LivroDto livroDto;
    private LivroResumidoDto livroResumidoDto;
    private Livro livro;

    @BeforeEach
    public void setup() {
        this.livroDto = new LivroDto(
                1L,
                "Harry Potter",
                "Editora",
                2,
                2005,
                BigDecimal.valueOf(50.45),
                List.of(new AutorDto(1L, "Pedor", null)),
                List.of(new AssuntoDto(1L, "Aventura", null)));
        this.livroResumidoDto = new LivroResumidoDto(1L, "Harry Potter", "Editora", 2, "2005", BigDecimal.valueOf(50.45));
        this.livro = new Livro(1L, "Harry Potter", "Editora", 2, "2005", BigDecimal.valueOf(50.45), null, null);
    }

    @Test
    void listar_comPaginacao_retornaLista() {
        Page<LivroResumidoDto> livros = new PageImpl<>(List.of(livroResumidoDto, livroResumidoDto, livroResumidoDto));
        Mockito.when(this.livroRepository.findAllProjectedBy(any())).thenReturn(livros);
        Mockito.when(this.livroMapper.toDtoFromDtoResumido(any(LivroResumidoDto.class)))
                .thenAnswer(invocation -> {
                    LivroResumidoDto source = invocation.getArgument(0);
                    return new LivroDto(
                            source.getId(),
                            source.getTitulo(),
                            source.getEditora(),
                            source.getEdicao(),
                            Integer.valueOf(source.getAnoPublicacao()),
                            source.getValor(),
                            null,
                            null);
                });

        Page<LivroDto> livroDtos = this.livroService.listar(Pageable.ofSize(1));
        Assertions.assertThat(livroDtos).isNotEmpty();
        Assertions.assertThat(livroDtos.getContent().getFirst().getId()).isEqualTo(1L);
    }

    @Test
    void consultar_comIdInexistente_retornaException() {
        Mockito.when(this.livroRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.livroService.consultar(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Livro não encontrado!");
    }

    @Test
    void consultar_comIdExistente_retornaLivro() {
        Mockito.when(this.livroRepository.findProjectedById(1L))
                .thenReturn(Optional.of(livroResumidoDto));
        Mockito.when(this.livroMapper.toEntityFromDtoResumido(any(LivroResumidoDto.class))).thenReturn(livro);
        Mockito.when(this.livroMapper.toDto(any(Livro.class))).thenReturn(livroDto);
        Mockito.when(this.autorService.listarPorLivroId(1L)).thenReturn(List.of(new AutorDto(1L, "Ana", null)));
        Mockito.when(this.assuntoService.listarPorLivroId(1L)).thenReturn(List.of(new AssuntoDto(1L, "Drama", null)));

        LivroDto livroDto = this.livroService.consultar(1L);
        Assertions.assertThat(livroDto).isNotNull();
        Assertions.assertThat(livroDto.getId()).isEqualTo(1L);
    }

    @Test
    void incluir_comLivro_retornaLivroIncluido() {
        Livro livroIncluido = new Livro(1L, "Harry Potter", "Editora", 2, "2005", BigDecimal.valueOf(50.45), null, null);

        Mockito.when(this.livroMapper.toEntity(livroDto)).thenReturn(livro);
        Mockito.when(this.livroRepository.save(livro)).thenReturn(livroIncluido);
        Mockito.when(this.livroMapper.toDto(livroIncluido))
                .thenReturn(new LivroDto(
                    1L,
                    "Harry Potter",
                    "Editora",
                    2,
                    2005,
                    BigDecimal.valueOf(50.45),
                    List.of(new AutorDto(1L, "Pedor", null)),
                    List.of(new AssuntoDto(1L, "Aventura", null))));

        LivroDto livroDtoIncluido = this.livroService.incluir(livroDto);
        Assertions.assertThat(livroDtoIncluido).isNotNull();
        Assertions.assertThat(livroDtoIncluido.getId()).isEqualTo(1L);
    }

    @Test
    void alterar_comIdInexistente_retornaException() {
        Mockito.when(this.livroRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.livroService.alterar(1L, livroDto))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Livro não encontrado!");
    }

    @Test
    void alterar_comTituloInexistente_retornaLivroAlterado() {
        Livro livroAlterado = new Livro(1L, "Harry Potter", "Editora", 2, "2005", BigDecimal.valueOf(50.45), null, null);

        Mockito.when(this.livroRepository.findProjectedById(1L)).thenReturn(Optional.of(livroResumidoDto));
        Mockito.when(this.livroMapper.toEntityFromDtoResumido(livroResumidoDto)).thenReturn(livro);
        Mockito.when(this.livroRepository.save(livro)).thenReturn(livroAlterado);
        Mockito.when(this.livroMapper.toDto(livroAlterado))
                .thenReturn(new LivroDto(
                        1L,
                        "Harry Potter",
                        "Editora",
                        2,
                        2005,
                        BigDecimal.valueOf(50.45),
                        List.of(new AutorDto(1L, "Pedor", null)),
                        List.of(new AssuntoDto(1L, "Aventura", null))));

        LivroDto livroDtoAlterado = this.livroService.alterar(1L, livroDto);
        Assertions.assertThat(livroDtoAlterado).isNotNull();
        Assertions.assertThat(livroDtoAlterado.getId()).isEqualTo(1L);
    }

    @Test
    void excluir_comIdInexistente_retornaException() {
        Mockito.when(this.livroRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.livroService.excluir(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Livro não encontrado!");
    }

    @Test
    void excluir_comIdExistente_retornaOk() {
        Mockito.when(this.livroRepository.findProjectedById(1L)).thenReturn(Optional.of(livroResumidoDto));
        Mockito.doNothing().when(this.livroRepository).delete(any());
        this.livroService.excluir(1L);
    }

    @Test
    void listarPorAutor_retornaLivrosAgrupadosPorAutor() {
        Mockito.when(this.livroRepository.listarPorAutor()).thenReturn(List.of(
                new LivroAutorAssuntoDto("José", "Duna", "Aventura"),
                new LivroAutorAssuntoDto("Amanda", "Duna", "Aventura")
        ));

        List<LivroAutorAssuntoDto> livroAutorAssuntoDtos = this.livroService.listarPorAutor();

        Assertions.assertThat(livroAutorAssuntoDtos).isNotEmpty();
        Assertions.assertThat(livroAutorAssuntoDtos.getFirst().getAutor()).isEqualTo("José");
    }

}