package br.com.fuctura.biblioteca.sabado.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CNPJ;
import org.hibernate.validator.constraints.br.CPF;

@Data
public class CategoriaDto {

    private Integer id;

    @NotNull(message = "O campo NOME não pode ser nulo")
    @Length(min = 3, max = 15, message = "O campo NOME deve conter entre 3 e 15 caracteres")
    private String nome;

    @NotNull(message = "O campo DESCRIÇÃO não pode ser nulo")
    @Length(min = 20,max = 50, message = "O campo DESCRIÇÃO deve conter entre 20 e 50 caracteres")
    private String descricao;
}
