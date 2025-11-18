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
        // Verifica se é nulo ou vazio
        if (cpf == null || cpf.isEmpty()) {
            return false;
        }

        // Remove possíveis caracteres não numéricos
        cpf = cpf.replaceAll("[^0-9]", "");

        // Verifica se tem 11 dígitos
        if (cpf.length() != 11) {
            return false;
        }

        // Verifica se todos os dígitos são iguais (CPF inválido)
        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        // Calcula primeiro dígito verificador
        int soma = 0;
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cpf.charAt(i));
            soma += digito * (10 - i);
        }

        int resto = soma % 11;
        int digito1 = (resto < 2) ? 0 : (11 - resto);

        // Verifica primeiro dígito
        if (digito1 != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        // Calcula segundo dígito verificador
        soma = 0;
        for (int i = 0; i < 10; i++) {
            int digito = Character.getNumericValue(cpf.charAt(i));
            soma += digito * (11 - i);
        }

        resto = soma % 11;
        int digito2 = (resto < 2) ? 0 : (11 - resto);

        // Verifica segundo dígito
        return digito2 == Character.getNumericValue(cpf.charAt(10));
    }

    }

