import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Conversor");
        System.out.println("Qual vai ser a medida inicial?");
        System.out.println("1 - C -> F");
        System.out.println("2 - F -> C");
        int chose = sc.nextInt();
        double resultado = 0;

        if(chose == 1) {
            System.out.print("Digite o valor(C)");
            double c = sc.nextDouble();

            resultado = (c * (9/5)) + 32;

            System.out.println("O resultado da operacao de C -> F = "+ resultado);
        } else if(chose == 2) {
            System.out.print("Digite o valor (F):");
            double f = sc.nextDouble();

            resultado = (f - 32) / 1.8;
            System.out.println("O resultado da operacao de F -> C = "+ resultado);
        }
    }
}
//07:24.77