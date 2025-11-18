package model.entidade;

import java.time.LocalDate; // Usamos a classe de Data do Java


public abstract class Cliente {

    // Atributos comuns a todos os clientes
    private String nome;
    private Endereco endereco; //
    private final LocalDate dataNascimento; // Usamos LocalDate para a data

    // --- CONSTRUTOR ---

    public Cliente(String nome, Endereco endereco, LocalDate dataNascimento) {

        this.nome = nome;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
    }

    public void alterarNome(String novoNome) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = novoNome;
    }

    public void alterarEndereco(Endereco novoEndereco) {
        if (novoEndereco == null) {
            throw new IllegalArgumentException("Endereço não pode ser nulo.");
        }
        this.endereco = novoEndereco;
    }

    // --- O CONTRATO (Abstrato) ---

    public abstract String getIdentificador();


    // --- GETTERS ---
    public String getNome() { return this.nome; }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public Endereco getEndereco() {
        return endereco;
    }
}
