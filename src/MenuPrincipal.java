
import javax.swing.JOptionPane;

public class MenuPrincipal {
    public static void main(String[] args) {
        BancoServices banco = new BancoServices();

        String menu = """
                1 - Criar conta
                2 - Depositar
                3 - Sacar
                4 - Transferir
                5 - Consultar saldo
                6 - Aplicar rendimento (poupança)
                7 - Listar contas
                0 - Sair
                """;

        int opcao;
        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcao) {
                case 1 -> banco.criarConta();
                case 2 -> banco.depositar();
                case 3 -> banco.sacar();
                case 4 -> banco.transferir();
                case 5 -> banco.consultarSaldo();
                case 6 -> banco.aplicarRendimento();
                case 7 -> banco.listarContas();
                case 0 -> JOptionPane.showMessageDialog(null, "Saindo...");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        } while (opcao != 0);
    }
}
