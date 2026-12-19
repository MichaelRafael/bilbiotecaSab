package br.com.fuctura.biblioteca.sabado.controller;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import br.com.fuctura.biblioteca.sabado.dto.LivroDto;
import br.com.fuctura.biblioteca.sabado.service.LivroService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livro")
@CrossOrigin("*")
@Slf4j
public class LivroController {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private LivroService livroService;

    @GetMapping("/{id}")
    public ResponseEntity<LivroDto> findById(@PathVariable Integer id) {
        log.info("Buscando livro com id: {}", id);
        Livro livro = livroService.findById(id);
        LivroDto livroDto = modelMapper.map(livro, LivroDto.class);
        log.info("Livro encontrado: {}", livroDto);
        return ResponseEntity.status(HttpStatus.OK).body(livroDto);
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<LivroDto>> findByTitulo(@PathVariable String nome) {
        List<Livro> livros = livroService.findByTitulo(nome);
        return ResponseEntity.status(HttpStatus.OK).body(livros.stream()
                .map(livro -> modelMapper.map(livro, LivroDto.class)).toList());
    }

    @GetMapping
    public ResponseEntity<List<LivroDto>> findAllByCategoriaId(@RequestParam(value = "categoria", defaultValue = "0") Integer categoriaId) {
        List<Livro> livros = livroService.buscarPorCategoriaId(categoriaId);
        return ResponseEntity.status(HttpStatus.OK).body(livros.stream()
                .map(livro -> modelMapper.map(livro, LivroDto.class)).toList());
    }

    @PostMapping
    public ResponseEntity<LivroDto> save(@RequestParam(value = "categoria", defaultValue = "0") Integer categoriaId,
                                         @RequestBody LivroDto livroDto) {
        Livro livro = modelMapper.map(livroDto, Livro.class);
        Livro savedLivro = livroService.save(livro, categoriaId);
        LivroDto savedLivroDto = modelMapper.map(savedLivro, LivroDto.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLivroDto);
    }

    //localhost:8080/livro/1?categoria=1
    @PutMapping("/{id}")
    public ResponseEntity<LivroDto> update(@PathVariable Integer id,
                                           @RequestParam(value = "categoria", defaultValue = "0") Integer categoriaId,
                                           @RequestBody LivroDto livroDto) {
        livroDto.setId(id);
        Livro livro = new Livro(livroDto);
        Livro l = livroService.update(categoriaId, livro);
        LivroDto livroDto1 = new LivroDto(l);
        return ResponseEntity.status(HttpStatus.OK).body(livroDto1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/titulo/{titulo}")
    public ResponseEntity<Void> deleteByTitulo(@PathVariable String titulo) {
        livroService.deleteByTitulo(titulo);
        return ResponseEntity.noContent().build();
    }
}
