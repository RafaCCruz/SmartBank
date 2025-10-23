import javax.swing.*;

public class ContaPoupanca extends Conta{
        public ContaPoupanca(Cliente cliente) {
            super(cliente);
        }

        // Aplica rendimento mensal de 0,5%
        public void rendimentoMensal() {
            double rendimento = saldo * 0.005;
            saldo += rendimento;
            JOptionPane.showMessageDialog(null,
                    "Rendimento aplicado: R$ " + String.format("%.2f", rendimento) +
                            "\nSaldo atual: R$ " + String.format("%.2f", saldo));
        }

        @Override
        public String toString() {
            return "Conta Poupança\n" + super.toString();
        }
    }

