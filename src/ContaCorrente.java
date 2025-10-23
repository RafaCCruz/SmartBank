import javax.swing.*;

public class ContaCorrente extends Conta{
    private double taxaOperacao = 1.00;

    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public boolean sacar(double valor){
            if (valor > 0 && saldo >= valor) {
                saldo -= valor;
                JOptionPane.showMessageDialog(null,
                        "Saque de R$ " + String.format("%.2f", valor)
                                + " realizado com sucesso!\nSaldo atual: R$ "
                                + String.format("%.2f", saldo));
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                        "Saldo insuficiente ou valor inválido!");
                return false;
            }
    }

    @Override
    public boolean transferir(Conta destino, double valor) {
        double valorTotal = valor + taxaOperacao;
        if (valor > 0 && saldo >= valorTotal) {
            saldo -= valorTotal;
            destino.depositar(valor);
            JOptionPane.showMessageDialog(null,
                    "Transferência de R$ " + String.format("%.2f", valor) + " realizada.\n" +
                            "Taxa de operação: R$ " + String.format("%.2f", taxaOperacao) + "\n" +
                            "Saldo atual: R$ " + String.format("%.2f", saldo) + "\n" +
                            "Conta destino: " + destino.getNumero());
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Falha na transferência!");
            return false;
        }
    }

    @Override
    public String toString() {
        return "Conta Corrente\n" + super.toString();
    }
}

