package br.com.spassu.bibliotecaonline.livro.controller;

import br.com.spassu.bibliotecaonline.livro.dto.LivroDto;
import br.com.spassu.bibliotecaonline.livro.service.LivroService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livro")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public ResponseEntity<Page<LivroDto>> listar(@PageableDefault(size = 8, sort = "titulo") Pageable pageable) {
        return ResponseEntity.ok(this.livroService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroDto> consultar(@PathVariable("id") Long id) {
        return ResponseEntity.ok(this.livroService.consultar(id));
    }

    @PostMapping
    public ResponseEntity<LivroDto> incluir(@Valid @RequestBody LivroDto livroDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.livroService.incluir(livroDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody LivroDto livroDto) {
        return ResponseEntity.ok(this.livroService.alterar(id, livroDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LivroDto> excluir(@PathVariable("id") Long id) {
        this.livroService.excluir(id);
        return ResponseEntity.ok().build();
    }
}
