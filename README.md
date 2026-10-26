# Zig & Zag: Missão Espectral (PT)

Um jogo de plataformas 2D cooperativo desenvolvido em Java utilizando o motor Greenfoot. Dois espiões, Zig e Zag, devem infiltrar-se num castelo amaldiçoado, sobreviver às suas armadilhas e escapar com vida esquivando-se do Espião Amaldiçoado.

## 🎯 Objetivo do Jogo
Os jogadores devem colaborar para superar os níveis, recolher moedas, encontrar a chave que abre a porta para o nível seguinte e, finalmente, alcançar a Estrela do Nível 2 para ganhar a partida. Cuidado com a lava e os fantasmas!

## 🎮 Controlos
O jogo foi concebido para ser jogado em modo local com dois jogadores usando o mesmo teclado.

**Jogador 1: Zig (Espião Azul)**
* **A / D:** Mover para a esquerda e para a direita.
* **W:** Saltar.
* **S:** Lançar pedra (Atordoa os fantasmas durante 3 segundos).

**Jogador 2: Zag (Espião Vermelho)**
* **Setas Esquerda / Direita:** Mover para a esquerda e para a direita.
* **Seta Cima:** Saltar.
* **Seta Baixo:** Lançar pedra (Atordoa os fantasmas durante 3 segundos).

**Controlos Gerais**
* **ENTER:** Iniciar o jogo (Ecrã inicial) ou Voltar a jogar (Ecrã de Vitória/Derrota).

## ⚔️ Mecânicas e Inimigos
* **Pisão:** Se saltares e caíres exatamente em cima de um fantasma normal, irás derrotá-lo e ressaltar no ar.
* **Atordoamento:** As pedras não matam, mas tornam os fantasmas semitransparentes e inofensivos por tempo limitado.
* **O Boss Final (Espião Amaldiçoado):** Não pode ser morto nem pisado. É um obstáculo letal que levita invocando lacaios e disparando um raio negro. Os jogadores devem esquivar-se dele e sobreviver até chegar à estrela.

## 🏗️ Estrutura de Classes (POO)
O projeto aplica princípios de Programação Orientada a Objetos (POO), como a herança e o polimorfismo:

* **`Entidade` (Abstrata):** Classe base que gere a vida, o dano universal (`recibirImpacto()`) e as físicas de gravidade/colisões.
  * **`Jugador`:** Controla a lógica de movimento, invulnerabilidade temporária e recolha de itens. Herdada por `Zig` e `Zag`.
  * **`Inimigo`:** Define a patrulha básica. Herdada por `Fantasma` e `BossFinal`.
* **Mundos (`World`):** 
  * Ecrãs de interface: `PantallaInicio`, `Instrucciones`, `GameOver`, `Victoria`.
  * Níveis jogáveis: `Nivel1`, `Nivel2`.

## 👨‍💻 Autores
Desenvolvido para a disciplina de Programação Orientada por Objetos por:
* Víctor González
* Tania Vieira
* Pau Altemir

# Zig & Zag: Misión Espectral (ES)

Un videojuego de plataformas 2D cooperativo desarrollado en Java utilizando el motor Greenfoot. Dos espías, Zig y Zag, deben infiltrarse en un castillo maldito, sobrevivir a sus trampas y escapar con vida esquivando al Espía Maldito.

## 🎯 Objetivo del Juego
Los jugadores deben colaborar para superar los niveles, recoger monedas, encontrar la llave que abre la puerta al siguiente nivel y, finalmente, alcanzar la Estrella del Nivel 2 para ganar la partida. ¡Cuidado con la lava y los fantasmas!

## 🎮 Controles
El juego está diseñado para jugarse en local con dos jugadores usando el mismo teclado.

**Jugador 1: Zig (Espía Azul)**
* **A / D:** Moverse a izquierda y derecha.
* **W:** Saltar.
* **S:** Lanzar piedra (Aturde a los fantasmas durante 3 segundos).

**Jugador 2: Zag (Espía Rojo)**
* **Flechas Izquierda / Derecha:** Moverse a izquierda y derecha.
* **Flecha Arriba:** Saltar.
* **Flecha Abajo:** Lanzar piedra (Aturde a los fantasmas durante 3 segundos).

**Controles Generales**
* **ENTER:** Iniciar el juego (Pantalla de inicio) o Volver a jugar (Pantalla de Victoria/Derrota).

## ⚔️ Mecánicas y Enemigos
* **Pisotón:** Si saltas y caes justo encima de un fantasma normal, lo derrotarás y rebotarás en el aire.
* **Aturdimiento:** Las piedras no matan, pero vuelven a los fantasmas semitransparentes e inofensivos por tiempo limitado.
* **El Boss Final (Espía Maldito):** No se le puede matar ni pisar. Es un obstáculo letal que levita invocando esbirros y disparando un rayo oscuro. Los jugadores deben esquivarlo y sobrevivir hasta llegar a la estrella.

## 🏗️ Estructura de Clases (POO)
El proyecto aplica principios de Programación Orientada a Objetos (POO) como la herencia y el polimorfismo:

* **`Entidade` (Abstracta):** Clase base que gestiona la vida, el daño universal (`recibirImpacto()`) y las físicas de gravedad/colisiones.
  * **`Jugador`:** Controla la lógica de movimiento, invulnerabilidad temporal y recolección. Heredada por `Zig` y `Zag`.
  * **`Inimigo`:** Define la patrulla básica. Heredada por `Fantasma` y `BossFinal`.
* **Mundos (`World`):** 
  * Pantallas de interfaz: `PantallaInicio`, `Instrucciones`, `GameOver`, `Victoria`.
  * Niveles jugables: `Nivel1`, `Nivel2`.

## 👨‍💻 Autores
Desarrollado para la asignatura de Programación Orientada por Objetos por:
* Víctor González
* Tania Vieira
* Pau Altemir