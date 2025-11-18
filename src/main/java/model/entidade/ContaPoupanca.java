package model.entidade;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(Cliente titular, String agenciaStr, String numeroStr,
                         String senhaAcessoStr, String senhaTransacaoStr) {
        super(titular, agenciaStr, numeroStr, senhaAcessoStr, senhaTransacaoStr);
    }

    @Override
    public String sacar(BigDecimal valor, String senhaDigitada) {

        // 1. Verifica Senha
        if (!this.verificarSenhaTransacao(senhaDigitada)) {
            return "SENHA_INVALIDA";
        }

        // 2. Valida valor positivo
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "VALOR_INVALIDO";
        }

        // 3. Verifica Saldo ( valor > saldo )
        if (valor.compareTo(this.getSaldo()) > 0) {
            return "SALDO_INSUFICIENTE";
        }

        // 4. Efetua Saque ( saldo - valor )
        BigDecimal novoSaldo = this.getSaldo().subtract(valor);
        this.setSaldo(novoSaldo);

        // 5. Registra no Extrato!
        // O negate() transforma 100 em -100 para o extrato
        this.registrarTransacao("Saque Realizado", valor.negate());

        return "SUCESSO";
    }
}