package model;

public class Agencia {
    private String numeroAgencia;

    // --- CONSTRUTOR-VALIDADOR ---
    public Agencia(String agenciaStr) {
        // 1. Tenta validar (Regra de Exemplo: agência deve ter 4 dígitos)
        if (agenciaStr == null || !agenciaStr.matches("\\d{4}")) {
            // 2. Se falhar, lança a Exceção 💣
            throw new IllegalArgumentException("Formato de agência inválido! Deve ter 4 dígitos.");
        }

        // 3. Se passar, armazena
        this.numeroAgencia = agenciaStr;
    }

    // Getter (para que a Conta possa ler)
    public String getNumero() {
        return this.numeroAgencia;
    }
}