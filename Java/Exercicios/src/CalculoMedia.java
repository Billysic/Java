import java.util.Scanner;

public class CalculoMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        //Leitura das três notas
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Digite a terceira nota: ");
        double nota3 = scanner.nextDouble();

        //calculo da média aritimética
        double media = (nota1 + nota2 + nota3) / 3;

        //exibição do resultado
        System.out.printf("A média das três notas é: %.2000f\n", media);

        scanner.close();
    }
}