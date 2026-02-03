package br.com.spassu.bibliotecaonline.autor.controller;

import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.service.AutorService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class AutorControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private AutorService autorService;

    @Test
    void listar_comRequisicaoInvalida_retornaException() {
        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/autor")
                        .queryParam("listarTodos", "invalidValue")
                        .build())
                .exchange()
                .expectStatus().is5xxServerError()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(500)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Ocorreu um erro inesperado. Tente novamente mais tarde!");
    }

    @Test
    void listar_comRequisicaoListarTodos_retornaTodos() {
        Page<AutorDto> paginaAutor = new PageImpl<>(List.of(
                new AutorDto(1L, "Ana", null),
                new AutorDto(2L, "Bruno", null),
                new AutorDto(3L, "Carla", null)));
        Mockito.when(this.autorService.listar(any())).thenReturn(paginaAutor);

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/autor")
                        .queryParam("listarTodos", "true")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.content.length()").isEqualTo(3);
    }

    @Test
    void listar_comRequisicaoListarPaginado_retornaPrimeiraPagina() {
        Page<AutorDto> paginaAutor = new PageImpl<>(List.of(new AutorDto(1L, "Ana", null)));
        Mockito.when(this.autorService.listar(argThat(p -> p.getPageSize() == 1))).thenReturn(paginaAutor);

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/autor")
                        .queryParam("size", "1")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.content.length()").isEqualTo(1);
    }

    @Test
    void consultar_comIdInexistente_retornaException() {
        Mockito.when(this.autorService.consultar(100L)).thenThrow(EntityNotFoundException.class);
        webTestClient.get()
                .uri("/autor/100")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");
    }

    @Test
    void consultar_comIdExistente_retornaAutor() {
        Mockito.when(this.autorService.consultar(1L)).thenReturn(new AutorDto(1L, "Thiago", null));
        webTestClient.get()
                .uri("/autor/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1L);
    }

    @Test
    void incluir_comRequisicaoNaoSuportada_retornaException() {
        webTestClient.post()
                .uri("/autor/1")
                .exchange()
                .expectStatus().is4xxClientError()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(405)
                .jsonPath("$.mensagensErro[0]").isEqualTo("O método da requisição não é suportado.");
    }

    @Test
    void incluir_comRequisicaoComDadosInvalidos_retornaException() {
        Mockito.when(this.autorService.incluir(any()))
                .thenThrow(new org.springframework.dao.DataIntegrityViolationException("Erro de constraint"));

        webTestClient.post()
                .uri("/autor")
                .bodyValue(new AutorDto(null, "Teste", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("A requisição possui informações inválidas.");
    }

    @Test
    void incluir_comRequisicaoIncompletaSemNome_retornaException() {
        webTestClient.post()
                .uri("/autor")
                .bodyValue(new AutorDto())
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("nome: O campo Nome é obrigatório");
    }

    @Test
    void incluir_comRequisicaoIncompletaTamanhoMinimo_retornaException() {
        webTestClient.post()
                .uri("/autor")
                .bodyValue(new AutorDto(null, "xx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("nome: O campo Nome deve ter entre 3 e 40 caracteres");
    }

    @Test
    void incluir_comRequisicaoIncompletaTamanhoMaximo_retornaException() {
        webTestClient.post()
                .uri("/autor")
                .bodyValue(new AutorDto(null, "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("nome: O campo Nome deve ter entre 3 e 40 caracteres");
    }

    @Test
    void incluir_comRequisicaoCompleta_retornaAutorIncluido() {
        AutorDto autorRequisicao = new AutorDto(null, "João", null);
        AutorDto autorResposta = new AutorDto(1L, "João", null);
        Mockito.when(this.autorService.incluir(autorRequisicao)).thenReturn(autorResposta);

        webTestClient.post()
                .uri("/autor")
                .bodyValue(autorRequisicao)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(AutorDto.class)
                .isEqualTo(autorResposta);
    }

    @Test
    void alterar_comRequisicaoIncompletaSemNome_retornaException() {
        webTestClient.put()
                .uri("/autor/1")
                .bodyValue(new AutorDto(1L, null, null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("nome: O campo Nome é obrigatório");
    }

    @Test
    void alterar_comRequisicaoIncompletaTamanhoMinimo_retornaException() {
        webTestClient.put()
                .uri("/autor/1")
                .bodyValue(new AutorDto(1L, "xx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("nome: O campo Nome deve ter entre 3 e 40 caracteres");
    }

    @Test
    void alterar_comRequisicaoIncompletaTamanhoMaximo_retornaException() {
        webTestClient.put()
                .uri("/autor/1")
                .bodyValue(new AutorDto(1L, "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("nome: O campo Nome deve ter entre 3 e 40 caracteres");
    }

    @Test
    void alterar_comIdInexistente_retornaException() {
        AutorDto autor = new AutorDto(1L, "Carlos", null);
        Mockito.when(this.autorService.alterar(1L, autor)).thenThrow(EntityNotFoundException.class);

        webTestClient.put()
                .uri("/autor/1")
                .bodyValue(autor)
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");

    }

    @Test
    void alterar_comRequisicaoCompleta_retornaAutorAlterado() {
        AutorDto autor = new AutorDto(1L, "Júlia", null);
        Mockito.when(this.autorService.alterar(1L, autor)).thenReturn(autor);

        webTestClient.put()
                .uri("/autor/1")
                .bodyValue(autor)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AutorDto.class)
                .isEqualTo(autor);
    }

    @Test
    void excluir_comIdInexistente_retornaException() {
        Mockito.doThrow(EntityNotFoundException.class).when(this.autorService).excluir(1L);
        webTestClient.delete()
                .uri("/autor/1")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");
    }

    @Test
    void excluir_comIdExistente_retornaSucesso() {
        Mockito.doNothing().when(this.autorService).excluir(1L);
        webTestClient.delete()
                .uri("/autor/1")
                .exchange()
                .expectStatus().isOk();
    }
}