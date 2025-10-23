import javax.swing.*;

import javax.swing.JOptionPane;

    public class MenuPrincipal {

        private static BancoServices banco = new BancoServices();

        public static void main(String[] args) {
            int opcao = -1;

            while (opcao != 0) {
                String menu = """
                    --- SMARTBANK ---
                    1 - Criar Conta Corrente
                    2 - Criar Conta Poupança
                    3 - Depositar
                    4 - Sacar
                    5 - Transferir
                    6 - Rendimento Poupança
                    7 - Listar Contas
                    0 - Sair
                    """;

                try {
                    opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

                    switch (opcao) {
                        case 1 -> criarContaCorrente();
                        case 2 -> criarContaPoupanca();
                        case 3 -> depositar();
                        case 4 -> sacar();
                        case 5 -> transferir();
                        case 6 -> rendimentoPoupanca();
                        case 7 -> banco.listarContas();
                        case 0 -> JOptionPane.showMessageDialog(null, "Saindo do sistema...");
                        default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Digite um número válido!");
                }
            }
        }

        // Métodos do menu
        private static void criarContaCorrente() {
            String nome = JOptionPane.showInputDialog("Digite o nome do cliente:");
            String cpf = JOptionPane.showInputDialog("Digite o CPF:");
            String email = JOptionPane.showInputDialog("Digite o email:");
            double saldo = Double.parseDouble(JOptionPane.showInputDialog("Digite o saldo inicial:"));

            Cliente c = new Cliente(nome, cpf, email);
            banco.criarContaCorrente(c, saldo);
        }

        private static void criarContaPoupanca() {
            String nome = JOptionPane.showInputDialog("Digite o nome do cliente:");
            String cpf = JOptionPane.showInputDialog("Digite o CPF:");
            String email = JOptionPane.showInputDialog("Digite o email:");
            double saldo = Double.parseDouble(JOptionPane.showInputDialog("Digite o saldo inicial:"));

            Cliente c = new Cliente(nome, cpf, email);
            banco.criarContaPoupanca(c, saldo);
        }

        private static void depositar() {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da conta:"));
            Conta c = banco.buscarContaPorNumero(numero);
            if (c != null) {
                double valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do depósito:"));
                c.depositar(valor);
            } else {
                JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            }
        }

        private static void sacar() {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da conta:"));
            Conta c = banco.buscarContaPorNumero(numero);
            if (c != null) {
                double valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do saque:"));
                c.sacar(valor);
            } else {
                JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            }
        }

        private static void transferir() {
            int numeroOrigem = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da conta de origem:"));
            Conta origem = banco.buscarContaPorNumero(numeroOrigem);
            if (origem != null) {
                int numeroDestino = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da conta destino:"));
                Conta destino = banco.buscarContaPorNumero(numeroDestino);
                if (destino != null) {
                    double valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da transferência:"));
                    origem.transferir(destino, valor);
                } else {
                    JOptionPane.showMessageDialog(null, "Conta destino não encontrada!");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Conta de origem não encontrada!");
            }
        }

        private static void rendimentoPoupanca() {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da conta poupança:"));
            Conta c = banco.buscarContaPorNumero(numero);
            if (c != null) {
                if (c instanceof ContaPoupanca cp) {
                    cp.rendimentoMensal();
                } else {
                    JOptionPane.showMessageDialog(null, "A conta informada não é uma poupança!");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            }
        }
    }
