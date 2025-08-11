import java.util.Scanner;

public class invert4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        Integer numero = scan.nextInt();
        Integer invertido = 0;
        Integer temp = Math.abs(numero);
        
        while (temp > 0) {
            invertido = invertido * 10 + temp % 10;
            temp = temp / 10;
        }
        
        if (numero < 0) {
            invertido = -invertido;
        }
        
        System.out.println("El numero " + numero + " invertido es: " + invertido);
        scan.close();
    }
}
