package model;

public class CNPJ {
    private String numero; // Armazena o CNPJ *após* ser validado

    // --- CONSTRUTOR-VALIDADOR ---
    public CNPJ(String cnpjStr) {
        // Remove formatação
        String cnpjLimpo = cnpjStr.replaceAll("[^0-9]", "");

        // 1. Tenta validar
        if (!this.validarCNPJ(cnpjLimpo)) {
            // 2. Se falhar, lança a Exceção 💣
            throw new IllegalArgumentException("CNPJ inválido!");
        }

        // 3. Se passar, armazena o número
        this.numero = cnpjLimpo;
    }

    // Método Getter
    public String getNumero() {
        return this.numero;
    }

    // A lógica de negócio "secreta"
    private boolean validarCNPJ(String cnpj) {
        // ... aqui entraria toda a lógica de 14 dígitos,
        // cálculo dos dígitos verificadores, etc. ...
        // (Isso é o que você vai pesquisar e implementar)
        return true; // Apenas para compilar
    }
}
