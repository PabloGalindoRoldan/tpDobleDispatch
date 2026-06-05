package juego;

import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class Juego {
    // Opciones posibles
    private Map<String, ElementoDeJuego> mapaOpciones = Map.of(
        "piedra", new Piedra(),
        "papel", new Papel(),
        "tijera", new Tijera()
    );
    // Crear un objeto Scanner para leer la entrada del usuario
    private Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            ElementoDeJuego eleccionUsuario = elegirElementoUsuario(scanner);
            ElementoDeJuego eleccionComputadora = elegirElementoComputadora();

            // Mostrar las elecciones de ambos jugadores
            System.out.println("Tu elección: " + eleccionUsuario.getClass().getSimpleName());
            System.out.println("Elección de la computadora: " + eleccionComputadora.getClass().getSimpleName());

            // Mostrar el resultado
            System.out.println(new Jugada().jugar(eleccionUsuario, eleccionComputadora));

            continuar = preguntarSiQueremosContinuar();
        }// end while

        System.out.println("¡Hasta pronto!");
        scanner.close();
    }

    private ElementoDeJuego elegirElementoUsuario(Scanner scanner) {
        // Solicitar al usuario que ingrese su elección y devolver el Elemento correspondiente
        while (true) {
            System.out.println("Elige una opción: piedra, papel o tijera");
            String eleccion = scanner.nextLine().toLowerCase().trim();
            if (mapaOpciones.containsKey(eleccion)) {
                return mapaOpciones.get(eleccion);
            }
            System.out.println("Opción no válida. Intenta nuevamente.");
        }
    }

    private ElementoDeJuego elegirElementoComputadora() {
        // Elegir aleatoriamente un valor del mapa
        Random random = new Random();
        Object[] valores = mapaOpciones.values().toArray();
        int indice = random.nextInt(valores.length);
        return (ElementoDeJuego) valores[indice];
    }

    private boolean preguntarSiQueremosContinuar() {
        System.out.println("¿Desea continuar? s/n");
        Scanner scanner = new Scanner(System.in);
        String respuesta = scanner.nextLine();
        return respuesta.toLowerCase().charAt(0) == 's';
    }
}
