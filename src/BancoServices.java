
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

    public class BancoServices {

        private List<Conta> contas = new ArrayList<>();

        // Criar Conta Corrente
        public void criarContaCorrente(Cliente c, double saldoInicial) {
            ContaCorrente conta = new ContaCorrente(c);
            conta.depositar(saldoInicial); // adiciona saldo inicial
            contas.add(conta);
            JOptionPane.showMessageDialog(null, "Conta Corrente criada com sucesso!\nNúmero da conta: " + conta.getNumero());
        }

        // Criar Conta Poupança
        public void criarContaPoupanca(Cliente c, double saldoInicial) {
            ContaPoupanca conta = new ContaPoupanca(c);
            conta.depositar(saldoInicial); // adiciona saldo inicial
            contas.add(conta);
            JOptionPane.showMessageDialog(null, "Conta Poupança criada com sucesso!\nNúmero da conta: " + conta.getNumero());
        }

        // Buscar conta pelo número
        public Conta buscarContaPorNumero(int numero) {
            for (Conta c : contas) {
                if (c.getNumero() == numero) {
                    return c;
                }
            }
            return null; // não encontrada
        }

        // Listar todas as contas
        public void listarContas() {
            if (contas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nenhuma conta cadastrada!");
                return;
            }

            StringBuilder sb = new StringBuilder();
            for (Conta c : contas) {
                sb.append(c.toString()).append("\n--------------------\n");
            }

            JOptionPane.showMessageDialog(null, sb.toString());
        }

        // Remover conta
        public void removerConta(int numero) {
            Conta c = buscarContaPorNumero(numero);
            if (c != null) {
                contas.remove(c);
                JOptionPane.showMessageDialog(null, "Conta removida com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            }
        }

        public List<Conta> getContas() {
            return contas;
        }
    }
