package juego;

public class Papel extends ElementoDeJuego{

    @Override
    public boolean leGanaA(ElementoDeJuego eleccionComputadora) {
        return eleccionComputadora.pierdeConPapel();
    }

    @Override
    public boolean pierdeConPapel(){
        return false;
    }

    @Override
    public boolean pierdeConTijera(){
        return true;
    }

    @Override
    public boolean pierdeConPiedra(){
        return false;
    }
}
