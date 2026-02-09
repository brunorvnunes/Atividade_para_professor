package ex3;
import java.util.Scanner;
public class exercicio3 {
    public static void main(String[] args) {
// Implementa um ciclo para ler 5 valores e calcular a média
    int input = 0;
    // delcaração variavel
        int peca1 = 0;
        int peca2 = 0;
        int peca3 = 0;
        int peca4 = 0;
        int peca5 = 0;
        // criar while
        while (input != 6) {
          Scanner media = new Scanner(System.in);
            System.out.println("quanto o numero de peças");
            peca1 = media.nextInt();
            System.out.println("quanto o numero de peças");
            peca2 = media.nextInt();
            System.out.println("quanto o numero de peças");
            peca3 = media.nextInt();
            System.out.println("quanto o numero de peças");
            peca4 = media.nextInt();
            System.out.println("quanto o numero de peças");
            peca5 = media.nextInt();

            input++;
            break;
        }
        int numero_total = peca1+peca2+peca3+peca4+peca5;
        System.out.println("valor total"+ numero_total);
        float divisao = numero_total/5;
        System.out.println("mostra media"+ divisao);
    }
}