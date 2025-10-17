import java.util.Scanner;

public class DecimoPrimeiroPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double numero1, numero2;
       

        System.out.println("Digite o primeiro número:");
        numero1 = teclado.nextDouble();
        System.out.println("Digite o segundo número:");
        numero2 = teclado.nextDouble();

        if (numero1 > numero2) {
            System.out.println("O primeiro número é maior que o segundo número!");
             }
             else {
                if (numero1 < numero2) {
                    System.out.println("O primeiro número é menor que o segundo número!");
                }
            } 
            if (numero1==numero2) {
                System.out.println("O primeiro e o seugundo número são iguais!");
            }
             
       teclado.close();         
    }
}
