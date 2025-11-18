package view;

import controller.BancoController;
import model.dao.memoria.ClienteDAO_Memoria;
import model.dao.memoria.ContaDAO_Memoria;
import model.entidade.Conta;
import model.entidade.NumeroConta;
import model.entidade.Transacao;
import model.factory.ContaFactory;
import model.factory.GeradorDeNumero;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; // <--- IMPORTANTE PARA A DATA
import java.util.List;
import java.util.Scanner;

public class Menu {

    // VARIÁVEL DE SESSÃO
    private static Conta contaLogada = null;

    // FERRAMENTAS
    private static final Scanner scanner = new Scanner(System.in);
    private static BancoController banco;

    // Interface funcional para o método auxiliar de validação
    interface Validador {
        void validar(String input) throws Exception;
    }

    public static void main(String[] args) {
        // 1. Setup (Injeção de Dependência)
        banco = new BancoController(
                new ClienteDAO_Memoria(),
                new ContaDAO_Memoria(),
                new ContaFactory(new GeradorDeNumero())
        );

        // 2. Carrega dados de teste (para não precisar cadastrar sempre)
        simularCadastroInicial(banco);

        System.out.println("\n=== SISTEMA BANCÁRIO (CLI) INICIADO ===");

        // 3. Loop Principal
        while (true) {
            if (contaLogada == null) {
                mostrarMenuPrincipal();
            } else {
                mostrarMenuLogado();
            }
        }
    }

    // --- MENUS ---

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Abrir Conta");
        System.out.println("2. Fazer Login");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");

        String opcao = scanner.nextLine();

