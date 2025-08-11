import java.util.Scanner;

public class serie7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese cuantos terminos de Fibonacci mostrar: ");
        Integer n = scan.nextInt();
        
        Integer a = 0, b = 1;
        System.out.println("Los primeros " + n + " terminos de Fibonacci:");
        
        for (Integer i = 1; i <= n; i++) {
            System.out.print(a + " ");
            Integer temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
        scan.close();
    }
}