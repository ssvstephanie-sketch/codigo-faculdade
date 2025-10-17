import java.util.Scanner;

public class TerceiroPrograma {

    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double salário, novoSalário;

        //entrada
        System.out.println("Digite o salário atual");
        salário = teclado.nextDouble();

        novoSalário = salário + ( salário *0.25);


        System.out.println("Esse é o valor do seu novo salário: " + novoSalário);
       


        
        //saida
        teclado.close();
    }
}