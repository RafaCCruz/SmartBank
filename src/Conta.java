import javax.swing.*;

public abstract class Conta {
    protected int numero;
    protected String agencia;
    protected double saldo;
    protected Cliente cliente;
    private static int contador = 1;

    public Conta(Cliente cliente) {
        this.numero = contador++;
        this.agencia = "0001";
        this.cliente = cliente;
        this.saldo = 0.0;
    }

    public boolean depositar(double valor) {
        if(valor > 0) {
            saldo += valor;
            JOptionPane.showMessageDialog(null,
                    "Depósito de R$ " + String.format("%.2f", valor)
                            + " realizado com sucesso!\nSaldo atual: R$ "
                            + String.format("%.2f", saldo));
            return true;
        }else{
            JOptionPane.showMessageDialog(null,
                    "Valor inválido para depósito!");
            return false;
        }
    }

    public boolean sacar(double valor) {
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

    public boolean transferir(Conta destino, double valor) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            JOptionPane.showMessageDialog(null,
                    "Transferência de R$ " + String.format("%.2f", valor) + " realizada com sucesso!\nConta destino: " + destino.getNumero());
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Falha na transferência!");
            return false;
        }
    }


    public double getSaldo() { return saldo; }
    public int getNumero() { return numero; }
    public Cliente getCliente() { return cliente; }

    @Override
    public String toString() {
        return "Conta " + numero + " - Agência " + agencia + "\n" +
                cliente.toString() + "\nSaldo: R$ " + String.format("%.2f", saldo);
    }
}
