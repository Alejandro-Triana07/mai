import java.util.Scanner;

public class ejer1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("ingrese el primer numero: ");
        Integer numero1 = scan.nextInt();

        System.out.print("ingrese el segundo numero: ");
        Integer numero2 = scan.nextInt();

        Integer resultado = numero1 + numero2;

        System.out.println("el resultado de la suma es: " +resultado);

        scan.close();

    }
}