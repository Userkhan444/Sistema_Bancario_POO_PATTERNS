package model.dao;

// Importa todas as classes que o contrato precisa "conhecer"
import model.entidade.Cliente;
import model.entidade.Conta;
import model.entidade.NumeroConta;
import java.util.List;

public interface IContaDAO {

    void salvar(Conta conta);

    boolean numeroJaExiste(NumeroConta numero);

    Conta buscarPorNumero(NumeroConta numero);

    List<Conta> buscarPorCliente(Cliente cliente);

    void deletar(NumeroConta numero);

    void atualizar(Conta conta);
}