        switch (opcao) {
            case "1": abrirConta(); break;
            case "2": fazerLogin(); break;
            case "0":
                System.out.println("Encerrando o sistema.");
                System.exit(0);
                break;
            default: System.out.println("Opção inválida.");
        }
    }

    private static void mostrarMenuLogado() {
        System.out.println("\n--- MENU DE OPERAÇÕES ---");
        System.out.println("Conta: " + contaLogada.getNumero().getNumero() + " | Saldo: R$ " + contaLogada.getSaldo());
        System.out.println("-------------------------");
        System.out.println("3. Depositar");
        System.out.println("4. Sacar");
        System.out.println("5. Transferir");
        System.out.println("6. Ver Extrato");
        System.out.println("-------------------------");
        System.out.println("7. Alterar Senha");
        System.out.println("8. Fechar Conta");
        System.out.println("9. Fechar Cadastro do Cliente");
        System.out.println("10. Logout");
        System.out.print("Escolha uma opção: ");

        String opcao = scanner.nextLine();

        switch (opcao) {
            case "3": depositar(); break;
            case "4": sacar(); break;
            case "5": transferir(); break;
            case "6": verExtrato(); break;
            case "7": alterarSenha(); break;
            case "8": fecharConta(); break;
            case "9": fecharCadastroCliente(); break;
            case "10":
                contaLogada = null;
                System.out.println("Sessão encerrada.");
                break;
            default: System.out.println("Opção inválida.");
        }
    }

    // --- MÉTODOS DE AÇÃO (LOGIN E CADASTRO) ---

    private static void fazerLogin() {
        System.out.print("Número da Conta: ");
        String numContaStr = scanner.nextLine();
        System.out.print("Senha de Acesso: ");
        String senhaAcesso = scanner.nextLine();

        try {
            NumeroConta numConta = new NumeroConta(numContaStr);
            Conta conta = banco.login(numConta, senhaAcesso);

            if (conta != null) {
                contaLogada = conta;
                System.out.println("Login realizado com sucesso! Bem-vindo(a) " + conta.getTitular().getNome() + ".");
            } else {
                System.out.println("Falha no Login. Conta ou senha inválida.");
            }
        } catch (Exception e) {
            System.out.println("ERRO: Formato de conta inválido.");
        }
    }

    private static void abrirConta() {
        System.out.println("\n=== ABRIR NOVA CONTA ===");

        // 1. Tipo
        String tipo = lerInput("Tipo (1-Corrente, 2-Poupança): ", input -> {
            if (!input.equals("1") && !input.equals("2"))
                throw new IllegalArgumentException("Opção inválida.");
        });

        // 2. Dados Pessoais
        System.out.println("\n--- Dados Pessoais ---");
        String nome = lerInput("Nome Completo: ", input -> {
            if (input.trim().isEmpty()) throw new IllegalArgumentException("Nome não pode ser vazio.");
        });

        // Validação do CPF (com a classe model)
        String cpf = lerInput("CPF: ", input -> {
            new model.entidade.CPF(input); // Força a validação matemática aqui dentro!
        });

        // --- DATA COM FORMATO BRASILEIRO ---
        LocalDate dataNasc = null;
        DateTimeFormatter formatoBr = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Define o formato

        while (dataNasc == null) {
            try {
                System.out.print("Data de Nascimento (Dia/Mês/Ano): ");
                String dataTexto = scanner.nextLine();
                // Usa o formatador para ler "20/05/1990"
                dataNasc = LocalDate.parse(dataTexto, formatoBr);
            } catch (Exception e) {
                System.out.println("❌ Data inválida. Use o formato DD/MM/AAAA (ex: 20/05/1990).");
            }
        }

        // 3. Endereço
        System.out.println("\n--- Endereço ---");
        final String[] dadosEnd = new String[5];
        dadosEnd[0] = lerInput("Rua: ", i -> { if(i.isEmpty()) throw new Exception("Vazio"); });
        dadosEnd[1] = lerInput("Número: ", i -> { if(i.isEmpty()) throw new Exception("Vazio"); });
        dadosEnd[2] = lerInput("Bairro: ", i -> { if(i.isEmpty()) throw new Exception("Vazio"); });
        dadosEnd[3] = lerInput("Cidade: ", i -> { if(i.isEmpty()) throw new Exception("Vazio"); });

        String cepValidado = lerInput("CEP (XXXXX-XXX): ", input -> {
            new model.entidade.Endereco(dadosEnd[0], dadosEnd[1], dadosEnd[2], dadosEnd[3], input);
        });
        model.entidade.Endereco endereco = new model.entidade.Endereco(dadosEnd[0], dadosEnd[1], dadosEnd[2], dadosEnd[3], cepValidado);

        // 4. Segurança
        System.out.println("\n--- Segurança ---");
        // Cliente temporário para validação da senha
        model.entidade.PessoaFisica clienteTemp = new model.entidade.PessoaFisica(nome, endereco, dataNasc, cpf);

        String senhaAcesso = lerInput("Crie Senha de Acesso (6 números): ", input -> {
            new model.entidade.Senha(input, clienteTemp, 6);
        });

        String senhaTransacao = lerInput("Crie Senha de Transação (8 números): ", input -> {
            new model.entidade.Senha(input, clienteTemp, 8);
        });

        // 5. Finalizar
        try {
            String resultado;
            if (tipo.equals("1")) {
                String limiteStr = lerInput("Limite de Crédito Desejado: R$ ", input -> {
                    if (new BigDecimal(input).compareTo(BigDecimal.ZERO) < 0) throw new Exception("Positivo apenas");
                });
                BigDecimal limite = new BigDecimal(limiteStr);
                resultado = banco.abrirContaCorrente(nome, cpf, dataNasc, endereco, senhaAcesso, senhaTransacao, limite);
            } else {
                resultado = banco.abrirContaPoupanca(nome, cpf, dataNasc, endereco, senhaAcesso, senhaTransacao);
            }

            System.out.println("\n✅ " + resultado);
            System.out.println("⚠️ ANOTE O NÚMERO DA CONTA PARA LOGAR!");

        } catch (Exception e) {
            System.out.println("ERRO FATAL: " + e.getMessage());
        }
    }

    // --- MÉTODOS OPERACIONAIS ---

    private static void depositar() {
        String valorStr = lerInput("Valor do depósito: R$ ", input -> {
            if (new BigDecimal(input).compareTo(BigDecimal.ZERO) <= 0) throw new Exception("Valor deve ser positivo");
        });
        try {
            System.out.println(banco.realizarDeposito(contaLogada.getNumero(), new BigDecimal(valorStr)));
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void sacar() {
        String valorStr = lerInput("Valor do saque: R$ ", input -> new BigDecimal(input));
        System.out.print("Senha de Transação: ");
        String senha = scanner.nextLine();

        try {
            System.out.println(banco.realizarSaque(contaLogada.getNumero(), new BigDecimal(valorStr), senha));
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void transferir() {
        String numDestinoStr = lerInput("Número da Conta Destino: ", input -> new NumeroConta(input));
        String valorStr = lerInput("Valor da Transferência: R$ ", input -> new BigDecimal(input));
        System.out.print("Senha de Transação: ");
        String senha = scanner.nextLine();

        try {
            System.out.println(banco.realizarTransferencia(
                    contaLogada.getNumero(),
                    new NumeroConta(numDestinoStr),
                    new BigDecimal(valorStr),
                    senha
            ));
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void verExtrato() {
        System.out.print("Confirme Senha de Acesso: ");
        String senha = scanner.nextLine();
        List<Transacao> extrato = banco.verExtrato(contaLogada.getNumero(), senha);

        if (extrato != null) {
            System.out.println("\n=== EXTRATO ===");
            extrato.forEach(System.out::println);
        } else {
            System.out.println("Acesso negado.");
        }
    }

    private static void alterarSenha() {
        String tipo = lerInput("1-Acesso / 2-Transação: ", i -> {
            if(!i.equals("1") && !i.equals("2")) throw new Exception("Inválido");
        });

        // O Controller precisaria de um método "trocarSenha" que chama o DAO.
        // Aqui estamos simplificando chamando direto no objeto para teste.
        System.out.print("Nova Senha: ");
        String nova = scanner.nextLine();
        try {
            if (tipo.equals("1")) contaLogada.alterarSenhaAcesso(nova);
            else contaLogada.alterarSenhaTransacao(nova);
            System.out.println("Senha alterada na memória (Sessão atual).");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void fecharConta() {
        System.out.print("Confirme Senha de Acesso: ");
        String senha = scanner.nextLine();
        String res = banco.fecharConta(contaLogada.getNumero(), senha);
        System.out.println(res);
        if (res.contains("SUCESSO")) contaLogada = null;
    }

    private static void fecharCadastroCliente() {
        System.out.print("Confirme o CPF do Titular: ");
        String cpfConfirm = scanner.nextLine();
        String res = banco.removerCliente(cpfConfirm); // Passar CPF puro se necessário
        System.out.println(res);
        if (res.contains("SUCESSO")) contaLogada = null;
    }

    // --- UTILITÁRIOS ---

    /**
     * Garante que o usuário digite algo válido antes de prosseguir.
     */
    private static String lerInput(String mensagem, Validador regra) {
        while (true) {
            System.out.print(mensagem);
            String input = scanner.nextLine();
            try {
                regra.validar(input);
                return input;
            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage() + ". Tente novamente.");
            }
        }
    }

    private static void simularCadastroInicial(BancoController banco) {
        try {
            model.entidade.Endereco end = new model.entidade.Endereco("Rua Teste", "1", "Bairro", "Cidade", "00000-000");
            banco.abrirContaCorrente("João Silva", "11111111111", LocalDate.of(1990,1,1), end, "123123", "12345678", new BigDecimal("500"));
            // Nota: Use um CPF válido aqui se sua validação matemática estiver ativa!
        } catch (Exception e) { /* Ignora erros de duplicação */ }
    }
}