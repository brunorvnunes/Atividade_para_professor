package ex05;

public class exercicio5 {
    public static void main(String[] args) {
        double valorBruto = 256;
        double resultado = converterEscala(valorBruto);
        System.out.println("O valor na escala de 0-100% é: " + resultado);
    }

    // Cria aqui o teu método estático converterEscala
    public static double converterEscala(double valorBruto) {
        return (valorBruto / 1023) * 100;
    }
}