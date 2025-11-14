package TPO;

public class Backtracking extends JuegoDelCaballero{

    private int caminosPosibles = 0;

    public Backtracking(int n) {
        super(n);
    }
    
    // Mostrar una sola solución (la primera)
    public boolean resolver(int inicioX, int inicioY){
        limpiarTablero();
        tablero[inicioX][inicioY] = 1; // primer movimiento

        if (resolucion(inicioX, inicioY, 2)){
            System.out.println();
            System.out.println("Técnica de Backtracking (1 sol)");
            imprimirTablero(); //crear funcion para imprimir y que se vea bien
            return true;
        } else {
            System.out.println("No existe 1 solución para un tablero de "+n+"x"+n);
            return false;
        }
    }

    // Funcion recursiva para intentar encontrar el tour
    private boolean resolucion(int x, int y, int numMov){

        // Caso Base: completar todos los casilleros
        if (numMov == n * n + 1){ // +1 asi empieza en 1 y termina en el ultimo numero
            return true;
        }
        
        // Prueba los 8 movs del caballo
        for (int i = 0; i < 8; i++){
            int proxX = x + movEnX[i];
            int proxY = y + movEnY[i];
            
            if (esValido(proxX, proxY)){
                tablero[proxX][proxY] = numMov; // reemplazar en el tablero el número de movimiento
                
                if (resolucion(proxX, proxY, numMov + 1)){
                    return true;
                } else {            // Truco Backtracking
                    tablero[proxX][proxY] = -1; // vuelvo y lo dejo en -1 (no visitado)
                }
            }
        }
        return false;
    }


    // Mostrar TODAS las soluciones
    public void resolverTodos( int inicioX, int inicioY) {

        limpiarTablero();
        caminosPosibles = 0;
        tablero[inicioX][inicioY] = 1; // marco la pos inicial con 1

        resolucionTodos(inicioX, inicioY, 1);

        // Si completó todo el recorrido:
        if (caminosPosibles == 0) {
            System.out.println("No se encontró solución alguna");
        } else {
            System.out.println();
            System.out.println("Total de soluciones encontradas: " + caminosPosibles);
        }
    }

    private void resolucionTodos(int x, int y, int mov){

        if (mov == n * n){
            caminosPosibles++;
            System.out.println();
            System.out.println("Solución #" + caminosPosibles + ":");
            imprimirTablero();
            return; // para no cortar
        }

        // Probar los 8 movimientos posibles
        for (int i = 0; i < 8; i++) {
            int proxX = x + movEnX[i];
            int proxY = y + movEnY[i];

            if (esValido(proxX, proxY)) {
                tablero[proxX][proxY] = mov + 1;
                resolucionTodos(proxX, proxY, mov + 1); // no corta
                tablero[proxX][proxY] = -1; // Truco Backtrack
            }
        }
    }

    public int getContadorSoluciones() {
        return caminosPosibles;
    }
}
