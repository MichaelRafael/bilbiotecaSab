package br.com.fuctura.biblioteca.sabado.dto;

import br.com.fuctura.biblioteca.sabado.domain.Categoria;
import br.com.fuctura.biblioteca.sabado.domain.Livro;
import br.com.fuctura.biblioteca.sabado.enun.Edicao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivroDto {

    private Integer id;
    private String titulo;
    private String autor;
    private String texto;
    private Edicao edicao;
    private Categoria categoria;

    public LivroDto (Livro livro) {
        this.id = livro.getId();
        this.titulo = livro.getTitulo();
        this.autor = livro.getAutor();
        this.texto = livro.getTexto();
        this.edicao = livro.getEdicao();
        this.categoria = livro.getCategoria();
    }
}
