import java.util.Random;

public class Ahorcado {

    private String palabraSecreta;
    private char[] palabraVisible;
    private int errores;
    private static final int MAX_ERRORES = 6;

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

        palabraSecreta = palabras[aleatorio.nextInt(palabras.length)];

        palabraVisible = new char[palabraSecreta.length()];

        for (int i = 0; i < palabraVisible.length; i++) {
            palabraVisible[i] = '-';
        }

        errores = 0;
    }

    public String mostrarPalabra() {
        return new String(palabraVisible);
    }

    public boolean intentarLetra(char letra) {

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