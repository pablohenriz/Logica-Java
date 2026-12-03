import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero:");
        int num1 = sc.nextInt();

        System.out.print("Digite outro numero:");
        int num2= sc.nextInt();

        System.out.print("Digite mais um numero:");
        int num3 = sc.nextInt();

        if(num1 > num2 && num1 > num3) {
            System.out.print("O maior numero e "+ num1);
        } else if(num2 > num1 && num2 > num3) {
            System.out.print("O maior numeor e "+ num2);
        } else if(num3 > num1 && num3 > num1) {
            System.out.print("O maior numero e "+ num3);
        } else if(num1 == num2 && num1 == num3 && num2 == num3) {
            System.out.print("Todos os numeros sao iguais");
        }
    }
}
