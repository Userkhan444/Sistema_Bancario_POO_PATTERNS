package model.entidade;

public class NumeroConta {
    private final String numeroDaConta;

    // --- CONSTRUTOR-VALIDADOR ---
    public NumeroConta(String numeroStr) {
        // 1. Tenta validar (Regra de Exemplo: "12345-6")
        if (numeroStr == null || !numeroStr.matches("\\d{5}-\\d{1}")) {
            // 2. Se falhar, lança a Exceção
            throw new IllegalArgumentException("Formato de conta inválido! Use XXXXX-X.");
        }

        // 3. Se passar, armazena
        this.numeroDaConta = numeroStr;
    }

    // Getter
    public String getNumero() {
        return this.numeroDaConta;
    }
}