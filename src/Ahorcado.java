import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.Locale;

public class Ahorcado {

    private String palabraSecreta;
    private char[] palabraVisible;
    private int errores;
    private Set<Character> letrasUtilizadas;

    private static final int MAX_ERRORES = 6;

    // Constructor original: seleccion aleatoria
    public Ahorcado() {

        String[] palabras = {
            "programacion",
            "ordenador",
            "java",
            "calidad",
            "software",
            "universidad"
        };

        Random aleatorio = new Random();

        palabraSecreta =
                palabras[aleatorio.nextInt(palabras.length)];

        inicializarPartida();
    }

    // Nuevo constructor: palabra introducida por un jugador
    public Ahorcado(String palabra) {

        if (palabra == null || palabra.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La palabra no puede estar vacia.");
        }

        palabraSecreta = palabra.trim().toLowerCase(Locale.ROOT);

        if (!palabraSecreta.matches("[\\p{L}]+")) {
            throw new IllegalArgumentException(
                    "La palabra solo puede contener letras.");
        }

        inicializarPartida();
    }

    // Inicializacion comun de ambas modalidades
    private void inicializarPartida() {

        palabraVisible = new char[palabraSecreta.length()];

        for (int i = 0; i < palabraVisible.length; i++) {
            palabraVisible[i] = '-';
        }

        errores = 0;
        letrasUtilizadas = new HashSet<>();
    }

    public String mostrarPalabra() {
        return new String(palabraVisible);
    }

    // Comprueba si una letra ya fue utilizada
    public boolean yaIntentada(char letra) {
        return letrasUtilizadas.contains(
                Character.toLowerCase(letra));
    }

    public boolean intentarLetra(char letra) {

        letra = Character.toLowerCase(letra);

        if (yaIntentada(letra)) {
            return false;
        }

        letrasUtilizadas.add(letra);

        boolean acertada = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {

            if (palabraSecreta.charAt(i) == letra) {
                palabraVisible[i] = letra;
                acertada = true;
            }
        }

        if (!acertada && errores < MAX_ERRORES) {
            errores++;
        }

        return acertada;
    }

    public int getErrores() {
        return errores;
    }

    public int getMaxErrores() {
        return MAX_ERRORES;
    }

    public void mostrarAhorcado() {

        System.out.println("  +-----+");
        System.out.println("  |     |");

        System.out.println(errores >= 1 ? "  O     |" : "        |");

        if (errores >= 4) {
            System.out.println(" /|\\    |");
        } else if (errores >= 3) {
            System.out.println(" /|     |");
        } else if (errores >= 2) {
            System.out.println("  |     |");
        } else {
            System.out.println("        |");
        }

        if (errores >= 6) {
            System.out.println(" / \\    |");
        } else if (errores >= 5) {
            System.out.println(" /      |");
        } else {
            System.out.println("        |");
        }

        System.out.println("        |");
        System.out.println("=========");
    }

    public boolean haGanado() {

        for (char letra : palabraVisible) {
            if (letra == '-') {
                return false;
            }
        }

        return true;
    }

    public boolean haPerdido() {
        return errores >= MAX_ERRORES;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}