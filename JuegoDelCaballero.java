package TPO;

public class JuegoDelCaballero {
    
    protected int n; //Tamaño del Tablero
    protected int[][] tablero;

    // Posibles movimientos del caballo (8 direcciones)
    protected final int[] movEnX = {2, 1,-1,-2, -2, -1, 1, 2};
    protected final int[] movEnY = {1, 2, 2, 1, -1, -2,-2,-1};

    public JuegoDelCaballero(int n) {
        this.n = n;
        this.tablero = new int[n][n]; // de tamaño NxN

        // poner todos en -1 (no visitados)
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                tablero[i][j] = -1;
            }
        }
    }

    public int getN() {
        return n;
    }

    // Verificar si es válido para el siguiente movimiento
    protected boolean esValido(int x, int y){
        return (x >= 0 && x < n && y >= 0 && y < n && tablero[x][y] == -1); // devuelve true o false dependiendo si cumple
    }// coords (no neg) (no exceda tablero)          (que no este visitado)

    // Imprimir el tablero (lindo)
    public void imprimirTablero(){
        System.out.println("-".repeat(n*n/2+4));
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.printf("%2d ", tablero[i][j]);
            }
            System.out.println();
        }
    }

    public int[][] getTablero() {
        return tablero;
    }

    public void limpiarTablero() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) { // recorre el tablero y lo llena de "-1"
                tablero[i][j] = -1;
            }
        }
    }
}
