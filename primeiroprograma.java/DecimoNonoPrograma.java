import java.util.Scanner;

public class DecimoNonoPrograma {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        final int TAMANHO = 5;
        double notas[] = new double[TAMANHO];
        String nomes [] = new String[TAMANHO];
        double soma, media;


        for (int i = 0; i < notas.length; i ++){
            System.out.println("Digite o nome do aluno:");
            nomes [i] = entrada.nextLine();
            System.out.println("Digite a nota do aluno:");
            notas [i] = Double.parseDouble(entrada.nextLine());
        }    

        //percorre o vetor ao contrário (fim para o começo)
        //for (int = notas.length) {
        //      System.OutPrintln(notas[i]);
        //}

        soma = 0;
        for (int i = 0; i < notas.length; i ++) {
            soma = soma + notas[i];
        }

        media = soma / notas.length;

        System.out.println("Media =" + media);

        //Dada a media das notas, liste todas as notas
        //que estão acima da media

        System.out.println("Notas acima da média:");
        for (int i = 0; i < notas.length; i++){
            if (notas[i] > media) {
                //System.Out.printf("nota %d°= %.2f\", (i+1), notas[i]);
                System.out.printf("nota %.2f do aluno(a) %s\n",notas[i], nomes[i]);
                
            }
        }
        entrada.close();
        }
}
