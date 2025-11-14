package TPO;

public class Warnsdorff extends JuegoDelCaballero {

    public Warnsdorff(int n) {
        super(n);
        //TODO Auto-generated constructor stub
    }

    public boolean resolver(int inicioX, int inicioY){
        tablero[inicioX][inicioY] = 1; // inicio
        int x = inicioX;
        int y = inicioY; // guardan la pos del caballo
        
        for (int paso = 2; paso < n * n + 1; paso++){ // desde el paso 2 (xq arranca en 1) hasta llenar el tablero
            int siguienteX = -1;
            int siguienteY = -1; //variables para guardar la mejor casilla candidata en esta iteración
            int minGrado = Integer.MAX_VALUE; 

            for (int i = 0; i < 8; i++) { // 8 xq son 8 movs posibles del caballo
                int proxX = x + movEnX[i];
                int proxY = y + movEnY[i];

                if (esValido(proxX, proxY)){
                    int grado = contarMovsPosibles(proxX, proxY); // para moverse al de menor grado
                    
                    if (grado < minGrado){
                        minGrado = grado; // si el grado del posible sig mov es menor, lo actualiza
                        siguienteX = proxX; // y tambien actualiza la casilla mejor candidata.
                        siguienteY = proxY;
                    }
                }
            }
            // si no encuentra mov valido, sale
            if (siguienteX == -1){
                return false;
            }

            // Avanzamos al mejor movimiento
            x = siguienteX;
            y = siguienteY;
            tablero[x][y] = paso;
            
        }
        return true;
    }
    
    //Cuenta cuántos movimientos posibles tiene el caballo desde (x,y) que aún no fueron visitados.
    private int contarMovsPosibles(int x, int y) {
        int count = 0;

        for (int i = 0; i < 8; i++){
            int proxX = x + movEnX[i];
            int proxY = y + movEnY[i];

            if (esValido(proxX, proxY)){
                count++;
            }
        }

        return count;
    }
    
}
