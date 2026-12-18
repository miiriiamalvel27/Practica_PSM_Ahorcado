import java.util.Scanner;
import java.io.Console;

public class Main {

    private static final int MAX_PARTIDAS = 5;
    private static final int VICTORIAS_NECESARIAS = 3;

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Console consola = System.console();

        String[] jugadores = new String[2];
        int[] victorias = new int[2];

        System.out.println("================================");
        System.out.println("   AHORCADO - COMPETICION 1 VS 1");
        System.out.println("================================");

        // Identificacion de los jugadores
        for (int i = 0; i < 2; i++) {

            System.out.print("Nombre del jugador " + (i + 1) + ": ");
            jugadores[i] = teclado.nextLine().trim();

            while (jugadores[i].isEmpty()) {
                System.out.print("El nombre no puede estar vacio: ");
                jugadores[i] = teclado.nextLine().trim();
            }
        }

        // Comprobacion de la consola para ocultar la palabra
        if (consola == null) {
            System.out.println(
                "ERROR: Ejecuta el programa directamente desde PowerShell.");
            teclado.close();
            return;
        }

        // Desarrollo de la competicion
        for (int partida = 1; partida <= MAX_PARTIDAS; partida++) {

            int jugadorPalabra = (partida - 1) % 2;
            int jugadorAdivina = 1 - jugadorPalabra;

            System.out.println("\n================================");
            System.out.println("         PARTIDA " + partida);
            System.out.println("================================");

            System.out.println(
                jugadores[jugadorPalabra] + " propone la palabra.");

            System.out.println(
                jugadores[jugadorAdivina] + " debe adivinarla.");

            System.out.println(
                "Entrega el teclado a " + jugadores[jugadorPalabra] + ".");

            System.out.println(
                "Pulsa ENTER cuando el adversario no este mirando.");

            teclado.nextLine();

            char[] palabraOculta = consola.readPassword(
                "Introduce la palabra secreta: ");

            if (palabraOculta == null || palabraOculta.length == 0) {
                System.out.println("Palabra no valida. Se repetira la partida.");
                partida--;
                continue;
            }

            String palabra = new String(palabraOculta).trim();
            java.util.Arrays.fill(palabraOculta, '\0');

            Ahorcado juego;

            try {
                juego = new Ahorcado(palabra);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                partida--;
                continue;
            }

            palabra = null;

            // Ocultar el historial de la terminal antes de entregar el turno
            System.out.println("\nEntrega el teclado a "
                    + jugadores[jugadorAdivina] + ".");

            System.out.println(
                "Pulsa ENTER para comenzar la partida.");

            teclado.nextLine();

            System.out.println("\nPalabra: " + juego.mostrarPalabra());

            // Desarrollo de la partida
            while (!juego.haGanado() && !juego.haPerdido()) {

                System.out.print("Introduce una letra: ");

                String entrada = teclado.nextLine()
                        .trim().toLowerCase();

                if (entrada.length() != 1 ||
                    !Character.isLetter(entrada.charAt(0))) {

                    System.out.println(
                        "Debes introducir una sola letra.");
                    continue;
                }

                char letra = entrada.charAt(0);

                if (juego.yaIntentada(letra)) {
                    System.out.println(
                        "Ya has utilizado esa letra. No pierdes intentos.");
                    continue;
                }

                if (juego.intentarLetra(letra)) {
                    System.out.println("Letra acertada.");
                } else {
                    System.out.println("Letra incorrecta.");
                }

                juego.mostrarAhorcado();

                System.out.println(
                    "Palabra: " + juego.mostrarPalabra());

                System.out.println(
                    "Errores: " + juego.getErrores()
                    + "/" + juego.getMaxErrores());
            }

            // Resultado de la partida
            System.out.println("\n================================");

            if (juego.haGanado()) {

                System.out.println(
                    "ENHORABUENA, " + jugadores[jugadorAdivina] + "!");

                victorias[jugadorAdivina]++;

            } else {

                System.out.println("HAS PERDIDO.");

                victorias[jugadorPalabra]++;
            }

            System.out.println(
                "La palabra era: " + juego.getPalabraSecreta());

            System.out.println("\nMARCADOR:");

            System.out.println(
                jugadores[0] + ": " + victorias[0] + " victorias.");

            System.out.println(
                jugadores[1] + ": " + victorias[1] + " victorias.");

            System.out.println("================================");

            // Comprobar si alguien ha ganado la competicion
            if (victorias[0] == VICTORIAS_NECESARIAS ||
                victorias[1] == VICTORIAS_NECESARIAS) {

                break;
            }
        }

        // Resultado final
        System.out.println("\n================================");
        System.out.println("       RESULTADO FINAL");
        System.out.println("================================");

        System.out.println(
            jugadores[0] + ": " + victorias[0] + " victorias.");

        System.out.println(
            jugadores[1] + ": " + victorias[1] + " victorias.");

        if (victorias[0] > victorias[1]) {

            System.out.println("GANADOR: " + jugadores[0]);

        } else if (victorias[1] > victorias[0]) {

            System.out.println("GANADOR: " + jugadores[1]);

        } else {

            System.out.println("EMPATE.");
        }

        System.out.println("================================");

        teclado.close();
    }
}