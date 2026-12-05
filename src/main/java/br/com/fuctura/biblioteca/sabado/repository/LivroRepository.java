package br.com.fuctura.biblioteca.sabado.repository;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {

    List<Livro> findByTituloContainingIgnoreCase(String titulo);
    Livro findByTituloIgnoreCase(String titulo);

    //@Query("SELECT l FROM Livro l WHERE l.titulo = :titulo")
    void deleteByTitulo(String titulo);

}
