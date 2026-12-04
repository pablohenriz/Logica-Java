import java.util.Arrays;

public class Ex16 {
    public static void main(String[] args) {

        //Criando a Array
        int[] lista = {10, 20, 30, 40, 50, 60, 70, -80};

        int soma = 0;
        int posit = 0;
        int neg = 0;
        int maiorNumero = 0;

        for(int num : lista) {
            System.out.println(num);

            //Recebendo o valor de todos os numeros da lista
            soma = soma + num;

            if(num > 0) {
                posit++;
            } else if(num < 0) {
                neg++;
            }

            if(num > maiorNumero) {
                maiorNumero = num;
            }
        }

        System.out.println("A soma total:"+soma);
        System.out.println("Quantidade de positivos:"+posit);
        System.out.println("Quantidade de negativos:"+neg);
        System.out.println("Maior numero:"+maiorNumero);


    }
}
