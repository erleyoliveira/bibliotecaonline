package br.com.spassu.bibliotecaonline.livro.controller;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import br.com.spassu.bibliotecaonline.livro.service.LivroService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.argThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class LivroControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private LivroService livroService;

    private LivroDto livroDto;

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
    }

    @Test
    void listar_comRequisicaoListarPaginado_retornaPrimeiraPagina() {
        Page<LivroDto> paginaLivro = new PageImpl<>(List.of(livroDto));
        Mockito.when(this.livroService.listar(argThat(p -> p.getPageSize() == 1))).thenReturn(paginaLivro);

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder.path("/livro")
                        .queryParam("size", "1")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.content.length()").isEqualTo(1);
    }

    @Test
    void consultar_comIdInexistente_retornaException() {
        Mockito.when(this.livroService.consultar(100L)).thenThrow(EntityNotFoundException.class);
        webTestClient.get()
                .uri("/livro/100")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");
    }

    @Test
    void consultar_comIdExistente_retornaLivro() {
        Mockito.when(this.livroService.consultar(1L)).thenReturn(livroDto);
        webTestClient.get()
                .uri("/livro/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1L);
    }

    @Test
    void incluir_comRequisicaoNaoSuportada_retornaException() {
        webTestClient.post()
                .uri("/livro/1")
                .exchange()
                .expectStatus().is4xxClientError()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(405)
                .jsonPath("$.mensagensErro").isEqualTo("O método da requisição não é suportado.");
    }

    @Test
    void incluir_comRequisicaoIncompletaSemInformacoes_retornaException() {
        webTestClient.post()
                .uri("/livro")
                .bodyValue(new LivroDto())
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro").isNotEmpty();
    }

    @Test
    void incluir_comRequisicaoIncompletaTamanhoMinimo_retornaException() {
        livroDto.setId(null);
        livroDto.setTitulo("xx");

        webTestClient.post()
                .uri("/livro")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro").isNotEmpty();
    }

    @Test
    void incluir_comRequisicaoIncompletaTamanhoMaximo_retornaException() {
        livroDto.setId(null);
        livroDto.setTitulo("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");

        webTestClient.post()
                .uri("/livro")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro").isNotEmpty();
    }

    @Test
    void incluir_comRequisicaoCompleta_retornaLivroIncluido() {
        LivroDto livroRequisicao = new LivroDto(
                null,
                "Harry Potter",
                "Editora",
                2,
                2005,
                BigDecimal.valueOf(50.45),
                List.of(new AutorDto(1L, "Pedor", null)),
                List.of(new AssuntoDto(1L, "Aventura", null)));
        LivroDto livroResposta = livroDto;
        Mockito.when(this.livroService.incluir(livroRequisicao)).thenReturn(livroResposta);

        webTestClient.post()
                .uri("/livro")
                .bodyValue(livroRequisicao)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(LivroDto.class)
                .isEqualTo(livroResposta);
    }

    @Test
    void alterar_comRequisicaoIncompletaSemTitulo_retornaException() {
        livroDto.setTitulo(null);

        webTestClient.put()
                .uri("/livro/1")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro").isNotEmpty();
    }

    @Test
    void alterar_comRequisicaoIncompletaTamanhoMinimo_retornaException() {
        livroDto.setEditora("xx");

        webTestClient.put()
                .uri("/livro/1")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro").isNotEmpty();
    }

    @Test
    void alterar_comRequisicaoIncompletaTamanhoMaximo_retornaException() {
        livroDto.setTitulo("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
        webTestClient.put()
                .uri("/livro/1")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensagensErro").isNotEmpty();
    }

    @Test
    void alterar_comIdInexistente_retornaException() {
        Mockito.when(this.livroService.alterar(1L, livroDto)).thenThrow(EntityNotFoundException.class);

        webTestClient.put()
                .uri("/livro/1")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro").isNotEmpty();

    }

    @Test
    void alterar_comRequisicaoCompleta_retornaLivroAlterado() {
        LivroDto livro = new LivroDto(1L, "Harry Potter", "Editora", 2, 2005, BigDecimal.valueOf(50.45), null, null);;
        Mockito.when(this.livroService.alterar(1L, livroDto)).thenReturn(livro);

        webTestClient.put()
                .uri("/livro/1")
                .bodyValue(livroDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(LivroDto.class)
                .isEqualTo(livro);
    }

    @Test
    void excluir_comIdInexistente_retornaException() {
        Mockito.doThrow(EntityNotFoundException.class).when(this.livroService).excluir(1L);
        webTestClient.delete()
                .uri("/livro/1")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.codigo").isEqualTo(404)
                .jsonPath("$.mensagensErro").isEqualTo("Desculpe! Não conseguimos encontrar o que você procura.");
    }

    @Test
    void excluir_comIdExistente_retornaSucesso() {
        Mockito.doNothing().when(this.livroService).excluir(1L);
        webTestClient.delete()
                .uri("/livro/1")
                .exchange()
                .expectStatus().isOk();
    }
}