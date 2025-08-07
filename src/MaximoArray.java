public class MaximoArray {
    public static int calcularMaximo(int[] array) {
        int max = array[0]; // 1
        for (int i = 1; i < array.length; i++) { // (n + 2)
            if (array[i] > max) { // n * n
                max = array[i];   // 1 + 1 = 2
            }
        }
        return max; // 1
    }

    public static void main(String[] args) {
        int[] miArray = {3, 5, 1, 9, 2};
        int maximo = calcularMaximo(miArray);
        System.out.println("El máximo es: " + maximo);
    }
}

/*
* 1 + n+2 +n**2 + 2 + 1
*
* n**2 + n + 5
* n**2 + n + 5 <=  2n**2
* -n**2 + n + 5<= 0 --> según formula cuadratica
* == 2.79
* f(n) = n**2 + n + 5 pertenece a O(n**2) para n0 = 2.79 y c = 2
*
* */