import java.util.Scanner;

public class IntervaloNumerico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();


        if (numero >= 10 && numero <= 100) {
        System.out.println("o numero está entre 10 e 100!"); 
        } else {
        System.out.println("o numero não está entre 10 e 100!"); 

        }

    }
}
