package br.com.spassu.bibliotecaonline.autor.repository;

import br.com.spassu.bibliotecaonline.autor.dto.AutorResumidoDto;
import br.com.spassu.bibliotecaonline.autor.entity.Autor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {

    @Query(value = "select a.cod_au as id, a.nome as nome from livro_autor la " +
            "left join autor a on a.cod_au = la.cod_au where la.cod_l = :id", nativeQuery = true)
    List<AutorResumidoDto> findAllByLivrosId(@Param("id") Long id);

    Optional<AutorResumidoDto> findByNome(@Param("nome") String nome);

    Page<AutorResumidoDto> findAllProjectedBy(Pageable pageable);

    Optional<AutorResumidoDto> findProjectedById(Long id);
}
