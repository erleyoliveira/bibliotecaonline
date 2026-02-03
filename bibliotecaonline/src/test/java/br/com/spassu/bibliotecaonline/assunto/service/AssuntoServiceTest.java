package br.com.spassu.bibliotecaonline.assunto.service;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoResumidoDto;
import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import br.com.spassu.bibliotecaonline.assunto.mapper.AssuntoMapper;
import br.com.spassu.bibliotecaonline.assunto.repository.AssuntoRepository;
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
import static org.mockito.ArgumentMatchers.*;

@ExtendWith(MockitoExtension.class)
class AssuntoServiceTest {

    @Mock
    private AssuntoRepository assuntoRepository;

    @Mock
    private AssuntoMapper assuntoMapper;

    @InjectMocks
    private AssuntoService assuntoService;

    @Test
    void listar_comPaginacao_retornaLista() {
        Page<AssuntoResumidoDto> assuntos = new PageImpl<>(List.of(
                new AssuntoResumidoDto(1L, "Terror"),
                new AssuntoResumidoDto(2L, "Suspense"),
                new AssuntoResumidoDto(3L, "Comedia")));
        Mockito.when(this.assuntoRepository.findAllProjectedBy(any())).thenReturn(assuntos);
        Mockito.when(this.assuntoMapper.toDtoFromDtoResumido(any(AssuntoResumidoDto.class)))
                .thenAnswer(invocation -> {
                    AssuntoResumidoDto source = invocation.getArgument(0);
                    return new AssuntoDto(source.getId(), source.getDescricao(), null);
                });

        Page<AssuntoDto> assuntoDtos = this.assuntoService.listar(Pageable.ofSize(1));
        Assertions.assertThat(assuntoDtos).isNotEmpty();
        Assertions.assertThat(assuntoDtos.getContent().getFirst().getId()).isEqualTo(1L);
    }

    @Test
    void consultar_comIdInexistente_retornaException() {
        Mockito.when(this.assuntoRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.assuntoService.consultar(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Assunto não encontrado!");
    }

    @Test
    void consultar_comIdExistente_retornaAssunto() {
        Mockito.when(this.assuntoRepository.findProjectedById(1L))
                .thenReturn(Optional.of(new AssuntoResumidoDto(1L, "Ação")));
        Mockito.when(this.assuntoMapper.toEntityFromDtoResumido(any(AssuntoResumidoDto.class))).thenReturn(new Assunto(1L, "Ação", null));
        Mockito.when(this.assuntoMapper.toDto(any(Assunto.class))).thenReturn(new AssuntoDto(1L, "Ação", null));

        AssuntoDto assuntoDto = this.assuntoService.consultar(1L);
        Assertions.assertThat(assuntoDto).isNotNull();
        Assertions.assertThat(assuntoDto.getId()).isEqualTo(1L);
    }

    @Test
    void incluir_comDescricaoExistente_retornaException() {
        Mockito.when(this.assuntoRepository.findByDescricao("Drama")).thenReturn(Optional.of(new AssuntoResumidoDto(null, "Drama")));
        assertThatThrownBy(() -> this.assuntoService.incluir(new AssuntoDto(null, "Drama", null)))
                .isInstanceOf(RegistroExistenteException.class)
                .hasMessage("Já existe um registro com essa descrição: Drama");
    }

    @Test
    void incluir_comDescricaoInexistente_retornaAssuntoIncluido() {
        AssuntoDto assuntoDto = new AssuntoDto(null, "Drama", null);
        Assunto assunto = new Assunto(null, "Drama", null);
        Assunto assuntoIncluido = new Assunto(1L, "Drama", null);

        Mockito.when(this.assuntoRepository.findByDescricao("Drama")).thenReturn(Optional.empty());
        Mockito.when(this.assuntoMapper.toEntity(assuntoDto)).thenReturn(assunto);
        Mockito.when(this.assuntoRepository.save(assunto)).thenReturn(assuntoIncluido);
        Mockito.when(this.assuntoMapper.toDto(assuntoIncluido)).thenReturn(new AssuntoDto(1L, "Drama", null));

        AssuntoDto assuntoDtoIncluido = this.assuntoService.incluir(assuntoDto);
        Assertions.assertThat(assuntoDtoIncluido).isNotNull();
        Assertions.assertThat(assuntoDtoIncluido.getId()).isEqualTo(1L);
    }

    @Test
    void alterar_comIdInexistente_retornaException() {
        Mockito.when(this.assuntoRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.assuntoService.alterar(1L, new AssuntoDto(1L, "Ação", null)))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Assunto não encontrado!");
    }

    @Test
    void alterar_comDescricaoExistente_retornaException() {
        Mockito.when(this.assuntoRepository.findByDescricao("Drama")).thenReturn(Optional.of(new AssuntoResumidoDto(1L, "Drama")));
        assertThatThrownBy(() -> this.assuntoService.incluir(new AssuntoDto(1L, "Drama", null)))
                .isInstanceOf(RegistroExistenteException.class)
                .hasMessage("Já existe um registro com essa descrição: Drama");
    }

    @Test
    void alterar_comDescricaoInexistente_retornaAssuntoAlterado() {
        AssuntoResumidoDto assuntoResumidoDto = new AssuntoResumidoDto(1L, "Ação");
        Assunto assunto = new Assunto(1L, "Comédia", null);
        AssuntoDto assuntoDto = new AssuntoDto(1L, "Comédia", null);
        Assunto assuntoAlterado = new Assunto(1L, "Ação", null);

        Mockito.when(this.assuntoRepository.findProjectedById(1L)).thenReturn(Optional.of(assuntoResumidoDto));
        Mockito.when(this.assuntoMapper.toEntityFromDtoResumido(assuntoResumidoDto)).thenReturn(assunto);
        Mockito.when(this.assuntoRepository.save(assunto)).thenReturn(assuntoAlterado);
        Mockito.when(this.assuntoMapper.toDto(assuntoAlterado)).thenReturn(new AssuntoDto(1L, "Ação", null));

        AssuntoDto assuntoDtoAlterado = this.assuntoService.alterar(1L, assuntoDto);
        Assertions.assertThat(assuntoDtoAlterado).isNotNull();
        Assertions.assertThat(assuntoDtoAlterado.getId()).isEqualTo(1L);
    }

    @Test
    void excluir_comIdInexistente_retornaException() {
        Mockito.when(this.assuntoRepository.findProjectedById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> this.assuntoService.excluir(1L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Assunto não encontrado!");
    }

    @Test
    void excluir_comIdExistente_retornaOk() {
        Mockito.when(this.assuntoRepository.findProjectedById(1L)).thenReturn(Optional.of(new AssuntoResumidoDto(1L, "Drama")));
        Mockito.doNothing().when(this.assuntoRepository).delete(any());
        this.assuntoService.excluir(1L);
    }

    @Test
    void listarPorLivroId() {
        List<AssuntoResumidoDto> assuntos = List.of(new AssuntoResumidoDto(1L, "Drama"), new AssuntoResumidoDto(2L, "Terror"));
        Mockito.when(this.assuntoRepository.findAllByLivrosId(1L))
                .thenReturn(assuntos);
        Mockito.when(this.assuntoMapper.toDtoFromDtoResumido(assuntos))
                .thenReturn(List.of(new AssuntoDto(1L, "Drama", null), new AssuntoDto(2L, "Terror", null)));

        List<AssuntoDto> assuntoDtos = this.assuntoService.listarPorLivroId(1L);
        Assertions.assertThat(assuntoDtos).isNotEmpty();
        Assertions.assertThat(assuntoDtos.getFirst().getId()).isEqualTo(1L);
    }
}