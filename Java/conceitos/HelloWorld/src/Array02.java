public class Array02 {
    public static void main(String[] args) {
        //array bidimensional
        int [] [] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        //matriz 2x2
        for(int l = 0; 1 < matriz.length; l++ ) {

            for(int c = 0; c < matriz[l].length; c++) {
                System.out.println("Elemento da posição: lina [" + l + "], coluna[" + c + "] = " + matriz[l][c]);
            }
        }        
    }    
}
