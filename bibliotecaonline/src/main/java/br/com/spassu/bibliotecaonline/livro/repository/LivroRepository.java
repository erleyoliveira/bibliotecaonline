package br.com.spassu.bibliotecaonline.livro.repository;

import br.com.spassu.bibliotecaonline.livro.dto.LivroAutorAssuntoDto;
import br.com.spassu.bibliotecaonline.livro.dto.LivroResumidoDto;
import br.com.spassu.bibliotecaonline.livro.entity.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    Page<LivroResumidoDto> findAllProjectedBy(Pageable pageable);

    Optional<LivroResumidoDto> findProjectedById(Long id);


    @Query(value = "select * from vw_relatorio_livros", nativeQuery = true)
    List<LivroAutorAssuntoDto> listarPorAutor();
}
