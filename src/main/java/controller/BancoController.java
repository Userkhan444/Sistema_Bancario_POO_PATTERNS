package controller;

import model.dao.IClienteDAO;
import model.dao.IContaDAO;
import model.entidade.*;
import model.factory.ContaFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class BancoController {

    // --- DEPENDÊNCIAS (Injeção) ---
    private final IClienteDAO clienteDAO;
    private final IContaDAO contaDAO;
    private final ContaFactory contaFactory;

    public BancoController(IClienteDAO clienteDAO, IContaDAO contaDAO, ContaFactory factory) {
        this.clienteDAO = clienteDAO;
        this.contaDAO = contaDAO;
        this.contaFactory = factory;
    }

    // ========================================================================
    // 1. ABERTURA DE CONTAS (CREATE)
    // ========================================================================

    public String abrirContaCorrente(String nome, String cpf, LocalDate dataNasc, Endereco endereco,
                                     String senhaAcesso, String senhaTransacao, BigDecimal limite) {
        try {
            // 1. Cria e Valida o Cliente (Model)
            PessoaFisica novoCliente = new PessoaFisica(nome, endereco, dataNasc, cpf);

            // 2. Verifica se Cliente já existe
            if (clienteDAO.buscarPorIdentificador(cpf) != null) {
                return "ERRO: Já existe um cliente com este CPF.";
            }
            this.clienteDAO.salvar(novoCliente);

            // 3. Cria a Conta usando a Factory (que gera os números)
            ContaCorrente novaConta = this.contaFactory.criarContaCorrente(
                    novoCliente, senhaAcesso, senhaTransacao, limite
            );

            // 4. Salva a Conta (DAO)
            this.contaDAO.salvar(novaConta);

            return "SUCESSO! Conta Corrente criada: " + novaConta.getNumero().getNumero();

        } catch (IllegalArgumentException e) {
            return "ERRO DE VALIDAÇÃO: " + e.getMessage();
        } catch (Exception e) {
            return "ERRO INESPERADO: " + e.getMessage();
        }
    }

    public String abrirContaPoupanca(String nome, String cpf, LocalDate dataNasc, Endereco endereco,
                                     String senhaAcesso, String senhaTransacao) {
        try {
            PessoaFisica novoCliente = new PessoaFisica(nome, endereco, dataNasc, cpf);

            if (clienteDAO.buscarPorIdentificador(cpf) != null) {
                return "ERRO: Já existe um cliente com este CPF.";
            }
            this.clienteDAO.salvar(novoCliente);

            ContaPoupanca novaConta = this.contaFactory.criarContaPoupanca(
                    novoCliente, senhaAcesso, senhaTransacao
            );

            this.contaDAO.salvar(novaConta);

            return "SUCESSO! Conta Poupança criada: " + novaConta.getNumero().getNumero();

        } catch (Exception e) {
            return "ERRO: " + e.getMessage();
        }
    }

    // ========================================================================
    // 2. OPERAÇÕES BANCÁRIAS (UPDATE / READ)
    // ========================================================================

    public String realizarTransferencia(NumeroConta numOrigem, NumeroConta numDestino,
                                        BigDecimal valor, String senhaDigitada) {
        try {
            // 1. Buscas
            Conta origem = contaDAO.buscarPorNumero(numOrigem);
            Conta destino = contaDAO.buscarPorNumero(numDestino);

            if (origem == null) return "ERRO: Conta origem inexistente.";
            if (destino == null) return "ERRO: Conta destino inexistente.";
            if (origem.equals(destino)) return "ERRO: Não pode transferir para a mesma conta.";

            // 2. Tenta Sacar (O Model valida saldo e senha)
            String resultadoSaque = origem.sacar(valor, senhaDigitada);

            if (!"SUCESSO".equals(resultadoSaque)) {
                return "FALHA NA TRANSFERÊNCIA: " + resultadoSaque;
            }

            // 3. Deposita no Destino
            destino.depositar(valor);

            // 4. Atualiza no Banco de Dados
            contaDAO.atualizar(origem);
            contaDAO.atualizar(destino);

            return "SUCESSO: Transferência de R$ " + valor + " realizada.";

        } catch (Exception e) {
            return "ERRO: " + e.getMessage();
        }
    }

    public String realizarDeposito(NumeroConta numConta, BigDecimal valor) {
        Conta conta = contaDAO.buscarPorNumero(numConta);
        if (conta == null) return "ERRO: Conta não encontrada.";

        try {
            conta.depositar(valor);
            contaDAO.atualizar(conta);
            return "SUCESSO: Depósito realizado.";
        } catch (IllegalArgumentException e) {
            return "ERRO: " + e.getMessage();
        }
    }

    public String realizarSaque(NumeroConta numConta, BigDecimal valor, String senha) {
        Conta conta = contaDAO.buscarPorNumero(numConta);
        if (conta == null) return "ERRO: Conta não encontrada.";

        String resultado = conta.sacar(valor, senha);
        if ("SUCESSO".equals(resultado)) {
            contaDAO.atualizar(conta);
        }
        return resultado;
    }

    // ========================================================================
    // 3. CONSULTAS (READ)
    // ========================================================================

    public List<Transacao> verExtrato(NumeroConta numero, String senhaAcesso) {
        Conta conta = contaDAO.buscarPorNumero(numero);

        if (conta != null && conta.verificarSenhaAcesso(senhaAcesso)) {
            return conta.getExtrato();
        }
        return null; // Ou lançar exceção: throw new IllegalArgumentException("Acesso negado");
    }

    public List<Conta> listarContasDoCliente(String cpfCnpj) {
        Cliente cliente = clienteDAO.buscarPorIdentificador(cpfCnpj);
        if (cliente == null) return null;

        return contaDAO.buscarPorCliente(cliente);
    }

    public Conta login(NumeroConta numero, String senhaAcesso) {
        Conta conta = contaDAO.buscarPorNumero(numero);
        if (conta != null && conta.verificarSenhaAcesso(senhaAcesso)) {
            return conta;
        }
        return null;
    }

    // ========================================================================
    // 4. ENCERRAMENTO (DELETE)
    // ========================================================================

    public String fecharConta(NumeroConta numero, String senhaAcesso) {
        Conta conta = contaDAO.buscarPorNumero(numero);
        if (conta == null) return "ERRO: Conta não encontrada.";

        // Verifica Senha de Acesso (6 dígitos)
        if (!conta.verificarSenhaAcesso(senhaAcesso)) {
            return "ERRO: Senha de acesso incorreta.";
        }

        // Verifica Saldo ZERO com BigDecimal (0.00 == 0)
        if (conta.getSaldo().compareTo(BigDecimal.ZERO) != 0) {
            return "ERRO: Conta possui saldo (R$ " + conta.getSaldo() + "). Zere a conta antes de fechar.";
        }

        // Manda o DAO apagar
        contaDAO.deletar(numero);
        return "SUCESSO: Conta encerrada.";
    }

    public String removerCliente(String cpfCnpj) {
        Cliente cliente = clienteDAO.buscarPorIdentificador(cpfCnpj);
        if (cliente == null) return "ERRO: Cliente não encontrado.";

        // Verifica se tem contas ativas
        List<Conta> contas = contaDAO.buscarPorCliente(cliente);
        if (!contas.isEmpty()) {
            return "ERRO: O cliente possui " + contas.size() + " contas ativas. Feche-as primeiro.";
        }

        // Manda o DAO apagar
        clienteDAO.deletar(cpfCnpj);
        return "SUCESSO: Cadastro do cliente removido.";
    }
}