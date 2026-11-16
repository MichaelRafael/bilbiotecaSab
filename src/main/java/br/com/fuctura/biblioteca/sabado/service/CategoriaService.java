package br.com.fuctura.biblioteca.sabado.service;

import br.com.fuctura.biblioteca.sabado.domain.Categoria;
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
        return cat.get();
    }

    public List<Categoria> findAll() {
        //List<Categoria> listCat = categoriaRepository.findAll();
        return categoriaRepository.findAll();
    }

    public Categoria save(Categoria categoria){
        //Categoria cat = categoriaRepository.save(categoria);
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
}
