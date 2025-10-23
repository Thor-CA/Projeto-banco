package br.com.bancodigital.bancodigital.model;

import br.com.bancodigital.bancodigital.dto.DadosAtualizarConta;
import br.com.bancodigital.bancodigital.dto.DadosCadastroConta;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "contas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id" )
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String cpf;

    private String agencia;

    private BigDecimal saldo;

    @Column(name = "numero_conta", unique = true)
    private String numeroConta;

    @Enumerated(EnumType.STRING)
    private StatusConta status;


    public Conta(DadosCadastroConta dados) {
        this.cpf = dados.cpf();
        this.saldo = dados.saldoInicial();
        this.status = StatusConta.ATIVA;
        this.agencia = gerarAgencia();
        this.numeroConta = gerarNumeroConta();

    }

    private String gerarAgencia() {
        return String.format("%04d", (int) (Math.random() * 10000));
    }

    private String gerarNumeroConta() {
        return String.format("%08d", (int) (Math.random() * 100000000));
    }

    public void atualizarStatusConta(DadosAtualizarConta novoStatus) {
        if(novoStatus.status() != null){
        this.status = novoStatus.status();
        }
    }


}

