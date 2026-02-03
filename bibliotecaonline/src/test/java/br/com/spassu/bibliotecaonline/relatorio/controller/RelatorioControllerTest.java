package br.com.spassu.bibliotecaonline.relatorio.controller;

import br.com.spassu.bibliotecaonline.relatorio.service.RelatorioService;
import net.sf.jasperreports.engine.JRException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class RelatorioControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private RelatorioService relatorioService;

    @Test
    void exportarRelatorio_comListaAutores_retornaBytes() throws JRException {
        byte[] pdfMock = "%PDF".getBytes();
        Mockito.when(relatorioService.exportarRelatorio()).thenReturn(pdfMock);

        webTestClient.get()
                .uri("/relatorio")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_PDF)
                .expectHeader().valueMatches("Content-Disposition", "form-data; name=\"attachment\"; filename=\"relatorio_livros.pdf\"")
                .expectBody(byte[].class)
                .isEqualTo(pdfMock);
    }
}