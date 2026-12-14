# Diseño del ahorcado - v1.0

## Objetivo

Desarrollar un juego del ahorcado en Java mediante
una aplicación de consola, en el que el jugador
compite contra el sistema.

## Estructura del programa

### Clase Main

Responsable de la interacción con el jugador,
la lectura de letras y el control de la partida.

### Clase Ahorcado

Responsable de gestionar la lógica del juego.

Atributos:
- Palabra secreta.
- Palabra visible.
- Número de errores.
- Máximo de errores: 6.

Métodos previstos:
- Ahorcado()
- mostrarPalabra()
- intentarLetra(char letra)
- mostrarAhorcado()
- haGanado()
- haPerdido()

## Funcionamiento

1. Seleccionar una palabra de un conjunto predefinido.
2. Mostrar un guion por cada letra.
3. Solicitar una letra al jugador.
4. Mostrar todas las posiciones de la letra acertada.
5. Incrementar los errores si la letra es incorrecta.
6. Representar progresivamente el ahorcado.
7. Finalizar cuando se adivine la palabra o se
   alcancen seis errores.
8. Informar al jugador de la victoria o derrota.

## Consideraciones

El diseño separa la lógica del juego de la interacción
con el usuario para facilitar su ampliación en v1.1.