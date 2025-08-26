public class Idade {
    public static void main(String[] args) {
        // Criando um vetor com 10 idades
        int[] idades = {15, 22, 18, 30, 12, 25, 40, 10, 19, 17};

        System.out.println("Idades maiores que 18:");
        for (int idade : idades) {
            if (idade > 18) {
                System.out.println(idade);
            }
        }
    }
}