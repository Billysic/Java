import java.util.Scanner;

public class DivisaoComResto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.print("Digite um número para ser dividido: ");
        int numero1 = scanner.nextInt();

        System.out.print("Digite um número para dividir: ");
        int numero2 = scanner.nextInt();

        int resulado = (numero1/numero2);
        System.out.println("O quociente é: " + resulado );

        int resto = numero1 % numero2;
        System.out.println("O resto é: " + resto);

        scanner.close();
    }
}
