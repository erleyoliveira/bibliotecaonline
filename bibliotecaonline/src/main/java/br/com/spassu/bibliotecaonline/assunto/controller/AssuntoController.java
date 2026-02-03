package br.com.spassu.bibliotecaonline.assunto.controller;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoDto;
import br.com.spassu.bibliotecaonline.assunto.service.AssuntoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assunto")
public class AssuntoController {

    private final AssuntoService assuntoService;

    public AssuntoController(AssuntoService assuntoService) {
        this.assuntoService = assuntoService;
    }

    @GetMapping
    public ResponseEntity<Page<AssuntoDto>> listar(
            @PageableDefault(size = 8, sort = "descricao") Pageable pageable,
            @RequestParam(required = false, defaultValue = "false") boolean listarTodos) {
        return ResponseEntity.ok(this.assuntoService.listar(listarTodos ? Pageable.unpaged(pageable.getSort()) : pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssuntoDto> consultar(@PathVariable("id") Long id) {
        return ResponseEntity.ok(this.assuntoService.consultar(id));
    }

    @PostMapping
    public ResponseEntity<AssuntoDto> incluir(@Valid @RequestBody AssuntoDto assuntoDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.assuntoService.incluir(assuntoDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssuntoDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody AssuntoDto assuntoDto) {
        return ResponseEntity.ok(this.assuntoService.alterar(id, assuntoDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AssuntoDto> excluir(@PathVariable("id") Long id) {
        this.assuntoService.excluir(id);
        return ResponseEntity.ok().build();
    }
}
