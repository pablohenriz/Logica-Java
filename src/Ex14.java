import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Digite um numero:");
        int num = sc.nextInt();
        int numF = 1;

        for(int i = 1; i <= num; i++) {
            numF = numF * i;
            System.out.println(i);
        }

        System.out.print("O valor da fatorial de "+ num+" e "+ numF);
    }
}
