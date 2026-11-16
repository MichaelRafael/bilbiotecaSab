package br.com.fuctura.biblioteca.sabado.repository;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {
}
