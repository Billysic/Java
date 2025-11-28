import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Digite o primeiro numero: ");
        int numero1 = scanner.nextInt();

        System.out.println("Digite o segundo numero: ");
        int numero2 = scanner.nextInt();

        if (numero1 > numero2) {
            System.out.println("O numero " + numero1 + " é maior que " + numero2);           
        } else {
            System.out.println("O numero " + numero2 + " é maior que " + numero1);
        }
        
        scanner.close();
    }
}
