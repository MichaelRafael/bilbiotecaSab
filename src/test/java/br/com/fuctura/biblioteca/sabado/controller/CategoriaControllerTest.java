package br.com.fuctura.biblioteca.sabado.controller;

import br.com.fuctura.biblioteca.sabado.domain.Categoria;
import br.com.fuctura.biblioteca.sabado.dto.CategoriaDto;
import br.com.fuctura.biblioteca.sabado.service.CategoriaService;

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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaControllerTest {

    @InjectMocks
    private CategoriaController categoriaController;

    @Mock
    private CategoriaService categoriaService;

    @Mock
    private ModelMapper modelMapper;

    private Categoria categoria;
    private CategoriaDto categoriaDto;

    @BeforeEach
    void setUp() {

        categoria = new Categoria();
        categoria.setId(1);

        categoriaDto = new CategoriaDto();
        categoriaDto.setId(1);
    }

    // TESTE DO GET POR ID
    @Test
    void deveBuscarCategoriaPorId() {

        when(categoriaService.findById(1))
                .thenReturn(categoria);

        when(modelMapper.map(categoria, CategoriaDto.class))
                .thenReturn(categoriaDto);

        ResponseEntity<CategoriaDto> response =
                categoriaController.findById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());

        verify(categoriaService, times(1)).findById(1);
    }

    // TESTE DO GET ALL
    @Test
    void deveListarTodasCategorias() {

        when(categoriaService.findAll())
                .thenReturn(List.of(categoria));

        when(modelMapper.map(categoria, CategoriaDto.class))
                .thenReturn(categoriaDto);

        ResponseEntity<List<CategoriaDto>> response =
                categoriaController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());

        verify(categoriaService, times(1)).findAll();
    }

    // TESTE DO POST
    @Test
    void deveSalvarCategoria() {

        when(modelMapper.map(categoriaDto, Categoria.class))
                .thenReturn(categoria);

        when(categoriaService.save(categoria))
                .thenReturn(categoria);

        when(modelMapper.map(categoria, CategoriaDto.class))
                .thenReturn(categoriaDto);

        ResponseEntity<CategoriaDto> response =
                categoriaController.save(categoriaDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());

        verify(categoriaService, times(1)).save(categoria);
    }

    // TESTE DO PUT
    @Test
    void deveAtualizarCategoria() {

        when(modelMapper.map(categoriaDto, Categoria.class))
                .thenReturn(categoria);

        when(categoriaService.update(categoria))
                .thenReturn(categoria);

        when(modelMapper.map(categoria, CategoriaDto.class))
                .thenReturn(categoriaDto);

        ResponseEntity<CategoriaDto> response =
                categoriaController.update(1, categoriaDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());

        verify(categoriaService, times(1)).update(categoria);
    }

    // TESTE DO DELETE
    @Test
    void deveDeletarCategoria() {

        doNothing().when(categoriaService).delete(1);

        ResponseEntity<Void> response =
                categoriaController.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(categoriaService, times(1)).delete(1);
    }
}