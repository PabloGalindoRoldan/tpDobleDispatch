package juego;

public abstract class ElementoDeJuego {

    public abstract boolean leGanaA(ElementoDeJuego eleccionComputadora);
    public abstract boolean pierdeConPapel();
    public abstract boolean pierdeConTijera();
    public abstract boolean pierdeConPiedra();
}
