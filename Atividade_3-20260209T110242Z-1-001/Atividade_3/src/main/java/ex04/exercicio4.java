package ex04;

public class exercicio4 {
    public static void main(String[] args) {
        int[] historico = {1, 0, 1, 1}; // Exemplo de dados
// Escreve o código para contar quantos estados '1' existem no array
        int alvo = 1;
        int vezes_apareceu = 0;
        for (int ler:historico){
            if (ler == alvo){
                vezes_apareceu++;
            }
        }
        System.out.println("ele apareceu " + vezes_apareceu);
    }
}