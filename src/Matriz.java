import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Digite o valor da matriz da linha "+i+" e coluna "+j);
                matriz[i][j] = scanner.nextInt();
            }
        }
        for (int[] linha:matriz){
            for (int valor : linha){
                System.out.print(valor+" ");
            }
            System.out.println();
        }
    }
}
