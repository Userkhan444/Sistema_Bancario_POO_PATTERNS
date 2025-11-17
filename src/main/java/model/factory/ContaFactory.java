package model.factory;

import model.entidade.Cliente;
import model.entidade.ContaCorrente;
import model.entidade.ContaPoupanca;

public class ContaFactory {

    // --- DEPENDÊNCIA ---

    private GeradorDeNumero gerador;

    // Injetamos essa dependência no construtor
    public ContaFactory(GeradorDeNumero gerador) {
        this.gerador = gerador;
    }

    // --- MÉTODOS DE CRIAÇÃO ---

    public ContaCorrente criarContaCorrente(Cliente titular, String senhaAcessoStr,
                                            String senhaTransacaoStr, double limiteCredito) {

        // 1. A FÁBRICA GERA OS DADOS
        String agencia = this.gerador.getAgenciaPadrao(); // ex: "0001"
        String numero = this.gerador.getProximoNumeroConta(); // ex: "12346-7"

        // 2. A FÁBRICA CHAMA O CONSTRUTOR CORRETO
        // A validação (senha, formato) acontece dentro do construtor da ContaCorrente
        return new ContaCorrente(titular, agencia, numero,
                senhaAcessoStr, senhaTransacaoStr,
                limiteCredito);
    }

    public ContaPoupanca criarContaPoupanca(Cliente titular, String senhaAcessoStr,
                                            String senhaTransacaoStr) {

        // 1. A FÁBRICA GERA OS DADOS
        String agencia = this.gerador.getAgenciaPadrao();
        String numero = this.gerador.getProximoNumeroConta();

        // 2. A FÁBRICA CHAMA O CONSTRUTOR CORRETO
        return new ContaPoupanca(titular, agencia, numero,
                senhaAcessoStr, senhaTransacaoStr);
    }
}
