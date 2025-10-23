package br.com.bancodigital.bancodigital.service;

import br.com.bancodigital.bancodigital.dto.DadosAtualizarConta;
import br.com.bancodigital.bancodigital.dto.DadosCadastroConta;
import br.com.bancodigital.bancodigital.dto.DadosListagemConta;
import br.com.bancodigital.bancodigital.model.Conta;
import br.com.bancodigital.bancodigital.repository.ContaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ContaService {
    @Autowired
    private ContaRepository repository;

    public void cadastrarConta(DadosCadastroConta dados){
        repository.save(new Conta(dados));
    }

    public DadosListagemConta buscarPorCpf(String cpf) {
        Conta conta = repository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada para o CPF: " + cpf));
        return new DadosListagemConta(conta);
    }

    public void atulizar(@RequestBody @Valid DadosAtualizarConta dados){
            Conta conta = repository.findByCpf(dados.cpf())
                    .orElseThrow(() -> new RuntimeException("Conta não encontrada para CPF: " + dados.cpf()));
            conta.atualizarStatusConta(dados);
    }
}
