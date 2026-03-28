import java.util.ArrayList;
import java.util.Scanner;

public class Lista {
    Scanner scan = new Scanner(System.in);

    public void criarLista(){
        ArrayList<Integer> arrayUserInput = new ArrayList<>();
        boolean dentroWhile = true;
        while (dentroWhile) {
            System.out.println("Digite um número inteiro positivo, 0 para parar: ");
            int num = scan.nextInt();
            if (num == 0) {
                break;
            }
            arrayUserInput.add(num);
        }
        System.out.println(arrayUserInput);
    }
}
