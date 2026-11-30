package br.com.fuctura.biblioteca.sabado.service;

import br.com.fuctura.biblioteca.sabado.domain.Categoria;
import br.com.fuctura.biblioteca.sabado.exception.ObjectNotFoundException;
import br.com.fuctura.biblioteca.sabado.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.catalog.Catalog;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria findById(Integer id) {
        Optional<Categoria> cat = categoriaRepository.findById(id);
        //return cat.orElseThrow(() -> new ObjectNotFoundException("Categoria não encontrada!"));
        if (cat.isEmpty()) {
            throw new ObjectNotFoundException("Categoria não encontrada!");
        }
        return cat.get();
    }

    public List<Categoria> findAll() {
        List<Categoria> listCat = categoriaRepository.findAll();
        if (listCat.isEmpty()) {
            throw new ObjectNotFoundException("Nenhuma categoria encontrada!");
        }
        return listCat;
    }

    public Categoria save(Categoria categoria){
        procurarPorNome(categoria.getNome());
        return categoriaRepository.save(categoria);
    }

    public Categoria update(Integer id, Categoria categoria){
        Categoria cat = findById(id);
        cat.setNome(categoria.getNome());
        cat.setDescricao(categoria.getDescricao());
        return categoriaRepository.save(cat);
    }

    public void delete(Integer id) {
        categoriaRepository.deleteById(id);
    }

    private void procurarPorNome(String nome) {
        Optional<Categoria> cat = categoriaRepository.findByNomeIgnoreCase(nome);
        if (cat.isPresent()) {
            throw new IllegalArgumentException("Categoria já cadastrada com este nome: " + nome);
        }
    }
}
