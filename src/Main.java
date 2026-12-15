import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Ahorcado juego = new Ahorcado();

        System.out.println("================================");
        System.out.println("       JUEGO DEL AHORCADO");
        System.out.println("================================");

        juego.mostrarAhorcado();

        System.out.println("Palabra: " + juego.mostrarPalabra());

        System.out.println("Errores: " + juego.getErrores()
                + "/" + juego.getMaxErrores());

        while (!juego.haGanado() && !juego.haPerdido()) {

            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim().toLowerCase();

            if (entrada.length() != 1 ||
                !Character.isLetter(entrada.charAt(0))) {

                System.out.println("Debes introducir una sola letra.");
                continue;
            }

            char letra = entrada.charAt(0);

            if (juego.intentarLetra(letra)) {
                System.out.println("Letra acertada.");
            } else {
                System.out.println("Letra incorrecta.");
            }

            juego.mostrarAhorcado();

            System.out.println("Palabra: " + juego.mostrarPalabra());

            System.out.println("Errores: " + juego.getErrores()
                    + "/" + juego.getMaxErrores());
        }

        System.out.println("================================");

        if (juego.haGanado()) {
            System.out.println("ENHORABUENA! HAS GANADO.");
        } else {
            System.out.println("HAS PERDIDO.");
        }

        System.out.println("La palabra era: "
                + juego.getPalabraSecreta());

        System.out.println("================================");

        teclado.close();
    }
}