package model.entidade;

// 1. "extends Conta"
public class ContaPoupanca extends Conta {

    // --- CONSTRUTOR ---

    public ContaPoupanca(Cliente titular, String agenciaStr, String numeroStr,
                         String senhaAcessoStr, String senhaTransacaoStr) {

        super(titular, agenciaStr, numeroStr, senhaAcessoStr, senhaTransacaoStr);
    }


    // --- IMPLEMENTAÇÃO DO CONTRATO ---

    @Override
    public String sacar(double valor, String senhaDigitada) {

        // 1. Checagem de Senha (usando o método herdado da mãe)
        if (!this.verificarSenhaTransacao(senhaDigitada)) {
            return "SENHA_INVALIDA";
        }

        // 2. Checagem de Saldo
        if (valor > this.getSaldo()) {
            return "SALDO_INSUFICIENTE";
        }

        double novoSaldo = this.getSaldo() - valor;
        this.setSaldo(novoSaldo); // Usa o "setter da família" (protected)

        return "SUCESSO";
    }

}