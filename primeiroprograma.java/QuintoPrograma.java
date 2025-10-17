import java.util.Scanner;

public class QuintoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int idade;

        System.out.println("Digite a sua idade: ");
        idade = teclado.nextInt();

        if (idade < 18) {
            System.out.println("Não pode dirigir!");
            
        }
        else {System.out.println("Pode dirigir!");}
        teclado.close();
    }
}
