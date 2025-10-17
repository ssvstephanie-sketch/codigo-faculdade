import java.util.Scanner;

public class DecimoTerceiroPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int cont = 10;
        teclado.close();

        while (cont > 0) {
            System.out.println(cont);
            //cont = cont + 2;
            cont --;            
        }
    }
}
