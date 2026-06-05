package juego;

public class Tijera extends ElementoDeJuego{

    @Override
    public boolean leGanaA(ElementoDeJuego eleccionComputadora) {
       return eleccionComputadora.pierdeConTijera();
    }

    @Override
    public boolean pierdeConPapel(){
        return false;
    }

    @Override
    public boolean pierdeConTijera(){
        return false;
    }

    @Override
    public boolean pierdeConPiedra(){
        return true;
    }
}
