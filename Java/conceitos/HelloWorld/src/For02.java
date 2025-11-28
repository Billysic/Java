public class For02 {
    public static void main(String[] args) {
        //For com arrays - For each
        String[] garagem = {"Ford-Fusion", "BMW-320i", "Ford Mustang", "Mazda - RX8", "Chevrolet-Chevette"};
        
        //Lendo um array com for each
        for(String carro : garagem ) {
            System.out.println("Carro: " + carro);
        }
    }
}
