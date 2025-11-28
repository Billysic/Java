//importar da biblioteca JDK 
import java.util.Scanner;

public class SomaDeDoisNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        //solicita o primeiro numero
        System.out.print("Digite um número: ");
        int numero1 = scanner.nextInt();
        
        //solicita o segundo numero
        System.out.print("Digite um segundo número: ");
        int numero2 = scanner.nextInt();

        //calcula o resultado
        int resultado = numero1 + numero2;


        //exibir o resultado
        System.out.println("A soma dos dois números é: " + resultado);

        scanner.close();
    }
}
