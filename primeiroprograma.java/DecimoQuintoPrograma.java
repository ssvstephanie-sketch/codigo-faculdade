import java.util.Scanner;

public class DecimoQuintoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int cont, base;
        String simbolo = "*";

        System.out.println("Informe o tamanho da base:");
        base = teclado.nextInt();
        if (base > 21) {
            base = 20;
        }
        cont = 1;
        while (cont <= base) {
            System.out.println(simbolo);
            simbolo = simbolo + "*";
            cont ++;
        }
        teclado.close();
    }
}
