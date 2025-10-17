import java.util.Scanner;

public class DecimoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int numero, resultado;
        System.out.println("Digite o número:");
        numero = teclado.nextInt();
        resultado = numero %2;

        if (resultado == 0 ) {
             System.out.println("Esse número é par");
        }
        else {
            System.out.println("Esse número é impar");
        }


        teclado.close();
    }
}
