package br.com.spassu.bibliotecaonline.exception;

import lombok.Builder;
import lombok.Getter;

import java.util.Date;
import java.util.List;

@Builder
@Getter
public class Erro {

    private Integer codigo;
    private String status;
    private List<String> mensagensErro;
    private String mensagemExcecao;
    private Date data;
}
