package model.entidade;

public class CPF {
    private final String numero; // Armazena o CPF *após* ser validado

    // --- CONSTRUTOR-VALİDADOR ---
    public CPF(String cpfStr) {
        // Remove formatação (pontos, traço)
        String cpfLimpo = cpfStr.replaceAll("[^0-9]", "");

        // 1. Tenta validar
        if (!this.validarCPF(cpfLimpo)) {
            // 2. Se falhar, lança a Exceção
            throw new IllegalArgumentException("CPF inválido!");
        }

        // 3. Se passar, armazena o número
        this.numero = cpfLimpo;
    }


    public String getNumero() {
        return this.numero;
    }

    private boolean validarCPF(String cpf) {

        return true;
    }
}
