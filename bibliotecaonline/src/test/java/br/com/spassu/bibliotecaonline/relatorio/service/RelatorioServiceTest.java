package br.com.spassu.bibliotecaonline.relatorio.service;

import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.livro.service.LivroService;
import net.sf.jasperreports.engine.JRException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RelatorioServiceTest {

    @Mock
    private LivroService livroService;

    @InjectMocks
    private RelatorioService relatorioService;

    @Test
    void exportarRelatorio_comListaAutores_retornaBytes() throws JRException {
        List<LivroAutorAssuntoDto> mockDados = List.of(
                new LivroAutorAssuntoDto("Amanda", "A seleção", "Romance")
        );
        Mockito.when(livroService.listarPorAutor()).thenReturn(mockDados);

        byte[] pdf = relatorioService.exportarRelatorio();

        assertThat(pdf).isNotNull();
        assertThat(pdf.length).isGreaterThan(0);
        verify(livroService, times(1)).listarPorAutor();
    }
}