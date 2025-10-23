
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class BancoServices {
    private List<Conta> contas = new ArrayList<>();

    // 🔹 Criar conta
    public void criarConta() {
        String nome = JOptionPane.showInputDialog("Nome do cliente:");
        String cpf;

        // 🔸 Loop para garantir CPF válido e único
        do {
            cpf = JOptionPane.showInputDialog("CPF do cliente:");
            if (!Validador.validarCPF(cpf)) {
                JOptionPane.showMessageDialog(null, "CPF inválido! Digite novamente.");
                continue;
            }
            if (cpfJaCadastrado(cpf)) {
                JOptionPane.showMessageDialog(null, "Esse CPF já está cadastrado!");
                cpf = null; // força repetir o loop
            }
        } while (cpf == null);

        Cliente cliente = new Cliente(nome, cpf);

        String[] opcoes = {"Conta Corrente", "Conta Poupança"};
        int tipo = JOptionPane.showOptionDialog(null,
                "Escolha o tipo de conta:",
                "Tipo de Conta",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, opcoes, opcoes[0]);

        Conta conta;
        if (tipo == 0) {
            conta = new ContaCorrente(cliente);
        } else {
            conta = new ContaPoupanca(cliente);
        }

        contas.add(conta);
        JOptionPane.showMessageDialog(null,
                "✅ Conta criada com sucesso!\nNúmero: " + conta.getNumero() +
                        "\nCliente: " + cliente.getNome());
    }

    // 🔹 Verifica se CPF já existe
    private boolean cpfJaCadastrado(String cpf) {
        for (Conta conta : contas) {
            if (conta.getCliente().getCpf().equals(cpf)) {
                return true;
            }
        }
        return false;
    }

    // 🔹 Buscar conta pelo número
    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    // 🔹 Depositar
    public void depositar() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da conta:"));
        Conta conta = buscarConta(numero);
        if (conta != null) {
            double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor do depósito:"));
            conta.depositar(valor);
        } else {
            JOptionPane.showMessageDialog(null, "Conta não encontrada!");
        }
    }

    // 🔹 Sacar
    public void sacar() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da conta:"));
        Conta conta = buscarConta(numero);
        if (conta != null) {
            double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor do saque:"));
            conta.sacar(valor);
        } else {
            JOptionPane.showMessageDialog(null, "Conta não encontrada!");
        }
    }

    // 🔹 Transferir
    public void transferir() {
        int origemNum = Integer.parseInt(JOptionPane.showInputDialog("Número da conta de origem:"));
        Conta origem = buscarConta(origemNum);

        int destinoNum = Integer.parseInt(JOptionPane.showInputDialog("Número da conta de destino:"));
        Conta destino = buscarConta(destinoNum);

        if (origem != null && destino != null) {
            double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor da transferência:"));
            origem.transferir(destino, valor);
        } else {
            JOptionPane.showMessageDialog(null, "Conta(s) não encontrada(s)!");
        }
    }

    // 🔹 Consultar saldo
    public void consultarSaldo() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da conta:"));
        Conta conta = buscarConta(numero);
        if (conta != null) {
            JOptionPane.showMessageDialog(null,
                    "Saldo: R$ " + String.format("%.2f", conta.getSaldo()));
        } else {
            JOptionPane.showMessageDialog(null, "Conta não encontrada!");
        }
    }

    // 🔹 Aplicar rendimento (apenas para poupança)
    public void aplicarRendimento() {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da conta poupança:"));
        Conta conta = buscarConta(numero);
        if (conta instanceof ContaPoupanca) {
            ((ContaPoupanca) conta).rendimentoMensal();
        } else {
            JOptionPane.showMessageDialog(null, "Esta conta não é poupança!");
        }
    }

    // 🔹 Listar todas as contas
    public void listarContas() {
        if (contas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma conta cadastrada!");
            return;
        }

        StringBuilder sb = new StringBuilder("=== Contas cadastradas ===\n");
        for (Conta c : contas) {
            sb.append(c.toString()).append("\n-------------------\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
