package br.com.fuctura.biblioteca.sabado.repository;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {

    List<Livro> findByTituloContainingIgnoreCase(String titulo);
    Optional<Livro> findByTituloIgnoreCase(String titulo);

    //@Query("SELECT l FROM Livro l WHERE l.titulo = :titulo")
    void deleteByTitulo(String titulo);

    List<Livro> findAllByCategoriaId(Integer id);
}
