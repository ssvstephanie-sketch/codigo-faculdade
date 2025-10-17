import java.util.Scanner;

public class LicaoDeCasa {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int hora1, hora2, total, cont;

        System.out.println("Digite o horário  que entrou:");
        hora1 = teclado.nextInt();
        System.out.println("Digite o horário que saiu:");
        hora2 = teclado.nextInt();

        total = hora2 - hora1;

        cont = total;

        if (cont > 12) {
            while (cont > 12) {
            System.out.println("Valor incorreto!");
            continue;
            }
        }

        else 
        if (cont > total)  {
            cont = total;
            while (cont > 8) {
            System.out.println("Você fez" + cont + "horas extra.");
            }
        }

        else {
            cont = total;
            while (cont < 8) {
            System.out.println("Você está devendo" + cont + "horas");
            }
        }

        if (cont == 8) {
            cont = total;
            while (cont == 8)
            System.out.println("Você completou as horas de trabalho!");
        }

    teclado.close();
    }
}
