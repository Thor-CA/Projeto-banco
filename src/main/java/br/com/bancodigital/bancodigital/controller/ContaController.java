package br.com.bancodigital.bancodigital.controller;

import br.com.bancodigital.bancodigital.dto.DadosAtualizarConta;
import br.com.bancodigital.bancodigital.dto.DadosCadastroConta;
import br.com.bancodigital.bancodigital.dto.DadosListagemConta;
import br.com.bancodigital.bancodigital.model.StatusConta;
import br.com.bancodigital.bancodigital.service.ContaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class ContaController {

    @Autowired
    private ContaService service;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody @Valid DadosCadastroConta dados) {
        service.cadastrarConta(dados);
        return ResponseEntity.ok().build();

    }
    @GetMapping("/{cpf}")
    public ResponseEntity<DadosListagemConta> buscarPorCpf(@PathVariable String cpf) {
        var conta = service.buscarPorCpf(cpf);
        return ResponseEntity.ok(conta);
    }
    @PutMapping("/{cpf}")
    public ResponseEntity<Void> alterarStatus(@RequestParam DadosAtualizarConta novoStatus) {
        service.atulizar(novoStatus);
        return ResponseEntity.ok().build();
    }
}
