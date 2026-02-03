package br.com.spassu.bibliotecaonline.relatorio.service;

import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.livro.service.LivroService;
import br.com.spassu.bibliotecaonline.relatorio.dto.RelatorioDto;
import br.com.spassu.bibliotecaonline.relatorio.mapper.RelatorioMapper;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RelatorioService {

    private final LivroService livroService;

    public RelatorioService(LivroService livroService) {
        this.livroService = livroService;
    }

    public byte[] exportarRelatorio() throws JRException {
        List<LivroAutorAssuntoDto> dados = this.livroService.listarPorAutor();
        return this.gerarRelatorio(RelatorioMapper.toDtoFromLivroAutorAssuntoDto(dados));
    }

    public byte[] gerarRelatorio(List<RelatorioDto> dados) throws JRException {
        InputStream inputStream = getClass().getResourceAsStream("/reports/relatorio_livros.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dados);

        InputStream logoInput = getClass().getResourceAsStream("/static/images/logo.png");

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("TITULO_RELATORIO", "Listagem de Livros por Autor");
        parametros.put("LOGO", logoInput);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
