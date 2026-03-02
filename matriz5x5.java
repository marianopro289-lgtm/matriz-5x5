import java.util.Scanner;

public class matriz5x5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[5][5];

        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {

                System.out.print("Ingrese el valor para la posición [" 
                                   + fila + "][" + columna + "]: ");

                matriz[fila][columna] = sc.nextInt();
            }
        }

        System.out.println("\n===== MATRIZ INGRESADA =====");

        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {

                System.out.print(matriz[fila][columna] + "\t");
            }
            System.out.println();
        }


        sc.close();
    }
}