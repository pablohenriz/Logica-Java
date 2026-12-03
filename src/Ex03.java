import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Calculadora");
        System.out.print("Digite um numero:");
        int num1 = sc.nextInt();

        System.out.print("Digite outro numero:");
        int num2 = sc.nextInt();

        System.out.println("Escolha 1 - (+), 2 - (-), 3 - (/), 4 - (*), 5 - (%)");
        int chose = sc.nextInt();

        int resultado = 0;

        if(chose == 1) {
            resultado = num1 + num2;
            System.out.println("A soma de "+ num1 +" + "+num2+" = "+resultado);
        }
        else if(chose == 2) {
            resultado = num1 - num2;
            System.out.println("A subtracao de "+ num1 +" - "+num2+" = "+resultado);
        }
        else if(chose == 3) {
            resultado = num1 / num2;
            System.out.println("A Divisao de "+ num1 +" / "+num2+" = "+resultado);
        }
        else if(chose == 4) {
            resultado = num1 * num2;
            System.out.println("A Multiplicacao de "+ num1 +" + "+num2+" = "+resultado);
        }
        else if(chose == 5) {
            resultado = num1 % num2;
            System.out.println("O resto da divisao de "+ num1 +" + "+num2+" = "+resultado);
        }
        else {
            System.out.println("Nao foi possivel calcular");
        }
    }
}

//07:17.05
