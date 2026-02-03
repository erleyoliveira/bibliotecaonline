package br.com.spassu.bibliotecaonline.autor.service;

import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.dto.AutorResumidoDto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import br.com.spassu.bibliotecaonline.autor.mapper.AutorMapper;
import br.com.spassu.bibliotecaonline.autor.repository.AutorRepository;
import br.com.spassu.bibliotecaonline.exception.RegistroExistenteException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public AutorService(AutorRepository autorRepository, AutorMapper autorMapper) {
        this.autorRepository = autorRepository;
        this.autorMapper = autorMapper;
    }

    public Page<AutorDto> listar(Pageable pageable) {
        Page<AutorResumidoDto> paginacao = this.autorRepository.findAllProjectedBy(pageable);
        return paginacao.map(this.autorMapper::toDtoFromDtoResumido);
    }

    public AutorDto consultar(Long id) {
        return this.autorMapper.toDto(findById(id));
    }

    public AutorDto incluir(AutorDto autorDto) {
        validarExistente(autorDto.getNome());
        Autor autor = this.autorRepository.save(this.autorMapper.toEntity(autorDto));
        return this.autorMapper.toDto(autor);
    }

    public AutorDto alterar(Long id, AutorDto autorDto) {
        Autor autorConsultado = findById(id);
        this.autorMapper.updateToEntity(autorDto, autorConsultado);
        return this.autorMapper.toDto(this.autorRepository.save(autorConsultado));
    }

    public void excluir(Long id) {
        this.autorRepository.delete(findById(id));
    }

    private Autor findById(Long id) {
        AutorResumidoDto autorResumidoDto = this.autorRepository.findProjectedById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado!"));
        return this.autorMapper.toEntityFromDtoResumido(autorResumidoDto);
    }

    public List<AutorDto> listarPorLivroId(Long livroId) {
        return this.autorMapper.toDtoFromDtoResumido(this.autorRepository.findAllByLivrosId(livroId));
    }

    private void validarExistente(String nome) {
        this.autorRepository.findByNome(nome).ifPresent(autor -> {
            throw new RegistroExistenteException("Já existe um registro com esse nome: " + nome);
        });
    }
}
