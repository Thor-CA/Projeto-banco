package br.com.bancodigital.bancodigital.dto;

import br.com.bancodigital.bancodigital.model.StatusConta;
import jakarta.validation.constraints.NotBlank;

public record DadosAtualizarConta(
        StatusConta status,
        @NotBlank
        String cpf) {
}
