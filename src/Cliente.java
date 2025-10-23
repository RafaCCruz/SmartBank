
import javax.swing.JOptionPane;

public class Cliente {
    private String nome;
    private String cpf;
    private String email;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        setCpf(cpf); // usa o método que valida o CPF
        this.email = solicitarEmail();
    }

    // Solicita e valida o email ao criar o cliente
    private String solicitarEmail() {
        String email;
        do {
            email = JOptionPane.showInputDialog("Digite o e-mail do cliente:");
            if (!Validador.validarEmail(email)) {
                JOptionPane.showMessageDialog(null, "E-mail inválido! Tente novamente.");
            }
        } while (!Validador.validarEmail(email));
        return email;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setCpf(String cpf) {
        while (!Validador.validarCPF(cpf)) {
            cpf = JOptionPane.showInputDialog("CPF inválido! Digite novamente:");
        }
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Cliente: " + nome + "\nCPF: " + cpf + "\nE-mail: " + email;
    }
}
