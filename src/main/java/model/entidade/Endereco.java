package model.entidade;
import java.util.regex.Pattern; // Para validar o CEP


public class Endereco {

    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String cep; // Ex: "12345-678"

    // --- CONSTRUTOR-VALIDADOR ---
    public Endereco(String rua, String numero, String bairro, String cidade, String cep) {

        // --- VALIDAÇÃO (Exemplo com CEP) ---
        // Regra de Exemplo: CEP deve ter o formato XXXXX-XXX
        if (!Pattern.matches("\\d{5}-\\d{3}", cep)) {
            // Lança a Exceção se o formato for inválido
            throw new IllegalArgumentException("Formato de CEP inválido! Use XXXXX-XXX.");
        }

        // Validações simples (não podem ser vazios)
        if (rua == null || rua.trim().isEmpty()) {
            throw new IllegalArgumentException("Rua não pode ser vazia.");
        }

        // Se tudo passar, armazena os dados
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.cep = cep;
    }

    // Getters
    public String getRua() { return rua; }
    public String getNumero() { return numero; }
    public String getBairro() { return bairro; }
    public String getCidade() { return cidade; }
    public String getCep() { return cep; }
}
