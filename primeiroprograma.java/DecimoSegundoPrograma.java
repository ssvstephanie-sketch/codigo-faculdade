import java.util.Scanner;

public class DecimoSegundoPrograma {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double numero1, numero2;
        String operacao;

        System.out.println("Digite o primeiro número:");
        numero1 = teclado.nextDouble();
        
        System.out.println("Digite o segundo número:");
        numero2 = teclado.nextDouble();
        
        System.out.println("-");
        System.out.println("+");
        System.out.println("*");
        System.out.println("/");
        System.out.println("Digite a operação: ");
        operacao = teclado.next();

        switch (operacao) {
            case "-": System.out.println("Você escolheu subtrair");
                System.out.println(numero1 - numero2);
                break;
        
            case "+": System.out.println("Você escolheu somar");
                System.out.println(numero1 + numero2);
                break;
        
            case "*": System.out.println("Você escolheu multiplicar");
                System.out.println(numero1 * numero2);
                break;
        
            case "/": System.out.println("Você escolheu dividir");
                System.out.println(numero1 / numero2);
                break;
        
            default: System.out.println("Inválido");
                break;
        }
       
        teclado.close();
    }
}
