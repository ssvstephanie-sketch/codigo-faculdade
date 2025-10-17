import java.util.Scanner;

public class DecimoOitavoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double horastrabalhadas, horasextra;

        System.out.println("\n Informe o número de horas trabalhadas:");
        horastrabalhadas = teclado.nextDouble();

        teclado.close();

        while (horastrabalhadas < 0 || horastrabalhadas > 12) {
            System.out.println("Valor inválido, deve seer entre 0 e 12!");
            System.out.println("Informe o número de horas trabalhadas:");
            horastrabalhadas = teclado.nextDouble();            
        }
        horasextra = horastrabalhadas - 8;

        if (horasextra > 0) {
            System.out.printf("Você fez %.1f hora(s) extra\n", horasextra);   
        } else {
            if (horasextra < 0) {
                System.out.println("Faltaram %.1f horas para concluir o turno");
            }
            else {
                System.out.println("Você concluiu exatamente o seu horário de trabalho!");
            }
        }
    }
}