import java.util.Scanner;

public class DecimoSextoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int cont, numero;

        System.out.println("Informe o número da tabuada:");
        numero = teclado.nextInt();

        teclado.close();

        cont = 0;
        while (cont < 11) {
            System.out.println(numero + "x" + cont + "=" + (numero *cont));
            cont ++;
        }
    }
}
