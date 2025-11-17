package model.entidade;

import java.time.LocalDate;

// 1. Herda de Cliente
public class PessoaJuridica extends Cliente {

    // 2. Atributo extra que a Fisica não tem
    private final CNPJ cnpj;


    // --- CONSTRUTOR ---
    public PessoaJuridica(String nome, Endereco endereco, LocalDate dataNascimento,
                          String cnpjStr) { // Recebe a String do CNPJ

        super(nome, endereco, dataNascimento);

        // 4. Valida e cria seu próprio atributo
        // Se o cnpjStr for inválido, o construtor do CNPJ lança a Exceção
        this.cnpj = new CNPJ(cnpjStr);
    }


    // --- IMPLEMENTAÇÃO DO CONTRATO ---

    @Override
    public String getIdentificador() {
        // Assumindo que a classe CNPJ tem um getter
        return this.cnpj.getNumero();
    }
}
