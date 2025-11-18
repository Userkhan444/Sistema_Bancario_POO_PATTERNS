package model.dao.memoria;

// Importa o "contrato" que estamos a implementar
import model.dao.IClienteDAO;
// Importa as entidades que este DAO manipula
import model.entidade.Cliente;

// Importa as ferramentas do Java que vamos usar
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 🗃️ Implementação "Fake" (Fase 1) do DAO de Cliente.
 * * Guarda os dados num "Mapa" (HashMap) na memória RAM
 * para simular um banco de dados de forma rápida.
 */
public class ClienteDAO_Memoria implements IClienteDAO {

    // O nosso "Banco de Dados" em memória.
    // A Chave (Key) 🔑 é o CPF/CNPJ (String)
    // O Valor (Value) 🧑‍💼 é o objeto Cliente completo
    private Map<String, Cliente> bancoDeClientes;

    public ClienteDAO_Memoria() {
        this.bancoDeClientes = new HashMap<>();
    }


    // --- IMPLEMENTAÇÃO DOS MÉTODOS DO "CONTRATO" ---

    @Override
    public void deletar(String identificador) {
        this.bancoDeClientes.remove(identificador);
    }

    @Override
    public void salvar(Cliente cliente) {
        // Pega o identificador (CPF/CNPJ) do cliente
        String id = cliente.getIdentificador();

        // Coloca o cliente no Mapa, usando o 'id' como chave
        this.bancoDeClientes.put(id, cliente);
    }

    /**
     * Busca um cliente no Mapa usando o seu identificador (a chave).
     * Esta operação é instantânea graças ao HashMap!
     */
    @Override
    public Cliente buscarPorIdentificador(String identificador) {
        // Pede ao Mapa o valor associado àquela chave
        return this.bancoDeClientes.get(identificador);
    }

    /**
     * Retorna todos os clientes cadastrados.
     */
    @Override
    public List<Cliente> buscarTodos() {
        // O Mapa guarda os valores (os Clientes)
        // Nós apenas os retornamos como uma nova Lista.
        return new ArrayList<>(this.bancoDeClientes.values());
    }

    /**
     * Atualiza um cliente.
     */
    @Override
    public void atualizar(Cliente cliente) {
        // Num HashMap, "atualizar" é idêntico a "salvar".
        // O 'put' vai simplesmente sobrescrever o valor antigo
        // para aquela chave (CPF/CNPJ).
        this.salvar(cliente);
    }
}