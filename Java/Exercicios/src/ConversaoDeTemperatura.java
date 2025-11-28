import java.util.Scanner;

public class ConversaoDeTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("Digite um número para converter em celsius para Fahrenheit: ");
        double celsius = scanner.nextDouble();
        double fahre = celsius * 9 / 5 + 32;
        System.out.print("Resulado em celsius para Fahrenheit é: " + fahre);
        
        scanner.close();
    }
}
