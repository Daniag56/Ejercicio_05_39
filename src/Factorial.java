import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Introduzca un numero: ");
            int num = sc.nextInt();
            long factorial = 1;
            for (int i = 1; i <= num; i++) {
                factorial *= i;
                System.out.println(i+"!="+factorial);
            }
        }
    }
}
