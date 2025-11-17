package model.entidade;

import java.time.LocalDate;

// 1. Herda de Cliente
public class PessoaFisica extends Cliente {

    // 2. Atributo extra que a Juridica não tem
    private final CPF cpf;


    // --- CONSTRUTOR ---
    public PessoaFisica(String nome, Endereco endereco, LocalDate dataNascimento,
                        String cpfStr) { // Recebe a String do CPF

        super(nome, endereco, dataNascimento);

        // 4. Valida e cria seu próprio atributo
        // Se o cpfStr for inválido, o construtor do CPF lança a Exceção
        this.cpf = new CPF(cpfStr);
    }


    // --- IMPLEMENTAÇÃO DO CONTRATO ---

    @Override
    public String getIdentificador() {
        // Assumindo que a classe CPF tem um getter
        return this.cpf.getNumero();
    }
}
