import java.util.Scanner;

public class SextoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double pontos, chaves;



        System.out.println("Digite a quantidade total de pontos:");
        pontos = teclado.nextDouble();

        System.out.println("Digite a quantidade total de chaves:");
        chaves = teclado.nextDouble();


        if (pontos >= 1000 && chaves >=3) {
            System.out.println("Parabéns, você passou!");
            
        }
        else {
            System.out.println("Tente novamente.");
        }










        teclado.close();
    }
}
