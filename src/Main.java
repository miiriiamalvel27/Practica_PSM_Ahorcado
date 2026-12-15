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

        while (true) {

            System.out.print("Introduce una letra (0 para salir): ");
            String entrada = teclado.nextLine().trim().toLowerCase();

            if (entrada.equals("0")) {
                break;
            }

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

        teclado.close();
    }
}