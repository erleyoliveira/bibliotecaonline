package br.com.spassu.bibliotecaonline.assunto.controller;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.service.AssuntoService;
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
class AssuntoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private AssuntoService assuntoService;

    @Test
    void listar_comRequisicaoInvalida_retornaException() {
        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/assunto")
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
        Page<AssuntoDto> paginaAssunto = new PageImpl<>(List.of(
                new AssuntoDto(1L, "Terror", null),
                new AssuntoDto(2L, "Suspense", null),
                new AssuntoDto(3L, "Comedia", null)));
        Mockito.when(this.assuntoService.listar(any())).thenReturn(paginaAssunto);

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/assunto")
                        .queryParam("listarTodos", "true")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.content.length()").isEqualTo(3);
    }

    @Test
    void listar_comRequisicaoListarPaginado_retornaPrimeiraPagina() {
        Page<AssuntoDto> paginaAssunto = new PageImpl<>(List.of(new AssuntoDto(1L, "Terror", null)));
        Mockito.when(this.assuntoService.listar(argThat(p -> p.getPageSize() == 1))).thenReturn(paginaAssunto);

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/assunto")
                        .queryParam("size", "1")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.content.length()").isEqualTo(1);
    }

    @Test
    void consultar_comIdInexistente_retornaException() {
        Mockito.when(this.assuntoService.consultar(100L)).thenThrow(EntityNotFoundException.class);
        webTestClient.get()
                .uri("/assunto/100")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");
    }

    @Test
    void consultar_comIdExistente_retornaAssunto() {
        Mockito.when(this.assuntoService.consultar(1L)).thenReturn(new AssuntoDto(1L, "Romance", null));
        webTestClient.get()
                .uri("/assunto/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1L);
    }

    @Test
    void incluir_comRequisicaoNaoSuportada_retornaException() {
        webTestClient.post()
                .uri("/assunto/1")
                .exchange()
                .expectStatus().is4xxClientError()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(405)
                .jsonPath("$.mensagensErro[0]").isEqualTo("O método da requisição não é suportado.");
    }

    @Test
    void incluir_comRequisicaoIncompletaSemDescricao_retornaException() {
        webTestClient.post()
                .uri("/assunto")
                .bodyValue(new AssuntoDto())
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("descricao: O campo Descrição é obrigatório");
    }

    @Test
    void incluir_comRequisicaoIncompletaTamanhoMinimo_retornaException() {
        webTestClient.post()
                .uri("/assunto")
                .bodyValue(new AssuntoDto(null, "xx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("descricao: O campo Descrição deve ter entre 3 e 20 caracteres");
    }

    @Test
    void incluir_comRequisicaoIncompletaTamanhoMaximo_retornaException() {
        webTestClient.post()
                .uri("/assunto")
                .bodyValue(new AssuntoDto(null, "xxxxxxxxxxxxxxxxxxxxx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("descricao: O campo Descrição deve ter entre 3 e 20 caracteres");
    }

    @Test
    void incluir_comRequisicaoCompleta_retornaAssuntoIncluir() {
        AssuntoDto assuntoRequisicao = new AssuntoDto(null, "Drama", null);
        AssuntoDto assuntoResposta = new AssuntoDto(1L, "Drama", null);
        Mockito.when(this.assuntoService.incluir(assuntoRequisicao)).thenReturn(assuntoResposta);

        webTestClient.post()
                .uri("/assunto")
                .bodyValue(assuntoRequisicao)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(AssuntoDto.class)
                .isEqualTo(assuntoResposta);
    }

    @Test
    void alterar_comRequisicaoIncompletaSemDescricao_retornaException() {
        webTestClient.put()
                .uri("/assunto/1")
                .bodyValue(new AssuntoDto(1L, null, null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("descricao: O campo Descrição é obrigatório");
    }

    @Test
    void alterar_comRequisicaoIncompletaTamanhoMinimo_retornaException() {
        webTestClient.put()
                .uri("/assunto/1")
                .bodyValue(new AssuntoDto(1L, "xx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("descricao: O campo Descrição deve ter entre 3 e 20 caracteres");
    }

    @Test
    void alterar_comRequisicaoIncompletaTamanhoMaximo_retornaException() {
        webTestClient.put()
                .uri("/assunto/1")
                .bodyValue(new AssuntoDto(1L, "xxxxxxxxxxxxxxxxxxxxx", null))
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro[0]").isEqualTo("descricao: O campo Descrição deve ter entre 3 e 20 caracteres");
    }

    @Test
    void alterar_comIdInexistente_retornaException() {
        AssuntoDto assunto = new AssuntoDto(1L, "Drama", null);
        Mockito.when(this.assuntoService.alterar(1L, assunto)).thenThrow(EntityNotFoundException.class);

        webTestClient.put()
                .uri("/assunto/1")
                .bodyValue(assunto)
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");

    }

    @Test
    void alterar_comRequisicaoCompleta_retornaAssuntoAlterado() {
        AssuntoDto assunto = new AssuntoDto(1L, "Drama", null);
        Mockito.when(this.assuntoService.alterar(1L, assunto)).thenReturn(assunto);

        webTestClient.put()
                .uri("/assunto/1")
                .bodyValue(assunto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AssuntoDto.class)
                .isEqualTo(assunto);
    }

    @Test
    void excluir_comIdInexistente_retornaException() {
        Mockito.doThrow(EntityNotFoundException.class).when(this.assuntoService).excluir(1L);
        webTestClient.delete()
                .uri("/assunto/1")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro[0]").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");
    }

    @Test
    void excluir_comIdExistente_retornaSucesso() {
        Mockito.doNothing().when(this.assuntoService).excluir(1L);
        webTestClient.delete()
                .uri("/assunto/1")
                .exchange()
                .expectStatus().isOk();
    }
}