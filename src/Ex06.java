import java.util.Scanner;

public class Ex06
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Calculo de triangulo");
        System.out.print("Digite a base:");
        int base = sc.nextInt();

        System.out.print("Digite a altura:");
        int altura = sc.nextInt();

        double perimetro = (base + altura) * 2;
        double area = base * altura;

        System.out.print("A area do triangulo e de " + area+ ", e o perimetro e de " + perimetro);
    }
}

//04:20.75
