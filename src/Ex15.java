import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Digite quantos numeros quiser, quando o valor for 0 o sistema para");
        int num;
        int soma = 0;
        while(true) {
            System.out.print("Digite um numero:");
            num = sc.nextInt();
            if (num == 0) {
                System.out.println("STOP");
                break;
            }

            soma = soma + num;
        }

        System.out.print("A soma de todos os numeros e de "+ soma);
    }
}
