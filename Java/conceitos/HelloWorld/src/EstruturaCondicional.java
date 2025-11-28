public class EstruturaCondicional {
    public static void main(String[] args) {
        int numero = 15;

        //estrutura simples
        if (numero > 0) {
            System.out.println("o numero é positivo: ");
        }

        //estrutura composta
        if (numero > 0 ) {
            System.out.println("o numero é positivo!");
        } else {
            System.out.println("o numero é negativo!");
        }
        

        //estrutura encadeada
        if (numero > 0) {
            System.out.println("o numero é positivo!");
        } else if (numero < 0){
            System.out.println("o numero é negativo!");
        } else {
            System.out.println("o numero é nulo!");
        }
    }
}