package br.com.spassu.bibliotecaonline.assunto.service;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoResumidoDto;
import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import br.com.spassu.bibliotecaonline.assunto.mapper.AssuntoMapper;
import br.com.spassu.bibliotecaonline.assunto.repository.AssuntoRepository;
import br.com.spassu.bibliotecaonline.exception.RegistroExistenteException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssuntoService {

    private final AssuntoRepository assuntoRepository;
    private final AssuntoMapper assuntoMapper;

    public AssuntoService(AssuntoRepository assuntoRepository, AssuntoMapper assuntoMapper) {
        this.assuntoRepository = assuntoRepository;
        this.assuntoMapper = assuntoMapper;
    }

    public Page<AssuntoDto> listar(Pageable pageable) {
        Page<AssuntoResumidoDto> paginacao = this.assuntoRepository.findAllProjectedBy(pageable);
        return paginacao.map(this.assuntoMapper::toDtoFromDtoResumido);
    }

    public AssuntoDto consultar(Long id) {
        return this.assuntoMapper.toDto(findById(id));
    }

    public AssuntoDto incluir(AssuntoDto assuntoDto) {
        validarExistente(assuntoDto.getDescricao());
        Assunto assunto = this.assuntoRepository.save(this.assuntoMapper.toEntity(assuntoDto));
        return this.assuntoMapper.toDto(assunto);
    }

    public AssuntoDto alterar(Long id, AssuntoDto assuntoDto) {
        Assunto assuntoConsultado = findById(id);
        this.assuntoMapper.updateToEntity(assuntoDto, assuntoConsultado);
        return this.assuntoMapper.toDto(this.assuntoRepository.save(assuntoConsultado));
    }

    public void excluir(Long id) {
        this.assuntoRepository.delete(findById(id));
    }

    private Assunto findById(Long id) {
        AssuntoResumidoDto assuntoResumidoDto = this.assuntoRepository.findProjectedById(id)
                .orElseThrow(() -> new EntityNotFoundException("Assunto não encontrado!"));
        return this.assuntoMapper.toEntityFromDtoResumido(assuntoResumidoDto);
    }

    public List<AssuntoDto> listarPorLivroId(Long assuntoId) {
        return this.assuntoMapper.toDtoFromDtoResumido(this.assuntoRepository.findAllByLivrosId(assuntoId));
    }

    private void validarExistente(String descricao) {
        this.assuntoRepository.findByDescricao(descricao).ifPresent(assunto -> {
            throw new RegistroExistenteException("Já existe um registro com essa descrição: " + descricao);
        });
    }
}
