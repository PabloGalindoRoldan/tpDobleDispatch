package laserX;

public enum Cargo {
    DIRECTOR {
        @Override
        public boolean esMandoMedio() {
            return false;
        }

        @Override
        public boolean esJunior() {
            return false;
        }

        @Override
        public boolean esDirector() {
            return true;
        }
    },
    MANDOMEDIO {
        @Override
        public boolean esMandoMedio() {
            return true;
        }

        @Override
        public boolean esJunior() {
            return false;
        }

        @Override
        public boolean esDirector() {
            return false;
        }
    },
    JUNIOR {
        @Override
        public boolean esMandoMedio() {
            return false;
        }

        @Override
        public boolean esJunior() {
            return true;
        }

        @Override
        public boolean esDirector() {
            return false;
        }
    };

    public abstract boolean esMandoMedio();
    public abstract boolean esJunior();
    public abstract boolean esDirector();
}
