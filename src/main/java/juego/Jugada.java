package juego;

public class Jugada {
    public static final String PIEDRA = "piedra";
    public static final String TIJERA = "tijera";
    public static final String PAPEL = "papel";
    public static final String GANASTE = "¡Ganaste!";
    public static final String PERDISTE = "¡Perdiste!";
    public static final String EMPATE = "¡Es un empate!";

    public String jugar(ElementoDeJuego eleccionUsuario, ElementoDeJuego eleccionComputadora) {
        String resultado;
        if (eleccionUsuario.leGanaA(eleccionComputadora)) {
            resultado = GANASTE;
        } else if (eleccionComputadora.leGanaA(eleccionUsuario)) {
            resultado = PERDISTE;
        } else {
            resultado = EMPATE;
        }
        return resultado;
    }

    // Overload to accept the string constants used in tests
    public String jugar(String eleccionUsuario, String eleccionComputadora) {
        return jugar(toElemento(eleccionUsuario), toElemento(eleccionComputadora));
    }

    private ElementoDeJuego toElemento(String nombre) {
        if (PIEDRA.equalsIgnoreCase(nombre)) return new Piedra();
        if (PAPEL.equalsIgnoreCase(nombre)) return new Papel();
        if (TIJERA.equalsIgnoreCase(nombre)) return new Tijera();
        throw new IllegalArgumentException("Opción inválida: " + nombre);
    }
}
