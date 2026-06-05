package laserX;

import java.util.ArrayList;
import java.util.List;

public class EmpleadoJerarquico implements Empleado {
    public static final String ASIGNACION_EMPLEADO_INVALIDA = "Asignación de empleado inválida";
    private final String nombre;
    private List<Empleado> empleados;
    private float salario;
    private TipoCargo tipoCargo;
    private Cargo cargo;

    public EmpleadoJerarquico(String nombre, float salario, TipoCargo tipoCargo) {
        if (tipoCargo == null) {
            throw new RuntimeException("El tipo de cargo no puede ser nulo");
        }
        this.nombre = nombre;
        this.salario = salario;
        this.tipoCargo = tipoCargo;
        this.empleados = new ArrayList<>();

        // Asignar el cargo enum correspondiente basado en el tipo de cargo
        if (tipoCargo instanceof Director) {
            this.cargo = Cargo.DIRECTOR;
        } else if (tipoCargo instanceof MandoMedio) {
            this.cargo = Cargo.MANDOMEDIO;
        } else {
            throw new RuntimeException("Tipo de cargo desconocido");
        }
    }

    /**
     * Agrega un empleado como subordinado usando double dispatch
     * para validar si el subordinado es válido para este cargo
     */
    public void agregarEmpleado(Empleado empleado) {
        if (!tipoCargo.puedeAsumeA(empleado)) {
            throw new RuntimeException(ASIGNACION_EMPLEADO_INVALIDA);
        }
        this.empleados.add(empleado);
    }

    /**
     * Verifica si un empleado está en la lista de subordinados
     */
    public boolean tieneDeEmpeadoA(Empleado empleado) {
        return this.empleados.contains(empleado);
    }

    @Override
    public float calcularSalario() {
        float total = this.salario;
        for (Empleado m : empleados) {
            total += m.calcularSalario();
        }
        return total;
    }

    @Override
    public Cargo cargo() {
        return this.cargo;
    }

    @Override
    public TipoCargo tipoCargo() {
        return this.tipoCargo;
    }
}
