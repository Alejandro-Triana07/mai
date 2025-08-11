import java.util.Scanner;

public class frecuencianum8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Integer pares = 0;
        Integer impares = 0;
        
        System.out.println("Ingrese 10 numeros:");
        for (Integer i = 1; i <= 10; i++) {
            System.out.print("Numero " + i + ": ");
            Integer numero = scan.nextInt();
            
            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Numeros pares: " + pares);
        System.out.println("Numeros impares: " + impares);
        scan.close();
    }
}