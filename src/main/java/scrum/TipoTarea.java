package scrum;

public enum TipoTarea {
    TAREA_DESARROLLO {
        @Override
        public boolean puedeContener(ItemDeProyecto item) {
            // Las tareas de desarrollo no pueden contener nada (son hojas)
            return false;
        }
    },
    SPIKE {
        @Override
        public boolean puedeContener(ItemDeProyecto item) {
            // Los spikes no pueden contener nada (son hojas)
            return false;
        }
    },
    HISTORIA_USUARIO {
        @Override
        public boolean puedeContener(ItemDeProyecto item) {
            // Una historia de usuario solo puede contener tareas de desarrollo
            return item.tipoTarea() == TAREA_DESARROLLO;
        }
    },
    EPICA {
        @Override
        public boolean puedeContener(ItemDeProyecto item) {
            // Una épica puede contener historias de usuario y spikes
            TipoTarea tipo = item.tipoTarea();
            return tipo == HISTORIA_USUARIO || tipo == SPIKE;
        }
    };

    public abstract boolean puedeContener(ItemDeProyecto item);
}
