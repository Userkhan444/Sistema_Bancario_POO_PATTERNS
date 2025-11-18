package model.entidade;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {

    // Atributo também vira BigDecimal
    private final BigDecimal limiteCredito;

    public ContaCorrente(Cliente titular, String agenciaStr, String numeroStr,
                         String senhaAcessoStr, String senhaTransacaoStr,
                         BigDecimal limiteCredito) { // Recebe BigDecimal

        super(titular, agenciaStr, numeroStr, senhaAcessoStr, senhaTransacaoStr);

        // Garante que o limite não é nulo (pode ser ZERO)
        this.limiteCredito = (limiteCredito != null) ? limiteCredito : BigDecimal.ZERO;
    }

    @Override
    public String sacar(BigDecimal valor, String senhaDigitada) {

        if (!this.verificarSenhaTransacao(senhaDigitada)) {
            return "SENHA_INVALIDA";
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "VALOR_INVALIDO";
        }

        // Lógica: Saldo Disponível = Saldo + Limite
        BigDecimal saldoDisponivel = this.getSaldo().add(this.limiteCredito);

        // Se (valor > saldoDisponivel)
        if (valor.compareTo(saldoDisponivel) > 0) {
            return "SALDO_INSUFICIENTE";
        }

        BigDecimal novoSaldo = this.getSaldo().subtract(valor);
        this.setSaldo(novoSaldo);

        this.registrarTransacao("Saque (C/ Limite)", valor.negate());

        return "SUCESSO";
    }

    public BigDecimal getLimiteCredito() {
        return limiteCredito;
    }
}