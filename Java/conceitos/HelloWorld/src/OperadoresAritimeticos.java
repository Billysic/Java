public class OperadoresAritimeticos {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        //soma
        int soma = a + b;
        System.out.println("A soma é de: " + a + " + " + b + " é " + soma);
        System.out.println("A soma é de: " + (a + b));

        //subtração
        int subtracao = a - b;
        System.out.println("A subtração é de: " + a + " - " + b + " é " + subtracao);

        //multiplicação
        int mult = a * b;
        System.out.println("A multiplicação é de: " + a + " * " + b + " é " + mult);

        //divisão
        int div = a / b;
        System.out.println("A divisão é de: " + a + " / " + b + " é " + div);

        //módulo
        int resto = a % b;
        System.out.println("O resto da divisão de: " + a + " % " + b + " é " + resto);
    }
}
