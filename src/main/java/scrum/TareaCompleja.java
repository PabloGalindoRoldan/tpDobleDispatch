package scrum;

import java.util.ArrayList;
import java.util.List;

public class TareaCompleja implements ItemDeProyecto {
    public static final String VALIDA_HISTORIA = "Solo tareas de desarrollo se permiten en una historia de usuario";
    public static final String VALIDA_EPICA = "Solo spikes se permiten en una epica";
    public static final String VALIDA_TAREA_COMPLEJA = "No puede crear TS o Spike como Tarea Compleja";
    public static final String ITEM_INVALIDO = "No se puede agregar este tipo de item";

    private List<ItemDeProyecto> items;
    private int horasEstimadas;
    private TipoTarea tipoTarea;

    public TareaCompleja(int horasEstimadas, TipoTarea tipoTarea) {
        if (tipoTarea.equals(TipoTarea.TAREA_DESARROLLO) || tipoTarea.equals(TipoTarea.SPIKE)) {
            throw new RuntimeException(VALIDA_TAREA_COMPLEJA);
        }
        this.horasEstimadas = horasEstimadas;
        this.tipoTarea = tipoTarea;
        this.items = new ArrayList<>();
    }

    public void agregarItem(ItemDeProyecto item) {
        // Validación usando double dispatch
        if (!this.tipoTarea.puedeContener(item)) {
            // Mensaje de error específico según el tipo de contenedor
            if (this.tipoTarea.equals(TipoTarea.HISTORIA_USUARIO)) {
                throw new RuntimeException(VALIDA_HISTORIA);
            } else if (this.tipoTarea.equals(TipoTarea.EPICA)) {
                throw new RuntimeException(VALIDA_EPICA);
            } else {
                throw new RuntimeException(ITEM_INVALIDO);
            }
        }

        this.items.add(item);
    }


    @Override
    public int horasTotales() {
        int horasTotales = this.horasEstimadas;
        for (ItemDeProyecto item : items) {
            horasTotales += item.horasTotales();
        }
        return horasTotales;
    }

    @Override
    public TipoTarea tipoTarea() {
        return this.tipoTarea;
    }
}
