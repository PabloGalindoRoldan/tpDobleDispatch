package laserX;

public class Director implements TipoCargo {
    @Override
    public boolean puedeAsumeA(Empleado subordinado) {
        // Un Director solo puede asumir a Mandos Medios
        return subordinado.cargo().esMandoMedio();
    }

    @Override
    public String toString() {
        return "Director";
    }
}

