import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==== CALCULADORA ====");
        System.out.print("Digite um numero: ");
        int num1 = sc.nextInt();

        System.out.print("Digite outro numero: ");
        int num2 = sc.nextInt();

        System.out.println("Escolha abaixo:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();
        int resultado = 0;

        switch (opcao) {
            case 1:
                resultado = num1 + num2;
                System.out.print("O resultado e "+ resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.print("O resultado e "+ resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.print("O resultado e "+ resultado);
                break;
            case 4:
                if(num1 == 0 || num2 == 0) {
                    System.out.print("Nao se pode dividir com 0");
                } else {
                    resultado = num1 / num2;
                    System.out.print("O resultado e "+ resultado);
                }
                break;
            default:
                System.out.print("Os valores sao invalidos");
        }

        sc.close();
    }
}