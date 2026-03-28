import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int[] myArray_1 = {40, 70, 30, 46, 76, 43, 99, 13};

        String[] myArray_2 = {"Java", "Python", "C++", "C*", "PHP"};

        //Primerio organiza os INT em crescente
        Arrays.sort(myArray_1);
        //Depois printa o array formatado de INT para String
        System.out.println("Int ordenados: " + Arrays.toString(myArray_1));

        //Primerio organiza o Array em ordem alfabetica
        Arrays.sort(myArray_2);
        //Depois printa o array organizado
        System.out.println("String em ordem alfabetica: " + Arrays.toString(myArray_2));

        int soma = 0;
        int count = 0;

        for (int i = 0; i < myArray_1.length; i++) {
            soma += myArray_1[i];
            count++;
        }

        double div = (double) soma / count;

        System.out.println(soma);
        System.out.println(div);

        String[][] tracos = new String[10][10];

        for (int i = 0; i < tracos.length; i++) {
            System.out.println();
            for (int j = 0; j < tracos[i].length; j++) {
                tracos[i][j] = " - ";
                System.out.print(tracos[i][j]);
            }
        }
        System.out.println();

        int buscado = 76;

        for (int i = 0; 0 < myArray_1.length; i++) {
            if (buscado == myArray_1[i]) {
                System.out.println("Valor buscado " + buscado + ", encontrado na possição: " + (i + 1));
                break;
            }
        }

        Lista lista = new Lista();

        lista.criarLista();
    }

}