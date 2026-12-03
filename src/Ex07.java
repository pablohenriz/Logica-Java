import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero:");
        int num = sc.nextInt();

        if((num % 2) == 0) {
            System.out.print("O numero " + num+ " e par");
        } else {
            System.out.print("O numero " + num+ " e impar");
        }
    }
 }
