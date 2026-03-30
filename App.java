import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
    
        Scanner scanner = new Scanner(System.in);

    System.out.println("Digite o número ");
    int numero = scanner.nextInt();

      if (numero % 2 == 0) {
        System.out.println("Número par");
        } else {
            System.out.println("Número ímpar");
        }
        scanner.close();

    }
}
