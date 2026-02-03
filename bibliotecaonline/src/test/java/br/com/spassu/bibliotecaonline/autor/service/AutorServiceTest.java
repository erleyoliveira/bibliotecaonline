package br.com.spassu.bibliotecaonline.autor.service;

import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorResumidoDto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import br.com.spassu.bibliotecaonline.autor.mapper.AutorMapper;
import br.com.spassu.bibliotecaonline.autor.repository.AutorRepository;
import br.com.spassu.bibliotecaonline.exception.RegistroExistenteException;
import jakarta.persistence.EntityNotFoundException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class AutorServiceTest {

    @Mock
    private AutorRepository autorRepository;

    @Mock
    private AutorMapper autorMapper;

    @InjectMocks
    private AutorService autorService;

    @Test
    void listar_comPaginacao_retornaLista() {
        Page<AutorResumidoDto> autors = new PageImpl<>(List.of(
                new AutorResumidoDto(1L, "Thaís"),
                new AutorResumidoDto(2L, "Antônio"),
                new AutorResumidoDto(3L, "Ana")));
        Mockito.when(this.autorRepository.findAllProjectedBy(any())).thenReturn(autors);
        Mockito.when(this.autorMapper.toDtoFromDtoResumido(any(AutorResumidoDto.class)))
                .thenAnswer(invocation -> {
                    AutorResumidoDto source = invocation.getArgument(0);
                    return new AutorDto(source.getId(), source.getNome(), null);
                });

        Page<AutorDto> autorDtos = this.autorService.listar(Pageable.ofSize(1));
        Assertions.assertThat(autorDtos).isNotEmpty();
        Assertions.assertThat(autorDtos.getContent().getFirst().getId()).isEqualTo(1L);
    }

    @Test
    void consultar_comIdInexistente_retornaException() {
        Mockito.when(this.autorRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.autorService.consultar(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Autor não encontrado!");
    }

    @Test
    void consultar_comIdExistente_retornaAutor() {
        Mockito.when(this.autorRepository.findProjectedById(1L))
                .thenReturn(Optional.of(new AutorResumidoDto(1L, "Maria")));
        Mockito.when(this.autorMapper.toEntityFromDtoResumido(any(AutorResumidoDto.class))).thenReturn(new Autor(1L, "Maria", null));
        Mockito.when(this.autorMapper.toDto(any(Autor.class))).thenReturn(new AutorDto(1L, "Maria", null));

        AutorDto autorDto = this.autorService.consultar(1L);
        Assertions.assertThat(autorDto).isNotNull();
        Assertions.assertThat(autorDto.getId()).isEqualTo(1L);
    }

    @Test
    void incluir_comNomeExistente_retornaException() {
        Mockito.when(this.autorRepository.findByNome("Beatriz")).thenReturn(Optional.of(new AutorResumidoDto(null, "Beatriz")));
        assertThatThrownBy(() -> this.autorService.incluir(new AutorDto(null, "Beatriz", null)))
                .isInstanceOf(RegistroExistenteException.class)
                .hasMessage("Já existe um registro com esse nome: Beatriz");
    }

    @Test
    void incluir_comNomeInexistente_retornaAutorIncluido() {
        AutorDto autorDto = new AutorDto(null, "Beatriz", null);
        Autor autor = new Autor(null, "Beatriz", null);
        Autor autorIncluido = new Autor(1L, "Beatriz", null);

        Mockito.when(this.autorRepository.findByNome("Beatriz")).thenReturn(Optional.empty());
        Mockito.when(this.autorMapper.toEntity(autorDto)).thenReturn(autor);
        Mockito.when(this.autorRepository.save(autor)).thenReturn(autorIncluido);
        Mockito.when(this.autorMapper.toDto(autorIncluido)).thenReturn(new AutorDto(1L, "Beatriz", null));

        AutorDto autorDtoIncluido = this.autorService.incluir(autorDto);
        Assertions.assertThat(autorDtoIncluido).isNotNull();
        Assertions.assertThat(autorDtoIncluido.getId()).isEqualTo(1L);
    }

    @Test
    void alterar_comIdInexistente_retornaException() {
        Mockito.when(this.autorRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.autorService.alterar(1L, new AutorDto(1L, "Maria", null)))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Autor não encontrado!");
    }

    @Test
    void alterar_comNomeExistente_retornaException() {
        Mockito.when(this.autorRepository.findByNome("Beatriz")).thenReturn(Optional.of(new AutorResumidoDto(1L, "Beatriz")));
        assertThatThrownBy(() -> this.autorService.incluir(new AutorDto(1L, "Beatriz", null)))
                .isInstanceOf(RegistroExistenteException.class)
                .hasMessage("Já existe um registro com esse nome: Beatriz");
    }

    @Test
    void alterar_comNomeInexistente_retornaAutorAlterado() {
        AutorResumidoDto autorResumidoDto = new AutorResumidoDto(1L, "Maria");
        Autor autor = new Autor(1L, "Mário", null);
        AutorDto autorDto = new AutorDto(1L, "Mário", null);
        Autor autorAlterado = new Autor(1L, "Maria", null);

        Mockito.when(this.autorRepository.findProjectedById(1L)).thenReturn(Optional.of(autorResumidoDto));
        Mockito.when(this.autorMapper.toEntityFromDtoResumido(autorResumidoDto)).thenReturn(autor);
        Mockito.when(this.autorRepository.save(autor)).thenReturn(autorAlterado);
        Mockito.when(this.autorMapper.toDto(autorAlterado)).thenReturn(new AutorDto(1L, "Maria", null));

        AutorDto autorDtoAlterado = this.autorService.alterar(1L, autorDto);
        Assertions.assertThat(autorDtoAlterado).isNotNull();
        Assertions.assertThat(autorDtoAlterado.getId()).isEqualTo(1L);
    }

    @Test
    void excluir_comIdInexistente_retornaException() {
        Mockito.when(this.autorRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.autorService.excluir(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Autor não encontrado!");
    }

    @Test
    void excluir_comIdExistente_retornaOk() {
        Mockito.when(this.autorRepository.findProjectedById(1L)).thenReturn(Optional.of(new AutorResumidoDto(1L, "Beatriz")));
        Mockito.doNothing().when(this.autorRepository).delete(any());
        this.autorService.excluir(1L);
    }

    @Test
    void listarPorLivroId() {
        List<AutorResumidoDto> autors = List.of(new AutorResumidoDto(1L, "Beatriz"), new AutorResumidoDto(2L, "Thaís"));
        Mockito.when(this.autorRepository.findAllByLivrosId(1L))
                .thenReturn(autors);
        Mockito.when(this.autorMapper.toDtoFromDtoResumido(autors))
                .thenReturn(List.of(new AutorDto(1L, "Beatriz", null), new AutorDto(2L, "Thaís", null)));

        List<AutorDto> autorDtos = this.autorService.listarPorLivroId(1L);
        Assertions.assertThat(autorDtos).isNotEmpty();
        Assertions.assertThat(autorDtos.getFirst().getId()).isEqualTo(1L);
    }
}
