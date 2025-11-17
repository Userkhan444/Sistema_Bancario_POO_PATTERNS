package model;

// 1. Herda de Conta
public class ContaCorrente extends Conta {

    // 1a. Atributo extra que a Poupanca não tem
    private double limiteCredito;


    // --- CONSTRUTOR ---
    public ContaCorrente(Cliente titular, String agenciaStr, String numeroStr,
                         String senhaAcessoStr, String senhaTransacaoStr,
                         double limiteCredito) { // 1b. Recebe o limite

        // Chama o construtor da mãe PRIMEIRO
        super(titular, agenciaStr, numeroStr, senhaAcessoStr, senhaTransacaoStr);

        // Depois, define seu próprio atributo
        this.limiteCredito = limiteCredito;
    }


    // --- IMPLEMENTAÇÃO DO CONTRATO ---

    /**
     * 2. Implementação obrigatória do método abstrato da mãe.
     * Esta é a lógica de negócio específica da Conta Corrente.
     */
    @Override
    public String sacar(double valor, String senhaDigitada) {

        // 1. Checagem de Senha (herdada)
        if (!this.verificarSenhaTransacao(senhaDigitada)) {
            return "SENHA_INVALIDA";
        }

        // 2. Checagem de Saldo (A REGRA DA CONTA CORRENTE)
        double saldoDisponivel = this.getSaldo() + this.limiteCredito;
        if (valor > saldoDisponivel) {
            return "SALDO_INSUFICIENTE";
        }

        // 3. Sucesso! (herdada)
        double novoSaldo = this.getSaldo() - valor;
        this.setSaldo(novoSaldo); // Usa o "setter da família" (protected)

        return "SUCESSO";
    }
}