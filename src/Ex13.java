import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" === SOMA DE VALORES === ");
        System.out.print("Digite o valor de N:");
        int n = sc.nextInt();
        int o = 0;

        for(int i = 1; i <= n; i++) {
            o = o + i;
            System.out.println(i);
        }

        System.out.print("A soma de todos os valores e "+ o);
    }
}
