import java.util.Scanner;

public class OitavoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota1, nota2, faltas, media, notaDoExame, mediaDoAluno;

        System.out.println("Digite o valor da nota 1:");
        nota1 = teclado.nextDouble();

        System.out.println("Digite o valor da nota 2:");
        nota2 = teclado.nextDouble();

        media = (nota1 + nota2) /2;

       
        System.out.println("Digite a nota do exame: ");
        notaDoExame = teclado.nextDouble();

        mediaDoAluno = (media + notaDoExame) /2; 

        System.out.println("Digite a quantidade de faltas:");
        faltas = teclado.nextDouble();

        if (faltas > 16) {
            System.out.println("Você está reprovado por faltas.");   
        }

        else
        if (faltas <= 16 && media >= 6) {
            System.out.println("Você está aprovado!");
        }

        else
        if (faltas <= 16 && mediaDoAluno >= 5) {
            System.out.println("Aprovado!");
        }

        else 
        if (faltas <= 16 && mediaDoAluno < 5) {
            System.out.println("Você está reprovado por notas.");
        }
        
        teclado.close();
    }
}
