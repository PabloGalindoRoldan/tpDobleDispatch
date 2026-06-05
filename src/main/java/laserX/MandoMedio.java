package laserX;

public class MandoMedio implements TipoCargo {
    @Override
    public boolean puedeAsumeA(Empleado subordinado) {
        // Un Mando Medio solo puede asumir a empleados Junior
        return subordinado.cargo().esJunior();
    }

    @Override
    public String toString() {
        return "Mando Medio";
    }
}

