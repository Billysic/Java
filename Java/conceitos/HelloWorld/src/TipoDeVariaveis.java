public class TipoDeVariaveis {
    public static void main(String[] args) {
        
        //tipos de dados primitivos
        byte numero = 8; //pequenos numeros inteiros: -128 até 127
        int idade = 25; //numeros inteiros comuns: ate 32 bits
        double altura = 1.67; //numeros decimais com alta precisão: até 64 bits
        float peso = 75.0f; //numeros decimais com precisão simples: até 32 bits
        boolean vivo = true; // tipo booleano, retorna True ou False: armazena 1 bit
        char simbolo = '@'; //tipo caractere, armazana apenas um caractere: armazena 16 bits (um único caractere unicode)
        long distaciaEntreEstrelas = 9460730472580800L; //em metros (1 ano-luz); Armazena numeros maiores que um int, até 64 bits
        short anoCurto = 2025; //armazena numeros menores que int, até 16 bits

        //tipo não primitivo: 
        String nome = "Deyson"; //armazena textos; é uma array (cadeia de char)

    }
}
