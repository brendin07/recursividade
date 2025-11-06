public class SomaRecursiva {

    /**
     * Calcula a soma de todos os números inteiros de 1 a n de forma recursiva.
     * * @param n Um número inteiro positivo.
     * @return A soma de 1 + 2 + ... + n.
     */
    public static int somarAte(int n) {
        
        if (n <= 0) {
            return 0;
        }

      
        if (n == 1) {
            return 1;
        }

        
        else {
            return n + somarAte(n - 1);
        }
    }

    public static void main(String[] args) {
        int numero1 = 5;
        int resultado1 = somarAte(numero1);
        System.out.println("A soma recursiva de 1 a " + numero1 + " é: " + resultado1 + " (1+2+3+4+5 = 15)");

        int numero2 = 10;
        int resultado2 = somarAte(numero2);
        System.out.println("A soma recursiva de 1 a " + numero2 + " é: " + resultado2 + " (1+2+...+10 = 55)");
    }
}