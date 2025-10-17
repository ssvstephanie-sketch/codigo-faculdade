import java.util.Scanner;

public class DecimoQuartoPrograma {
    public static void main(String[] args) {
       Scanner teclado = new Scanner(System.in);
       int cont;
       int inicio, vfinal;

       System.out.println("Digite o valor de início:");
       inicio = teclado.nextInt();

       System.out.println("Digite o valor final:");
       vfinal = teclado.nextInt();

       cont=inicio;
       if (inicio <= vfinal) {
        cont = inicio;
        while (cont <= vfinal) {
            System.out.println(cont + "");
            cont++;
        }
       }
       else {
        cont = inicio;
        while (cont >= vfinal) {
            System.out.println(cont + "");
            cont--;
        }
       }
       teclado.close();
    }
}
