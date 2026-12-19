package br.com.fuctura.biblioteca.sabado.controller;

import br.com.fuctura.biblioteca.sabado.domain.Livro;
import br.com.fuctura.biblioteca.sabado.dto.LivroDto;
import br.com.fuctura.biblioteca.sabado.service.LivroService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.modelmapper.ModelMapper;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LivroControllerTest {

    @InjectMocks
    private LivroController livroController;

    @Mock
    private LivroService livroService;

    @Mock
    private ModelMapper modelMapper;

    private Livro livro;
    private LivroDto livroDto;

    @BeforeEach
    void setUp() {
        livro = new Livro();
        livro.setId(1);

        livroDto = new LivroDto();
        livroDto.setId(1);
    }

    // TESTE DO GET POR ID
    @Test
    void deveBuscarLivroPorId() {

        when(livroService.findById(1))
                .thenReturn(livro);

        when(modelMapper.map(livro, LivroDto.class))
                .thenReturn(livroDto);

        ResponseEntity<LivroDto> response =
                livroController.findById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());

        verify(livroService, times(1)).findById(1);
    }

    // TESTE DO GET POR TITULO
    @Test
    void deveBuscarLivroPorTitulo() {

        String titulo = "Java";

        when(livroService.findByTitulo(titulo))
                .thenReturn(List.of(livro));

        when(modelMapper.map(livro, LivroDto.class))
                .thenReturn(livroDto);

        ResponseEntity<List<LivroDto>> response =
                livroController.findByTitulo(titulo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(1, response.getBody().get(0).getId());

        verify(livroService, times(1)).findByTitulo(titulo);
    }

    // TESTE DO GET POR CATEGORIA
    @Test
    void deveBuscarLivrosPorCategoriaId() {

        Integer categoriaId = 1;

        when(livroService.buscarPorCategoriaId(categoriaId))
                .thenReturn(List.of(livro));

        when(modelMapper.map(livro, LivroDto.class))
                .thenReturn(livroDto);

        ResponseEntity<List<LivroDto>> response =
                livroController.findAllByCategoriaId(categoriaId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());

        verify(livroService, times(1))
                .buscarPorCategoriaId(categoriaId);
    }

    // TESTE DO POST
    @Test
    void deveSalvarLivro() {

        Integer categoriaId = 1;

        when(modelMapper.map(livroDto, Livro.class))
                .thenReturn(livro);

        when(livroService.save(livro, categoriaId))
                .thenReturn(livro);

        when(modelMapper.map(livro, LivroDto.class))
                .thenReturn(livroDto);

        ResponseEntity<LivroDto> response =
                livroController.save(categoriaId, livroDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());

        verify(livroService, times(1))
                .save(livro, categoriaId);
    }

    // TESTE DO PUT
    @Test
    void deveAtualizarLivro() {

        Integer id = 1;
        Integer categoriaId = 2;

        when(livroService.update(eq(categoriaId), any(Livro.class)))
                .thenReturn(livro);

        ResponseEntity<LivroDto> response =
                livroController.update(id, categoriaId, livroDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(id, response.getBody().getId());

        verify(livroService, times(1))
                .update(eq(categoriaId), any(Livro.class));
    }

    // TESTE DO DELETE POR ID
    @Test
    void deveDeletarLivroPorId() {

        Integer id = 1;

        doNothing().when(livroService).delete(id);

        ResponseEntity<Void> response =
                livroController.delete(id);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        verify(livroService, times(1)).delete(id);
    }

    // TESTE DO DELETE POR TITULO
    @Test
    void deveDeletarLivroPorTitulo() {

        String titulo = "Java";

        doNothing().when(livroService).deleteByTitulo(titulo);

        ResponseEntity<Void> response =
                livroController.deleteByTitulo(titulo);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        verify(livroService, times(1))
                .deleteByTitulo(titulo);
    }
}