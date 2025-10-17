import java.util.Scanner;

public class SetimoProgama {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double salário;


    
        System.out.println("Digite o valor do seu salário:");
        salário = teclado.nextDouble();

       
        if (salário < 600) {
            System.out.println("Você está isento! ");            
        }
        else 
            if (salário < 600) {
        System.out.println("Sua taxa de imposto é de 15%");}
        
        else 
        if (salário < 1200 ) {
            System.out.println("Seu imposto é de 15%");
            
        }

        else
        if (salário < 2000) {
            System.out.println("Seu imposto é de 20 %");
            
        }

        else
        if (salário < 2500) {
            System.out.println("Seu imposto é de 25%");    
        }

        else
        if (salário < 3000) {
            System.out.println("Seu imposto é de 30%");
            
        };





        teclado.close();
    }
}
