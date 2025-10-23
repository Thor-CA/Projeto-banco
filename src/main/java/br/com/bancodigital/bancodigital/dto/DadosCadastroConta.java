package br.com.bancodigital.bancodigital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record DadosCadastroConta(
       @NotBlank
       String cpf,
        @NotNull
        BigDecimal saldoInicial) {
}
