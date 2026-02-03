package br.com.spassu.bibliotecaonline.assunto.repository;

import br.com.spassu.bibliotecaonline.assunto.dto.AssuntoResumidoDto;
import br.com.spassu.bibliotecaonline.assunto.entity.Assunto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssuntoRepository extends JpaRepository<Assunto, Long> {

    @Query(value = "select a.cod_as as id, a.descricao as descricao from livro_assunto la " +
            "left join assunto a on a.cod_as = la.cod_as where la.cod_l = :id", nativeQuery = true)
    List<AssuntoResumidoDto> findAllByLivrosId(@Param("id") Long assuntoId);

    Optional<AssuntoResumidoDto> findByDescricao(@Param("descricao") String descricao);

    Page<AssuntoResumidoDto> findAllProjectedBy(Pageable pageable);

    Optional<AssuntoResumidoDto> findProjectedById(Long id);
}
