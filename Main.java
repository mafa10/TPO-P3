package TPO;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese tamaño del tablero (n): ");
        int n = sc.nextInt();
        
        //Coordenas de Inicio (Posición inicial del caballo)
        int x = 0, y = 0;
        
        //(0,1) o (3,2) tiene 0 soluciones

        Backtracking back = new Backtracking(n);
/*
        // Backtrack para 1 solución
        long inicioBT = System.currentTimeMillis(); // para mostrar el tiempo de ejecución
        back.resolver(x, y);
        long finBT = System.currentTimeMillis();

        System.out.println("Tiempo Backtracking = " + (finBT - inicioBT) + " ms");
*/
/*
        // Todas las soluciones (Backtracking - TODAS)

        long inicioTodos = System.currentTimeMillis();
        back.resolverTodos(x, y);  // NO HACER CON N > 6
        long finTodos = System.currentTimeMillis();

        System.out.println("\nTiempo Backtracking (todas las soluciones): " + (finTodos - inicioTodos) + " ms");
*/
/*
        // Uso de Técnica de Warnsdorff para cualq n
        Warnsdorff w = new Warnsdorff(n);
        
        long inicioW = System.currentTimeMillis();
        boolean ok = w.resolver(x, y);
        long finW = System.currentTimeMillis();

        if (ok) {
            System.out.println();
            System.out.println("Heurística de Warnsdorff");
            w.imprimirTablero();
        } else {
            System.out.println("El algoritmo heurístico no encontró una solución.");
        }

        System.out.println("Tiempo Warnsdorff = " + (finW - inicioW) + " ms");
*/
        // Programación Dinámica

        //Matrices para testear
/*
        int[][] matPuntos = {
            {1, 4, 4, 4, 3, 7, 3, 5},
            {4, 4, 5, 5, 4, 4, 6, 3},
            {3, 2, 5, 3, 3, 8, 4, 7},
            {5, 3, 4, 3, 6, 2, 7, 6},
            {5, 4, 4, 4, 4, 6, 9, 4},
            {8, 6, 4, 7, 3, 9, 5, 2},
            {7, 2, 8, 4, 6, 5, 3, 9},
            {4, 9, 6, 8, 7, 3, 2, 5}
        };


        //int[][] matPuntos = generarMatriz(n);
        int kMax = 6; // movimientos
        PrograDinamica pd = new PrograDinamica(n, matPuntos, kMax);

        // casilla inicial
        int inicioX = 0;
        int inicioY = 0;

        
        int res = pd.resolverPD(inicioX, inicioY, kMax);
        
        System.out.println("\nMáxima suma posible en " + kMax + " movimientos = " + res);
*/

        sc.close();
    }

    
/*
    public static int[][] generarMatriz(int n) {
            int[][] matriz = new int[n][n];
            Random r = new Random();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    matriz[i][j] = r.nextInt(9) + 1; // valores entre 1 y 9
                }
            }
            return matriz;
        }*/
}
