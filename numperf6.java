import java.util.Scanner;

public class numperf6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        Integer numero = scan.nextInt();
        Integer suma = 0;
        
        for (Integer i = 1; i < numero; i++) {
            if (numero % i == 0) {
                suma += i;
            }
        }
        
        if (suma == numero && numero > 0) {
            System.out.println("El numero " + numero + " es perfecto");
        } else {
            System.out.println("El numero " + numero + " no es perfecto");
        }
        scan.close();
    }
}
