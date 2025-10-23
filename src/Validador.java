

public class Validador {

    // Valida CPF (formato e cálculo)
    public static boolean validarCPF(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", ""); // remove pontos e traços

        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false; // invalida cpfs com todos dígitos iguais
        }

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++)
                soma += (cpf.charAt(i) - 48) * (10 - i);

            int digito1 = 11 - (soma % 11);
            if (digito1 > 9) digito1 = 0;

            soma = 0;
            for (int i = 0; i < 10; i++)
                soma += (cpf.charAt(i) - 48) * (11 - i);

            int digito2 = 11 - (soma % 11);
            if (digito2 > 9) digito2 = 0;

            return (cpf.charAt(9) - 48 == digito1) && (cpf.charAt(10) - 48 == digito2);
        } catch (Exception e) {
            return false;
        }
    }

    // Valida e-mail usando expressão regular
    public static boolean validarEmail(String email) {
        String regex = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(regex);
    }
}
