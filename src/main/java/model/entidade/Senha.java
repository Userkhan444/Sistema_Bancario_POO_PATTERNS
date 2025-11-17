package model.entidade;

public class Senha {

    private String senha;

    // --- CONSTRUTOR-VALIDADOR (AJUSTADO) ---

    public Senha(String senhaDigitada, Cliente titular, int tamanhoExigido) {

        // --- VALIDAÇÃO DE TAMANHO (NOVA) ---
        if (senhaDigitada == null || senhaDigitada.length() != tamanhoExigido) {
            // Lança a exceção com a mensagem específica
            throw new IllegalArgumentException("A senha deve ter exatamente " + tamanhoExigido + " dígitos.");
        }

        // --- OUTRAS VALIDAÇÕES ---
        String identificador = titular.getIdentificador();
        this.validarSequencia(senhaDigitada);
        this.validarContraDocumento(senhaDigitada, identificador);

        // Se tudo passar, armazena a senha
        this.senha = senhaDigitada;
    }

    public boolean verificar(String tentativa) {
        return this.senha.equals(tentativa);
    }

    private void validarSequencia(String s) { /* ... */ }
    private void validarContraDocumento(String senha, String doc) { /* ... */ }
}
