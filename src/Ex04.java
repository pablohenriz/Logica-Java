import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Notas escolares");
        System.out.print("Digite a nota da primeira prova:");
        double nota1 = sc.nextDouble();

        System.out.print("Digite a nota da segunda prova:");
        double nota2 = sc.nextDouble();

        System.out.print("Digite a nota da terceira prova:");
        double nota3 = sc.nextDouble();

        double resultado = (nota1 + nota2 + nota3) / 3;

        System.out.println("A media das notas e de "+resultado);
    }
}

//03:16.49
