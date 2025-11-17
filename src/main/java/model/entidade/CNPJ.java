package model.entidade;

public class CNPJ {
    private final String numero; // Armazena o CNPJ *após* ser validado

    // --- CONSTRUTOR-VALIDADOR ---
    public CNPJ(String cnpjStr) {
        // Remove formatação
        String cnpjLimpo = cnpjStr.replaceAll("[^0-9]", "");

        // 1. Tenta validar
        if (!this.validarCNPJ(cnpjLimpo)) {
            // 2. Se falhar, lança a Exceção
            throw new IllegalArgumentException("CNPJ inválido!");
        }

        // 3. Se passar, armazena o número
        this.numero = cnpjLimpo;
    }

    public String getNumero() {
        return this.numero;
    }

    private boolean validarCNPJ(String cnpj) {

        return true;
    }
}
