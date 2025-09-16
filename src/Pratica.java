import java.util.Scanner;

public class Pratica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("escolha o primeiro numero: ");
        int N1 = scanner.nextInt();

        System.out.println("Escolha o segundo numero: ");
        int N2 = scanner.nextInt();

        if (N1 > N2){
            System.out.println(N1);
        }
        else if (N1 < N2){
            System.out.println(N2);
        }
        else {
            System.out.println("Os numeros são iguais!");
        }
    }
}
