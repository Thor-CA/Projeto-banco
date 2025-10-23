package br.com.bancodigital.bancodigital.dto;

import br.com.bancodigital.bancodigital.model.Conta;
import br.com.bancodigital.bancodigital.model.StatusConta;

import java.math.BigDecimal;

public record DadosListagemConta(Long id, String cpf, String agencia, String conta, BigDecimal saldo, StatusConta status) {
    public DadosListagemConta(Conta conta) {
        this(
                conta.getId(),
                conta.getCpf(),
                conta.getAgencia(),
                conta.getNumeroConta(),
                conta.getSaldo(),
                conta.getStatus()
        );
    }
}
