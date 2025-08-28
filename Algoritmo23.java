import java.util.Scanner;

public class Algoritmo23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, d;
        System.out.print("Digite numero de tres casas: ");
        a = sc.nextInt();
        d = (a % 100) / 10;
        System.out.println("Algorismo da casa das dezenas: " + d);
        sc.close();
    }
}
