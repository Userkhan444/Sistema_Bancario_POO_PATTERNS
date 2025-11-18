package model.entidade;

public class Senha {

    // Adicionado 'final' para imutabilidade
    private String senha;

    // --- CONSTRUTOR-VALIDADOR ---
    public Senha(String senhaDigitada, Cliente titular, int tamanhoExigido) {

        // 1. VALIDAÇÃO DE TAMANHO E NULIDADE
        if (senhaDigitada == null || senhaDigitada.length() != tamanhoExigido) {
            throw new IllegalArgumentException("A senha deve ter exatamente " + tamanhoExigido + " dígitos.");
        }

        // 2. VALIDAÇÃO SE É NUMÉRICA
        if (!senhaDigitada.matches("\\d+")) {
            throw new IllegalArgumentException("A senha deve conter apenas números.");
        }

        // 3. OUTRAS VALIDAÇÕES DE SEGURANÇA

        String identificador = titular.getIdentificador();

        this.validarSequencia(senhaDigitada);
        this.validarContraDocumento(senhaDigitada, identificador);

        // Se tudo passar, armazena a senha
        this.senha = senhaDigitada;
    }

    // --- MÉTODO PÚBLICO ---
    public boolean verificar(String tentativa) {
        return this.senha.equals(tentativa);
    }

    // --- VALIDAÇÕES PRIVADAS (A Lógica Real) ---


    // Verifica se há sequências numéricas simples (ex: "123", "789").

    private void validarSequencia(String s) {
        // Percorre a senha até o antepenúltimo dígito
        for (int i = 0; i < s.length() - 2; i++) {
            // Converte os caracteres em números inteiros
            int n1 = Character.getNumericValue(s.charAt(i));
            int n2 = Character.getNumericValue(s.charAt(i + 1));
            int n3 = Character.getNumericValue(s.charAt(i + 2));

            // Verifica se é sequencial (n2 é n1+1 E n3 é n2+1)
            if (n2 == n1 + 1 && n3 == n2 + 1) {
                throw new IllegalArgumentException("Senha insegura: Não pode conter sequências numéricas (ex: '123').");
            }

            // (Opcional) Poderíamos validar sequência decrescente também (321)
            if (n2 == n1 - 1 && n3 == n2 - 1) {
                throw new IllegalArgumentException("Senha insegura: Não pode conter sequências decrescentes (ex: '321').");
            }
        }
    }


    //Verifica se a senha contém partes do documento (CPF/CNPJ) do titular.

    private void validarContraDocumento(String senha, String doc) {
        // 1. Limpa o documento (remove pontos e traços) para garantir que temos só números
        String docLimpo = doc.replaceAll("[^0-9]", "");

        // 2. Percorre o documento pegando janelas de 3 dígitos

        for (int i = 0; i < docLimpo.length() - 2; i++) {

            // Pega um trecho de 3 dígitos do documento
            String trecho = docLimpo.substring(i, i + 3);

            // Verifica se a senha CONTÉM esse trecho
            if (senha.contains(trecho)) {
                throw new IllegalArgumentException("Senha insegura: Não pode conter partes do seu CPF/CNPJ (" + trecho + ").");
            }
        }
    }
}