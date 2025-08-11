import java.util.Scanner;

public class contar2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        Integer numero = scan.nextInt();
        Integer contador = 0;
        Integer temp = Math.abs(numero);
        
        if (temp == 0) {
            contador = 1;
        } else {
            while (temp > 0) {
                temp = temp / 10;
                contador++;
            }
        }
        System.out.println("El numero " + numero + " tiene " + contador + " digitos");
        scan.close();
    }
}
