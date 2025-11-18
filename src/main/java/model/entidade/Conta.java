package model.entidade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Conta {

    // --- ATRIBUTOS ---
    private final Agencia agencia;
    private final NumeroConta numero;
    private final Cliente titular;

    private Senha senhaAcesso;
    private Senha senhaTransacao;

    // Dinheiro e Histórico
    private BigDecimal saldo = BigDecimal.ZERO; // Inicializa com ZERO
    private List<Transacao> extrato;

    // --- CONSTRUTOR ---
    public Conta(Cliente titular, String agenciaStr, String numeroStr,
                 String senhaAcessoStr, String senhaTransacaoStr) {

        this.titular = titular;
        this.agencia = new Agencia(agenciaStr);
        this.numero = new NumeroConta(numeroStr);
        this.senhaAcesso = new Senha(senhaAcessoStr, titular, 6);
        this.senhaTransacao = new Senha(senhaTransacaoStr, titular, 8);

        // Inicializa a lista do extrato
        this.extrato = new ArrayList<>();
        registrarTransacao("Abertura de Conta", BigDecimal.ZERO);
    }

    // --- MÉTODOS AUXILIARES (Protected) ---

    protected void registrarTransacao(String descricao, BigDecimal valorMovimentado) {
        Transacao t = new Transacao(descricao, valorMovimentado, this.saldo);
        this.extrato.add(t);
    }

    // --- MÉTODOS ABSTRATOS ---
    public abstract String sacar(BigDecimal valor, String senhaDigitada);

    // --- MÉTODOS CONCRETOS ---

    public void depositar(BigDecimal valor) {
        // Validação: valor > 0
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo e não nulo");
        }

        // Soma: this.saldo + valor
        this.saldo = this.saldo.add(valor);

        // Registra no histórico
        registrarTransacao("Depósito Recebido", valor);
    }

    // --- MÉTODOS DE SENHA  ---
    public void alterarSenhaAcesso(String novaSenhaStr) {
        this.senhaAcesso = new Senha(novaSenhaStr, this.titular, 6);
    }

    public void alterarSenhaTransacao(String novaSenhaStr) {
        this.senhaTransacao = new Senha(novaSenhaStr, this.titular, 8);
    }

    public boolean verificarSenhaAcesso(String senhaDigitada) {
        return this.senhaAcesso.verificar(senhaDigitada);
    }

    public boolean verificarSenhaTransacao(String senhaDigitada) {
        return this.senhaTransacao.verificar(senhaDigitada);
    }

    // --- GETTERS E SETTERS ---

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    // Retorna extrato somente leitura
    public List<Transacao> getExtrato() {
        return Collections.unmodifiableList(this.extrato);
    }

    protected void setSaldo(BigDecimal novoSaldo) {
        this.saldo = novoSaldo;
    }

    public Agencia getAgencia() { return this.agencia; }
    public NumeroConta getNumero() { return this.numero; }
    public Cliente getTitular() { return this.titular; }
}