import java.util.Scanner;

public class sumadig3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        Integer numero = scan.nextInt();
        Integer suma = 0;
        Integer temp = Math.abs(numero);
        
        while (temp > 0) {
            suma += temp % 10;
            temp = temp / 10;
        }
        
        System.out.println("La suma de los digitos de " + numero + " es: " + suma);
        scan.close();
    }
}
