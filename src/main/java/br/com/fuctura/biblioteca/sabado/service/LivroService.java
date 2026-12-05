package br.com.fuctura.biblioteca.sabado.service;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import br.com.fuctura.biblioteca.sabado.exception.ObjectNotFoundException;
import br.com.fuctura.biblioteca.sabado.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public Livro findById(Integer id) {
        Optional<Livro> livro = livroRepository.findById(id);
        //return livro.orElseThrow(() -> new ObjectNotFoundException("Livro não encontrada!"));
        if (livro.isEmpty()) {
            throw new ObjectNotFoundException("Livro não encontrada!");
        }
        return livro.get();
    }

    public List<Livro> findByTitulo(String titulo) {
        return livroRepository.findByTituloContainingIgnoreCase(titulo);
    }






    public void delete(Integer id) {
        findById(id);
        livroRepository.deleteById(id);
    }
}
