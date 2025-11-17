package model;

// 1. "extends Conta"
public class ContaPoupanca extends Conta {

    // --- CONSTRUTOR ---
    /**
     * O construtor da filha. Note que ele NÃO tem lógica de validação.
     * Ele só "coleta" os dados e os repassa para o construtor da mãe.
     */
    public ContaPoupanca(Cliente titular, String agenciaStr, String numeroStr,
                         String senhaAcessoStr, String senhaTransacaoStr) {

        // 2. "super(...)"
        // Chama o construtor da classe 'Conta' (mãe).
        // É a mãe que vai fazer todo o trabalho de validação e lançar
        // as exceções 💣 se algo estiver errado.
        super(titular, agenciaStr, numeroStr, senhaAcessoStr, senhaTransacaoStr);

        // O construtor da filha (Poupanca) não precisa fazer mais nada.
    }


    // --- IMPLEMENTAÇÃO DO CONTRATO ---

    /**
     * 3. "@Override sacar"
     * Implementação obrigatória do método abstrato da mãe.
     * Esta é a lógica de negócio específica da Conta Poupança.
     */
    @Override
    public String sacar(double valor, String senhaDigitada) {

        // 1. Checagem de Senha (usando o método herdado da mãe)
        if (!this.verificarSenhaTransacao(senhaDigitada)) {
            return "SENHA_INVALIDA";
        }

        // 2. Checagem de Saldo (A REGRA DA POUPANÇA)
        if (valor > this.getSaldo()) {
            return "SALDO_INSUFICIENTE";
        }

        // 3. Sucesso! (Usando os métodos 'get' e 'set' herdados)
        double novoSaldo = this.getSaldo() - valor;
        this.setSaldo(novoSaldo); // Usa o "setter da família" (protected)

        return "SUCESSO";
    }

    // E... só! A classe está pronta.
    // Ela não precisa de 'depositar' ou 'getSaldo', pois já herdou isso.
}