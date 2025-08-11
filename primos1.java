import java.util.Scanner;

public class primos1 {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.print("Ingrese algun numero: ");
    Integer numero = scan.nextInt();
    Boolean primo = true;

    if (numero <= 1) {
        primo = false;
    } else {
        for (Integer i=2; i < numero; i++){
            if (numero % i==0) {
                primo = false;
                break;
            }
        }
    }

    if (primo) {
        System.out.print("el numero "+numero+" es primo");
    } else {
        System.out.print("el numero "+numero+" no es primo");
    }

    scan.close();
    }    
}
