package br.com.spassu.bibliotecaonline.livro.service;

import br.com.spassu.bibliotecaonline.assunto.service.AssuntoService;
import br.com.spassu.bibliotecaonline.autor.service.AutorService;
import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroResumidoDto;
import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import br.com.spassu.bibliotecaonline.livro.mapper.LivroMapper;
import br.com.spassu.bibliotecaonline.livro.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final LivroMapper livroMapper;
    private final AutorService autorService;
    private final AssuntoService assuntoService;

    public LivroService(LivroRepository livroRepository,
                        LivroMapper livroMapper,
                        AutorService autorService,
                        AssuntoService assuntoService) {
        this.livroRepository = livroRepository;
        this.livroMapper = livroMapper;
        this.autorService = autorService;
        this.assuntoService = assuntoService;
    }

    public Page<LivroDto> listar(Pageable pageable) {
        Page<LivroResumidoDto> paginacao = this.livroRepository.findAllProjectedBy(pageable);
        return paginacao.map(this.livroMapper::toDtoFromDtoResumido);
    }

    public LivroDto consultar(Long id) {
        LivroDto livroDto = this.livroMapper.toDto(findById(id));
        livroDto.setAutores(this.autorService.listarPorLivroId(livroDto.getId()));
        livroDto.setAssuntos(this.assuntoService.listarPorLivroId(livroDto.getId()));
        return livroDto;
    }

    public LivroDto incluir(LivroDto livroDto) {
        Livro livro = this.livroRepository.save(this.livroMapper.toEntity(livroDto));
        return this.livroMapper.toDto(livro);
    }

    public LivroDto alterar(Long id, LivroDto livroDto) {
        Livro livroConsultado = findById(id);
        this.livroMapper.updateToEntity(livroDto, livroConsultado);
        return this.livroMapper.toDto(this.livroRepository.save(livroConsultado));
    }

    public void excluir(Long id) {
        this.livroRepository.delete(findById(id));
    }

    private Livro findById(Long id) {
        LivroResumidoDto livroResumidoDto = this.livroRepository.findProjectedById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado!"));
        return this.livroMapper.toEntityFromDtoResumido(livroResumidoDto);
    }

    public List<LivroAutorAssuntoDto> listarPorAutor() {
        return this.livroRepository.listarPorAutor();
    }
}
