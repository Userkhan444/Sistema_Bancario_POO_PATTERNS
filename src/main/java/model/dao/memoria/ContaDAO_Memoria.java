package model.dao.memoria;


// Importa o "contrato" 📜 que estamos a implementar
import model.dao.IContaDAO;
// Importa as entidades 🏛️ que este DAO manipula
import model.entidade.Cliente;
import model.entidade.Conta;
import model.entidade.NumeroConta;

// Importa as ferramentas do Java que vamos usar
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 🗃️ Implementação "Fake" (Fase 1) do DAO de Conta.
 * * Guarda os dados num "Mapa" (HashMap) na memória RAM.
 */
public class ContaDAO_Memoria implements IContaDAO {

    // O nosso "Banco de Dados" em memória.
    // A Chave (Key) 🔑 é o número da conta (String)
    // O Valor (Value) 🏛️ é o objeto Conta completo
    private Map<String, Conta> bancoDeContas;

    /**
     * Construtor 🛠️
     * Quando este DAO é criado, inicializamos o "banco" vazio.
     */
    public ContaDAO_Memoria() {
        this.bancoDeContas = new HashMap<>();
    }


    // --- IMPLEMENTAÇÃO DOS MÉTODOS DO "CONTRATO" ---

    /**
     * Salva uma conta no nosso "banco" (o Mapa).
     */

    @Override
    public void deletar(NumeroConta numero) {
        // Remove a chave do mapa
        this.bancoDeContas.remove(numero.getNumero());
    }

    @Override
    public void salvar(Conta conta) {
        // Pega o número único da conta (o 'Value Object')
        NumeroConta numContaObj = conta.getNumero();
        // Pega a String de dentro dele (ex: "12345-6")
        String numContaStr = numContaObj.getNumero();

        // Coloca a conta no Mapa, usando a String do número como chave
        this.bancoDeContas.put(numContaStr, conta);
    }

    /**
     * ⚡ O método crítico para a Factory! ⚡
     * Verifica se a chave (o número da conta) já existe no Mapa.
     */
    @Override
    public boolean numeroJaExiste(NumeroConta numero) {
        String numContaStr = numero.getNumero();
        // O método 'containsKey' do Mapa é instantâneo.
        return this.bancoDeContas.containsKey(numContaStr);
    }

    /**
     * Busca uma conta no Mapa usando o seu número (a chave).
     */
    @Override
    public Conta buscarPorNumero(NumeroConta numero) {
        String numContaStr = numero.getNumero();
        // Pede ao Mapa o valor associado àquela chave
        return this.bancoDeContas.get(numContaStr);
    }

    /**
     * Busca TODAS as contas de um cliente específico.
     * (Este é o único método que não é instantâneo).
     */
    @Override
    public List<Conta> buscarPorCliente(Cliente cliente) {
        // Pega o identificador do cliente (CPF/CNPJ)
        String idCliente = cliente.getIdentificador();

        // Cria uma lista vazia para os resultados
        List<Conta> contasDoCliente = new ArrayList<>();

        // "Varre" TODOS os valores (todas as Contas) do nosso Mapa
        for (Conta conta : this.bancoDeContas.values()) {
            // Pega o titular da conta
            Cliente titularDaConta = conta.getTitular();

            // Compara se o ID do titular é igual ao ID que buscamos
            if (titularDaConta.getIdentificador().equals(idCliente)) {
                // Se for, adiciona à lista de resultados
                contasDoCliente.add(conta);
            }
        }

        // Retorna a lista (pode estar vazia)
        return contasDoCliente;
    }

    /**
     * Atualiza uma conta.
     */
    @Override
    public void atualizar(Conta conta) {
        // Num HashMap, "atualizar" é idêntico a "salvar".
        // O 'put' vai simplesmente sobrescrever o valor antigo
        // para aquela chave (o número da conta).
        this.salvar(conta);
    }
}
