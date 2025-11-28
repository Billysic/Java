public class OperadoresRelacionais {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;


        //igualdade
        boolean igual = (a == b);
        System.out.println("igualdade: " + igual);

        //diferença
        boolean diferenca = (a != b);
        System.out.println("Diferença: " + diferenca);

        //maior que
        boolean maior = (a > b);
        System.out.println(a + " maior que " + b + ": " + maior);

        //menor que
        boolean menor = (a < b);
        System.out.println(a + " menor que " + b + ": " + menor);
        
        //maior ou igual
        boolean MaiorOuIgual = (a >= b);
        System.out.println(a + " maior ou igual " + b + ": " + MaiorOuIgual);

        //menor ou igual
        boolean MenorOuIgual = (a <= b);
        System.out.println(a + " menor ou igual " + b + ": " + MenorOuIgual);
    }
}
