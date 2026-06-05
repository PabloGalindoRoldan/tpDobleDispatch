package laserX;

public class Junior implements TipoCargo {
    @Override
    public boolean puedeAsumeA(Empleado subordinado) {
        // Un Junior no puede asumir a nadie
        return false;
    }

    @Override
    public String toString() {
        return "Junior";
    }
}

