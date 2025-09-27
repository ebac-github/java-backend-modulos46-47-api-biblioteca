package br.com.ebac.biblioteca.repository;

import br.com.ebac.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    @Query("SELECT l FROM Livro l WHERE l.titulo LIKE %:titulo%")
    List<Livro> procurarLivrosPorTitulo(@Param("titulo") String titulo);

    @Query("SELECT l FROM Livro l JOIN l.categorias c WHERE c.nome = :nomeCategoria")
    List<Livro> buscarLivrosPorNomeDaCategoria(@Param("nomeCategoria") String nomeCategoria);
}
