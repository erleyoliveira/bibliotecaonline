package br.com.spassu.bibliotecaonline.autor.controller;

import br.com.spassu.bibliotecaonline.autor.dto.AutorDto;
import br.com.spassu.bibliotecaonline.autor.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autor")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public ResponseEntity<Page<AutorDto>> listar(
            @PageableDefault(size = 8, sort = "nome") Pageable pageable,
            @RequestParam(required = false, defaultValue = "false") boolean listarTodos) {
        return ResponseEntity.ok(this.autorService.listar(listarTodos ? Pageable.unpaged(pageable.getSort()) : pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDto> consultar(@PathVariable("id") Long id) {
        return ResponseEntity.ok(this.autorService.consultar(id));
    }

    @PostMapping
    public ResponseEntity<AutorDto> incluir(@Valid @RequestBody AutorDto autorDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.autorService.incluir(autorDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorDto> alterar(@PathVariable("id") Long id, @Valid @RequestBody AutorDto autorDto) {
        return ResponseEntity.ok(this.autorService.alterar(id, autorDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AutorDto> excluir(@PathVariable("id") Long id) {
        this.autorService.excluir(id);
        return ResponseEntity.ok().build();
    }
}
