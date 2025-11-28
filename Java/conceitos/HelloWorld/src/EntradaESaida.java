public class EntradaESaida {
    public static void main(String[] args) {

        //Entrada de dados, solicitando nome do usuário
        String nome = System.console().readLine("Digite seu nome: ");
        //String: tipo da variavél (texto)
        //Nome: nome da variável
        //Sistem.console().readLine(): funções que permitem o usuário digitar informações no console

        System.out.println("Olá " + nome + ". Seja Bem-Vindo!");
        //Saída de dados para o usuário
    }

}
