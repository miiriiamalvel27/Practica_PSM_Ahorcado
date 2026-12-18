# Diseño del segundo incremento: Ahorcado v1.1

## 1. Objetivo

Ampliar el juego del ahorcado de la versión 1.0 incorporando un modo de competición entre dos jugadores, manteniendo las funcionalidades existentes.

## 2. Funcionalidades

### 2.1. Competición entre dos jugadores

- Participarán dos jugadores identificados por sus nombres.
- La competición tendrá un máximo de cinco partidas.
- Ganará el primer jugador que consiga tres victorias.

### 2.2. Alternancia de roles

- En la primera partida, el jugador 1 propondrá la palabra secreta y el jugador 2 intentará adivinarla.
- En la siguiente partida se intercambiarán los roles.
- La alternancia continuará durante toda la competición.

### 2.3. Ocultación de la palabra secreta

- El jugador que propone la palabra la introducirá mediante el teclado.
- Los caracteres introducidos no se mostrarán por pantalla.
- El adversario solamente visualizará los guiones correspondientes a la longitud de la palabra.
- Si se agotan los seis intentos, se revelará la palabra secreta.

### 2.4. Control de letras repetidas

- Se almacenarán las letras introducidas durante cada partida.
- Una letra repetida no modificará el contador de errores.
- Se informará al jugador de que ya había utilizado esa letra.

### 2.5. Acumulación de resultados

- Se registrará el resultado de cada partida.
- Cada victoria incrementará el marcador del jugador correspondiente.
- La competición finalizará cuando un jugador alcance tres victorias.
- Se mostrará el resultado final y el ganador.

## 3. Diseño de clases

### Ahorcado.java

Se mantendrá como responsable de la lógica individual de cada partida.

Modificaciones previstas:

- Incorporar un mecanismo para almacenar las letras utilizadas.
- Detectar letras repetidas.
- Permitir recibir una palabra secreta proporcionada por un jugador.
- Mantener el límite de seis errores.
- Conservar la representación gráfica del ahorcado.
- Mantener la detección de victoria y derrota.

Se conservará el constructor actual para mantener el funcionamiento de la versión 1.0.

### Main.java

Se encargará de gestionar la competición.

Modificaciones previstas:

- Solicitar los nombres de los jugadores.
- Gestionar la introducción oculta de palabras.
- Alternar los roles.
- Controlar las cinco partidas como máximo.
- Acumular las victorias.
- Determinar y mostrar el ganador.

## 4. Pruebas previstas

- Introducción de una palabra secreta sin mostrar sus caracteres.
- Alternancia correcta de los roles.
- Victoria de cada jugador.
- Finalización al alcanzar tres victorias.
- Finalización de las cinco partidas.
- Rechazo de letras repetidas sin penalización.
- Mantenimiento del límite de seis errores.
- Conservación de las funcionalidades de v1.0.

## 5. Compatibilidad

La aplicación continuará ejecutándose mediante consola utilizando Java JDK 21, sin incorporar interfaces gráficas ni dependencias externas.