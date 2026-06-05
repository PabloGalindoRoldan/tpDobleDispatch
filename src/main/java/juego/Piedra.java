package juego;

public class Piedra extends ElementoDeJuego{

    @Override
    public boolean leGanaA(ElementoDeJuego eleccionComputadora) {
        return eleccionComputadora.pierdeConPiedra();
    }

    @Override
    public boolean pierdeConPapel(){
        return true;
    }

    @Override
    public boolean pierdeConTijera(){
        return false;
    }

    @Override
    public boolean pierdeConPiedra(){
        return false;
    }
}
