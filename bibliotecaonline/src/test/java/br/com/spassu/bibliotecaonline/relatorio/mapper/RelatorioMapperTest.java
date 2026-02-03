package br.com.spassu.bibliotecaonline.relatorio.mapper;

import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.relatorio.dto.RelatorioDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RelatorioMapperTest {

    @Test
    void deveLancarExcecaoAoInstanciarMapper() throws NoSuchMethodException {
        var constructor = RelatorioMapper.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        assertThatThrownBy(constructor::newInstance)
                .hasRootCauseInstanceOf(UnsupportedOperationException.class)
                .hasStackTraceContaining("Classe utilitária não deve ser instanciada");
    }

    @Test
    void toDtoFromLivroAutorAssuntoDto() {
        List<LivroAutorAssuntoDto> livroAutorAssuntoDtos = List.of(
                new LivroAutorAssuntoDto("Thaís", "A culpa é das estrelas", "Romance"),
                new LivroAutorAssuntoDto("Thaís", "Cegueira branca", "Suspense")
        );

        List<RelatorioDto> relatorioDtos = RelatorioMapper.toDtoFromLivroAutorAssuntoDto(livroAutorAssuntoDtos);
        assertThat(relatorioDtos).hasSize(1).extracting(RelatorioDto::getAutor).containsExactly("Thaís");
        assertThat(relatorioDtos.getFirst().getLivros()).hasSize(2)
                .extracting(RelatorioDto.RelatorioLivroDto::getTitulo).containsExactly("A culpa é das estrelas", "Cegueira branca");
        assertThat(relatorioDtos.getFirst().getLivros()).hasSize(2)
                .extracting(RelatorioDto.RelatorioLivroDto::getAssuntos).containsExactly("Romance", "Suspense");
    }
}