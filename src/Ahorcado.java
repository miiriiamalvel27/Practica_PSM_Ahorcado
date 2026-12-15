import java.util.Random;

public class Ahorcado {

    private String palabraSecreta;
    private char[] palabraVisible;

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

        return acertada;
    }
}