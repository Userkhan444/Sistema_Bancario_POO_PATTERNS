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

    // --- MÉTODO DE FORMATAÇÃO ---
    public String getFormatado() {
        if (this.numero.length() != 14) {
            return this.numero;
        }
        return String.format("%s.%s.%s/%s-%s",
                this.numero.substring(0, 2),
                this.numero.substring(2, 5),
                this.numero.substring(5, 8),
                this.numero.substring(8, 12),
                this.numero.substring(12));
    }

    private boolean validarCNPJ(String cnpj) {
        // Verifica se é nulo ou vazio
        if (cnpj == null || cnpj.isEmpty()) {
            return false;
        }

        // Remove possíveis caracteres não numéricos
        cnpj = cnpj.replaceAll("[^0-9]", "");

        // Verifica se tem 14 dígitos
        if (cnpj.length() != 14) {
            return false;
        }

        // Verifica se todos os dígitos são iguais (CNPJ inválido)
        if (cnpj.matches("(\\d)\\1{13}")) {
            return false;
        }

        // Pesos para o primeiro dígito verificador
        int[] pesos1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        // Calcula primeiro dígito verificador
        int soma = 0;
        for (int i = 0; i < 12; i++) {
            int digito = Character.getNumericValue(cnpj.charAt(i));
            soma += digito * pesos1[i];
        }

        int resto = soma % 11;
        int digito1 = (resto < 2) ? 0 : (11 - resto);

        // Verifica primeiro dígito
        if (digito1 != Character.getNumericValue(cnpj.charAt(12))) {
            return false;
        }

        // Pesos para o segundo dígito verificador
        int[] pesos2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        // Calcula segundo dígito verificador
        soma = 0;
        for (int i = 0; i < 13; i++) {
            int digito = Character.getNumericValue(cnpj.charAt(i));
            soma += digito * pesos2[i];
        }

        resto = soma % 11;
        int digito2 = (resto < 2) ? 0 : (11 - resto);

        // Verifica segundo dígito
        return digito2 == Character.getNumericValue(cnpj.charAt(13));
    }
}
