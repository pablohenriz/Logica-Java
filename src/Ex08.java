import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" === TIPO NUMERO === ");
        System.out.print("Digite um numero:");
        int num = sc.nextInt();

        if(num > 0) {
            System.out.print("O numero "+ num +" e positivo");
        } else if (num < 0) {
            System.out.print("O numero "+ num +" e negativo");
        } else {
            System.out.print("O numero "+ num +" e zero");
        }
    }
}
