import java.util.Scanner;

public class QuartoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double custoDeFabrica, distribuidor, impostos, valorFinal;

        System.out.println("Digite o custo de fábrica do veículo:");
        custoDeFabrica = teclado.nextDouble();

        distribuidor = custoDeFabrica + (custoDeFabrica *0.28);
        
        impostos = custoDeFabrica + (custoDeFabrica *0.45);
        System.out.println("Esse é o valor dos impostos do seu veículo:" + impostos);

        valorFinal = custoDeFabrica + distribuidor + impostos;
        System.out.println("Esse é o valor final do seu veículo:" + valorFinal);

        teclado.close();
    }
    
}
