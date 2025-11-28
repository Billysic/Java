public class Login {
    public static void main(String[] args) {
        String nome = "José";
        String senha = "banana";

        String nome2 = System.console().readLine("Digite seu nome de usúario: ");
        String senha2 = System.console().readLine("Digite sua senha: ");

        if (nome == nome2) {
            System.out.println("Seu nome está incorreto!");
        } else {
            System.out.println("Seu nome está correto!");
        }

        if(senha == senha2) {
            System.out.println("Sua senha está incorreta!");
        } else {
        System.out.println("Sua senha está correta!");
        }
    }

}
