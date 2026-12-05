package br.com.fuctura.biblioteca.sabado.controller;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import br.com.fuctura.biblioteca.sabado.dto.LivroDto;
import br.com.fuctura.biblioteca.sabado.service.LivroService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livro")
public class LivroController {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private LivroService livroService;

    @GetMapping("/{id}")
    public ResponseEntity<LivroDto> findById(@PathVariable Integer id) {
        Livro livro = livroService.findById(id);
        LivroDto livroDto = modelMapper.map(livro, LivroDto.class);
        return ResponseEntity.status(HttpStatus.OK).body(livroDto);
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<LivroDto>> findByTitulo(@PathVariable String nome) {
        List<Livro> livros = livroService.findByTitulo(nome);
        return ResponseEntity.status(HttpStatus.OK).body(livros.stream()
                .map(livro -> modelMapper.map(livro, LivroDto.class)).toList());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
