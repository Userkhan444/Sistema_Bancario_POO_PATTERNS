package model;

/**
 * A classe abstrata model.Conta, que serve como "contrato" 📜
 * para todas as outras contas do banco.
 */
public abstract class Conta {

    // --- ATRIBUTOS ---
    // Note que usamos nossas classes de validação 🛡️
    private Agencia agencia;
    private NumeroConta numero;
    private Cliente titular;
    private Senha senhaAcesso;      // A de 6 dígitos
    private Senha senhaTransacao;   // A de 8 dígitos

    // Este é o dado "real" que protegemos
    private double saldo;


    // --- CONSTRUTOR ---
    /**
     * O Construtor é onde a mágica da validação acontece.
     * Se qualquer dado for inválido, uma Exception 💣 será lançada
     * e a model.Conta NÃO será criada.
     */
    public Conta(Cliente titular, String agenciaStr, String numeroStr,
                 String senhaAcessoStr, String senhaTransacaoStr) {

        // 1. Valida e atribui o titular primeiro
        this.titular = titular; // Já vem validado (PessoaFisica ou Juridica)

        // 2. Tenta criar os objetos de valor.
        // Se falhar, o construtor da classe (ex: Senha) lança a exceção.
        this.agencia = new Agencia(agenciaStr);
        this.numero = new NumeroConta(numeroStr);

        // A classe Senha usa o titular para a regra do "não repetir CPF"
        this.senhaAcesso = new Senha(senhaAcessoStr, titular);
        this.senhaTransacao = new Senha(senhaTransacaoStr, titular);

        // 3. Define o saldo inicial
        this.saldo = 0.0;
    }


    // --- MÉTODOS ABSTRATOS (O "Contrato") ---

    /**
     * O contrato que OBRIGA as classes filhas (Poupanca, Corrente)
     * a implementar sua própria lógica de saque.
     */
    public abstract String sacar(double valor, String senhaDigitada);


    // --- MÉTODOS CONCRETOS (Lógica Comum) ---

    /**
     * A lógica de depósito é igual para todas as contas.
     */
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor; // Acesso direto, pois estamos DENTRO da classe
        }
    }

    /**
     * Método "Checker" 🕵️.
     * Nós NUNCA retornamos a senha. Nós pedimos para a classe
     * Senha verificar para nós. (Encapsulamento perfeito!)
     */
    public boolean verificarSenhaTransacao(String senhaDigitada) {
        // A classe Senha é que sabe como se verificar
        return this.senhaTransacao.verificar(senhaDigitada);
    }


    // --- GETTERS E SETTERS (Encapsulamento) ---

    // Getter público para o saldo (Leitura permitida)
    public double getSaldo() {
        return this.saldo;
    }

    // Setter "da família" 👨‍👩‍👧‍👦 (Protected)
    // Usado pelas filhas para atualizar o saldo privado da mãe.
    protected void setSaldo(double novoSaldo) {
        this.saldo = novoSaldo;
    }

    // Getters públicos para os outros dados
    public Agencia getAgencia() { return this.agencia; }
    public NumeroConta getNumero() { return this.numero; }
    public Cliente getTitular() { return this.titular; }

    // NUNCA criar getters para as Senhas!
}