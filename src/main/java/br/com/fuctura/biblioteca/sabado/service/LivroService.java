package br.com.fuctura.biblioteca.sabado.service;

import br.com.fuctura.biblioteca.sabado.domain.Categoria;
import br.com.fuctura.biblioteca.sabado.domain.Livro;
import br.com.fuctura.biblioteca.sabado.exception.ObjectNotFoundException;
import br.com.fuctura.biblioteca.sabado.repository.LivroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private CategoriaService categoriaService;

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

    public List<Livro> buscarPorCategoriaId(Integer categoriaId) {
        categoriaService.findById(categoriaId); // Verifica se a categoria existe
        List<Livro> list = livroRepository.findAllByCategoriaId(categoriaId);
        if (list.isEmpty()) {
            throw new ObjectNotFoundException("Nenhum livro encontrado para a categoria com ID: " + categoriaId);
        }
        return list;
    }

    public Livro save(Livro livro, Integer categoriaId) {
        Categoria categoria = categoriaService.findById(categoriaId);
        livro.setCategoria(categoria);
        livro.setId(null); // Garante que o ID seja nulo para criar um novo registro
        return livroRepository.save(livro);
    }

    public Livro update(Integer categoriaId, Livro livro) {
        findById(livro.getId()); // Verifica se o livro existe
        Categoria categoria = categoriaService.findById(categoriaId);
        livro.setCategoria(categoria);
        return livroRepository.save(livro);
    }

    public void delete(Integer id) {
        findById(id);
        livroRepository.deleteById(id);
    }

    @Transactional
    public void deleteByTitulo(String titulo) {
        Optional<Livro> livro = livroRepository.findByTituloIgnoreCase(titulo);
        if (livro.isEmpty()) {
            throw new ObjectNotFoundException("Livro não encontrado! Título: " + titulo);
        }
        livroRepository.deleteByTitulo(titulo);
    }
}
