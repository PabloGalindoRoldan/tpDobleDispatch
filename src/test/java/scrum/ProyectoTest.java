package scrum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProyectoTest {

    @Test
    public void hitoriaNoPuedeContenerAHistoria() {
        var tareaCompleja = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        var tareaCompleja2 = new TareaCompleja(20, TipoTarea.HISTORIA_USUARIO);
        var e = assertThrows(RuntimeException.class, () -> {
            tareaCompleja.agregarItem(tareaCompleja2);
        });

        assertEquals(TareaCompleja.VALIDA_HISTORIA, e.getMessage());
    }

    @Test
    public void hitoriaNoPuedeContenerASpike() {
        var tareaCompleja = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        var spike = new Tarea(20, TipoTarea.SPIKE);
        var e = assertThrows(RuntimeException.class, () -> {
            tareaCompleja.agregarItem(spike);
        });
        assertEquals(TareaCompleja.VALIDA_HISTORIA, e.getMessage());
    }

    @Test
    public void epicaNoPuedeContenerTareaDesarrollo() {
        var tareaCompleja = new TareaCompleja(10, TipoTarea.EPICA);
        var td = new Tarea(20, TipoTarea.TAREA_DESARROLLO);
        var e = assertThrows(RuntimeException.class, () -> {
            tareaCompleja.agregarItem(td);
        });
        assertEquals(TareaCompleja.VALIDA_EPICA, e.getMessage());
    }

    @Test
    public void noPuedoCrearUnaEpicaComoTareaSimple() {
        var e = assertThrows(RuntimeException.class, () -> {
            new Tarea(20, TipoTarea.EPICA);
        });
        assertEquals(Tarea.VALIDA_TAREA_SIMPLE, e.getMessage());
    }

    @Test
    public void noPuedoCrearUnaHSComoTareaSimple() {
        var e = assertThrows(RuntimeException.class, () -> {
            new Tarea(20, TipoTarea.HISTORIA_USUARIO);
        });
        assertEquals(Tarea.VALIDA_TAREA_SIMPLE, e.getMessage());
    }

    @Test
    public void noPuedoCrearUnSpikeComoTareaCompleja() {
        var e = assertThrows(RuntimeException.class, () -> {
            new TareaCompleja(20, TipoTarea.SPIKE);
        });
        assertEquals(TareaCompleja.VALIDA_TAREA_COMPLEJA, e.getMessage());
    }

    @Test
    public void historiaSiPuedeContenerTareaDesarrollo() {
        var historia = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        var tareaDesarrollo = new Tarea(20, TipoTarea.TAREA_DESARROLLO);
        // No debe lanzar excepción
        historia.agregarItem(tareaDesarrollo);
        assertEquals(30, historia.horasTotales());
    }

    @Test
    public void epicaSiPuedeContenerSpike() {
        var epica = new TareaCompleja(15, TipoTarea.EPICA);
        var spike = new Tarea(25, TipoTarea.SPIKE);
        // No debe lanzar excepción
        epica.agregarItem(spike);
        assertEquals(40, epica.horasTotales());
    }

    @Test
    public void epicaSiPuedeContenerHistoriaDeUsuario() {
        var epica = new TareaCompleja(5, TipoTarea.EPICA);
        var historia = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        // No debe lanzar excepción
        epica.agregarItem(historia);
        assertEquals(15, epica.horasTotales());
    }

    @Test
    public void historiaConMultiplesTareasDeDesarrollo() {
        var historia = new TareaCompleja(5, TipoTarea.HISTORIA_USUARIO);
        var tarea1 = new Tarea(10, TipoTarea.TAREA_DESARROLLO);
        var tarea2 = new Tarea(15, TipoTarea.TAREA_DESARROLLO);

        historia.agregarItem(tarea1);
        historia.agregarItem(tarea2);

        assertEquals(30, historia.horasTotales());
    }

    @Test
    public void epicaConHistoriasYSpikes() {
        var epica = new TareaCompleja(5, TipoTarea.EPICA);
        var historia = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        var spike = new Tarea(20, TipoTarea.SPIKE);
        var tareaDesarrollo = new Tarea(15, TipoTarea.TAREA_DESARROLLO);

        // Agregar spike a la épica
        epica.agregarItem(spike);

        // Agregar historia a la épica
        epica.agregarItem(historia);

        // Agregar tarea de desarrollo a la historia
        historia.agregarItem(tareaDesarrollo);

        // Horas totales: 5 (épica) + 20 (spike) + 10 (historia) + 15 (tarea desarrollo)
        assertEquals(50, epica.horasTotales());
    }

    @Test
    public void historiaNoPuedeContenerEpica() {
        var historia = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        var epica = new TareaCompleja(20, TipoTarea.EPICA);

        var e = assertThrows(RuntimeException.class, () -> {
            historia.agregarItem(epica);
        });

        assertEquals(TareaCompleja.VALIDA_HISTORIA, e.getMessage());
    }

    @Test
    public void historiaNoPuedeContenerOthHistoria() {
        var historia1 = new TareaCompleja(10, TipoTarea.HISTORIA_USUARIO);
        var historia2 = new TareaCompleja(20, TipoTarea.HISTORIA_USUARIO);

        var e = assertThrows(RuntimeException.class, () -> {
            historia1.agregarItem(historia2);
        });

        assertEquals(TareaCompleja.VALIDA_HISTORIA, e.getMessage());
    }
}
