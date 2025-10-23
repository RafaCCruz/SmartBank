
public class Validador {

    // ✅ Valida nome (sem números, símbolos e com pelo menos 2 palavras)
    public static boolean validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        // Nome deve ter apenas letras e espaços
        String regex = "^[A-Za-zÀ-ÖØ-öø-ÿ\\s]+$";
        boolean formatoValido = nome.matches(regex);

        // Deve ter pelo menos um espaço (nome e sobrenome)
        boolean temSobrenome = nome.trim().contains(" ");

        return formatoValido && temSobrenome;
    }

    // ✅ Valida CPF (com cálculo dos dígitos verificadores)
    public static boolean validarCPF(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", "");

        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false;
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

    // ✅ Valida e-mail com regex
    public static boolean validarEmail(String email) {
        String regex = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(regex);
    }
}
