import java.util.Scanner;

public class EstruturasCondicionais {
    public static void main (String[] args) {
    //if(se), else if (senão se), else (outro).

        Scanner Scanner = new Scanner(System.in);
        System.out.println("digite sua idade: ");
        int idade = Scanner.nextInt();

        if (idade <= 10) {
            System.out.println("Você é criança!");

        } else if (idade > 10 && idade <= 12){
            System.out.println("você é um pré-adolescente!");

        } else if(idade >12 && idade <= 17) {
            System.out.println("Você é um adolescente!");

        } else {
            System.out.println("você é Adulto!");
        }
        System.out.println("Fim do código!");
    }
}
