import java.util.Scanner;

public class CondiçãoTernária {
    public static void main(String[] args) {
    String palavra = "Sucesso";
        Scanner scanner = new Scanner(System.in);

        System.out.print("escreva uma palavra: ");
        String palavra2 = scanner.nextLine();

        String X = palavra.equals(palavra2)?"Parabens, você conseguiu!": "Infelizmente não foi dessa vez. tente novamente";
        System.out.println(X);
    }
}
