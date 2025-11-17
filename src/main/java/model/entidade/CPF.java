package model;

public class CPF {
    private String numero; // Armazena o CPF *após* ser validado

    // --- CONSTRUTOR-VALİDADOR ---
    public CPF(String cpfStr) {
        // Remove formatação (pontos, traço)
        String cpfLimpo = cpfStr.replaceAll("[^0-9]", "");

        // 1. Tenta validar
        if (!this.validarCPF(cpfLimpo)) {
            // 2. Se falhar, lança a Exceção 💣
            throw new IllegalArgumentException("CPF inválido!");
        }

        // 3. Se passar, armazena o número
        this.numero = cpfLimpo;
    }

    // Método Getter
    public String getNumero() {
        return this.numero;
    }

    // A lógica de negócio "secreta"
    private boolean validarCPF(String cpf) {
        // ... aqui entraria toda a lógica de 11 dígitos,
        // cálculo dos dígitos verificadores, etc. ...
        // (Isso é o que você vai pesquisar e implementar)
        return true; // Apenas para compilar
    }
}
