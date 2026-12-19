package br.com.fuctura.biblioteca.sabado.service;

import br.com.fuctura.biblioteca.sabado.domain.Categoria;
import br.com.fuctura.biblioteca.sabado.exception.ObjectNotFoundException;
import br.com.fuctura.biblioteca.sabado.repository.CategoriaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import javax.xml.catalog.Catalog;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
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

    public Categoria save(Categoria categoria) {
        procurarPorNome(categoria);
        return categoriaRepository.save(categoria);
    }

    public Categoria update(Categoria categoria) {
        findById(categoria.getId());
        procurarPorNome(categoria);
        return categoriaRepository.save(categoria);
    }

    public void delete(Integer id) {
        Categoria cat = findById(id);
        if (cat.getLivros().size() > 0) {
            throw new DataIntegrityViolationException("Não é possível excluir uma categoria que possui livros associados!");
        }
        categoriaRepository.deleteById(id);
    }

    private void procurarPorNome(Categoria categoria) {
        Optional<Categoria> cat = categoriaRepository.findByNomeIgnoreCase(categoria.getNome());
        if (cat.isPresent()) {
            if (cat.get().getId() != categoria.getId()) {
                throw new IllegalArgumentException("Categoria já cadastrada com este nome: " + categoria.getNome());
            }
        }
    }
}
