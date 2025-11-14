package TPO;

public class PrograDinamica extends JuegoDelCaballero{

    private int [][] matPuntajes; // matriz de puntajes
    private Integer[][][] pd; // Programación Dinámica
    // tiene la posicion del caballo y los k
    // permite al algoritmo recordar los resultados de subproblemas ya resueltos

    public PrograDinamica(int n, int[][] matPuntajes, int kMax) {
        super(n);
        this.matPuntajes = matPuntajes;
        this.pd = new Integer[n][n][kMax+1]; // seria los maximos movs posibles, (kMax+1 tantos como movs quiera permtir) 
    }   // pd[x][y][k] → mejor puntaje desde (x,y) con k movimientos

    public int resolverPD(int x, int y, int k){
        return maxPuntaje(x, y, k);
    }
    
    private int maxPuntaje(int x, int y, int k){

        // Si ya está memoizado, lo retorno
        if (pd[x][y][k] != null){ // "si ya conozco la respuesta"
            return pd[x][y][k];
        } // sin esto, el algoritmo es exponencial, no haría PD
        
        // Caso base: sin movimientos restantes
        if (k == 0){
            pd[x][y][0] = matPuntajes[x][y];
            return pd[x][y][0];
        }

        int mejor = Integer.MIN_VALUE;

        // Probar los 8 movimientos posibles del caballo
        for (int i = 0; i < 8; i++){
            int nx = x + movEnX[i];
            int ny = y + movEnY[i];

            if (esValido(nx, ny)){ //calculo el mejor puntaje posible desde la pos con k - 1 movimientos restantes
                mejor = Math.max(mejor, maxPuntaje(nx, ny, k - 1));
            } // tomo el máximoo de entre todos los posibles
        }
                //a medida que las llamadas recursivas terminan y regresan sus valores,
                // la variable mejor se va actualizando con los puntajes más altos encontrados
                // en cada nivel del árbol de búsqueda.
                
        // Guardar en PD el resultado
        pd[x][y][k] = matPuntajes[x][y] + mejor;

        return pd[x][y][k];
    }
}
