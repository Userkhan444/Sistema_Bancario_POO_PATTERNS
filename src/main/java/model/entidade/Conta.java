package model.entidade;

public abstract class Conta {

    // --- ATRIBUTOS ---

    private final Agencia agencia;
    private final NumeroConta numero;
    private final Cliente titular;
    private Senha senhaAcesso;      // A de 6 dígitos
    private Senha senhaTransacao;   // A de 8 dígitos

    private double saldo;


    // --- CONSTRUTOR ---

    public Conta(Cliente titular, String agenciaStr, String numeroStr,
                 String senhaAcessoStr, String senhaTransacaoStr) {

        this.titular = titular;

        // Valida e cria os objetos de valor
        this.agencia = new Agencia(agenciaStr);
        this.numero = new NumeroConta(numeroStr);


        this.senhaAcesso = new Senha(senhaAcessoStr, titular, 6);

        this.senhaTransacao = new Senha(senhaTransacaoStr, titular, 8);


        this.saldo = 0.0;
    }


    // --- MÉTODOS ABSTRATOS  ---

    public abstract String sacar(double valor, String senhaDigitada);


    // --- MÉTODOS CONCRETOS  ---

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor; // Acesso direto, pois estamos DENTRO da classe
        }
    }
    // Dentro da classe abstrata Conta.java

    public void alterarSenhaAcesso(String novaSenhaStr) {
        // 1. Reutiliza nosso construtor-validador 🛠️
        // Se a senha nova for inválida (sequência, CPF, etc.),
        // a linha abaixo vai lançar a Exceção e parar a execução.
        Senha novaSenhaValidada = new Senha(novaSenhaStr, this.titular, 6);

        // 2. Se a validação passou, atualiza o atributo
        this.senhaAcesso = novaSenhaValidada;
    }

    public void alterarSenhaTransacao(String novaSenhaStr) {

        Senha novaSenhaValidada = new Senha(novaSenhaStr, this.titular, 8);

        // 2. Se a validação passou, atualiza o atributo
        this.senhaTransacao = novaSenhaValidada;
    }

    public boolean verificarSenhaTransacao(String senhaDigitada) {
        // A classe Senha é que sabe como se verificar
        return this.senhaTransacao.verificar(senhaDigitada);
    }

    // --- GETTERS E SETTERS (Encapsulamento) ---

    // Getter público para o saldo
    public double getSaldo() {
        return this.saldo;
    }

    // Setter "da família" (Protected)
    // Usado pelas filhas para atualizar o saldo privado da mãe.
    protected void setSaldo(double novoSaldo) {
        this.saldo = novoSaldo;
    }

    // Getters públicos para os outros dados
    public Agencia getAgencia() { return this.agencia; }
    public NumeroConta getNumero() { return this.numero; }
    public Cliente getTitular() { return this.titular; }
}