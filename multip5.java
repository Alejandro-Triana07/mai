import java.util.Scanner;

public class multip5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese el numero N: ");
        Integer n = scan.nextInt();
        
        System.out.println("Multiplos de 3 desde 1 hasta " + n + ":");
        for (Integer i = 3; i <= n; i += 3) {
            System.out.print(i + " ");
        }
        System.out.println();
        scan.close();
    }
}