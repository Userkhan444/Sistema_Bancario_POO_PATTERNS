package model;

import java.time.LocalDate;

// 1. Herda de Cliente
public class PessoaJuridica extends Cliente {

    // 2. Atributo extra que a Fisica não tem
    private CNPJ cnpj; // Nosso objeto de validação 🛡️


    // --- CONSTRUTOR ---
    public PessoaJuridica(String nome, Endereco endereco, LocalDate dataNascimento,
                          String cnpjStr) { // Recebe a String do CNPJ

        // 3. Chama o construtor da mãe PRIMEIRO
        super(nome, endereco, dataNascimento);

        // 4. Valida e cria seu próprio atributo
        // Se o cnpjStr for inválido, o construtor do CNPJ lança a Exceção 💣
        this.cnpj = new CNPJ(cnpjStr);
    }


    // --- IMPLEMENTAÇÃO DO CONTRATO ---

    /**
     * 5. "@Override" do contrato da mãe (Cliente)
     * Retorna a String do CNPJ que está dentro do objeto CNPJ.
     */
    @Override
    public String getIdentificador() {
        // Assumindo que a classe CNPJ tem um getter
        return this.cnpj.getNumero();
    }
}
