import java.sql.SQLOutput;
import java.util.Scanner;

public class CasoEscolha {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escola um numero de 1 a 7");
        int dia = scanner.nextInt();

        switch (dia){
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("segunda");
                break;
            case 3:
                System.out.println("Terça");
                break;
            case 4:
                System.out.println("quarta");
                break;
            case 5:
                System.out.println("quinta");
                break;
            case 6:
                System.out.println("sexta");
                break;
            case 7:
                System.out.println("sabado");
                break;
            default:
                System.out.println("Numero invalido! Escolha um neumero de 1 a 7.");
        }
       scanner.close();


    }
}
