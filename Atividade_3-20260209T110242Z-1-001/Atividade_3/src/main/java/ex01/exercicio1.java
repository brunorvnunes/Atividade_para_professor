package ex01;
import java.util.Scanner;
public class exercicio1 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        System.out.println("digite o nome do sensor");
        String sensor = input.nextLine();
        System.out.println("informe o numero do leitor ");
        double numero = Double.parseDouble(input.nextLine());

        System.out.println("nome do sensor e " + sensor + " e o numero do leitor e "+ numero + " leitor ");
    input.close();
}
}




