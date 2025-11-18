package model.dao;

// Precisamos importar as classes do pacote 'entidade'
import model.entidade.Cliente;
import java.util.List;


public interface IClienteDAO {

    void salvar(Cliente cliente);

    Cliente buscarPorIdentificador(String identificador);

    List<Cliente> buscarTodos();

    void atualizar(Cliente cliente);

    void deletar(String identificador);

   // void deletar(Cliente cliente);
}
