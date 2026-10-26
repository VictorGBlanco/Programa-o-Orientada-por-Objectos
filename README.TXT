========================================
ZIG & ZAG: MISSAO ESPECTRAL (PT)
========================================

Um jogo de plataformas 2D cooperativo desenvolvido em Java utilizando o motor Greenfoot. Dois espioes, Zig e Zag, devem infiltrar-se num castelo amaldicoado, sobreviver as suas armadilhas e escapar com vida esquivando-se do Espiao Amaldicoado.

--- OBJETIVO DO JOGO ---
Os jogadores devem colaborar para superar os niveis, recolher moedas, encontrar a chave que abre a porta para o nivel seguinte e, finalmente, alcancar a Estrela do Nivel 2 para ganhar a partida. Cuidado com a lava e os fantasmas!

--- CONTROLOS ---
O jogo foi concebido para ser jogado em modo local com dois jogadores usando o mesmo teclado.

Jogador 1: Zig (Espiao Azul)
- A / D: Mover para a esquerda e para a direita.
- W: Saltar.
- S: Lancar pedra (Atordoa os fantasmas durante 3 segundos).

Jogador 2: Zag (Espiao Vermelho)
- Setas Esquerda / Direita: Mover para a esquerda e para a direita.
- Seta Cima: Saltar.
- Seta Baixo: Lancar pedra (Atordoa os fantasmas durante 3 segundos).

Controlos Gerais
- ENTER: Iniciar o jogo (Ecra inicial) ou Voltar a jogar (Ecra de Vitoria/Derrota).

--- MECANICAS E INIMIGOS ---
- Pisao: Se saltares e caires exatamente em cima de um fantasma normal, iras derrota-lo e ressaltar no ar.
- Atordoamento: As pedras nao matam, mas tornam os fantasmas semitransparentes e inofensivos por tempo limitado.
- O Boss Final (Espiao Amaldicoado): Nao pode ser morto nem pisado. E um obstaculo letal que levita invocando lacaios e disparando um raio negro. Os jogadores devem esquivar-se dele e sobreviver ate chegar a estrela.

--- ESTRUTURA DE CLASSES (POO) ---
O projeto aplica principios de Programacao Orientada a Objetos (POO), como a heranca e o polimorfismo:

- Entidade (Abstrata): Classe base que gere a vida, o dano universal (recibirImpacto) e as fisicas de gravidade/colisoes.
  * Jugador: Controla a logica de movimento, invulnerabilidade temporaria e recolha de itens. Herdada por Zig e Zag.
  * Inimigo: Define a patrulha basica. Herdada por Fantasma e BossFinal.
- Mundos (World): 
  * Ecras de interface: PantallaInicio, Instrucciones, GameOver, Victoria.
  * Niveis jogaveis: Nivel1, Nivel2.

--- AUTORES ---
Desenvolvido para a disciplina de Programacao Orientada por Objetos por:
- Victor Gonzalez
- Tania Vieira
- Pau Altemir

========================================
ZIG & ZAG: MISION ESPECTRAL (ES)
========================================

Un videojuego de plataformas 2D cooperativo desarrollado en Java utilizando el motor Greenfoot. Dos espias, Zig y Zag, deben infiltrarse en un castillo maldito, sobrevivir a sus trampas y escapar con vida esquivando al Espia Maldito.

--- OBJETIVO DEL JUEGO ---
Los jugadores deben colaborar para superar los niveles, recoger monedas, encontrar la llave que abre la puerta al siguiente nivel y, finalmente, alcanzar la Estrella del Nivel 2 para ganar la partida. ¡Cuidado con la lava y los fantasmas!

--- CONTROLES ---
El juego esta disenado para jugarse en local con dos jugadores usando el mismo teclado.

Jugador 1: Zig (Espia Azul)
- A / D: Moverse a izquierda y derecha.
- W: Saltar.
- S: Lanzar piedra (Aturde a los fantasmas durante 3 segundos).

Jugador 2: Zag (Espia Rojo)
- Flechas Izquierda / Derecha: Moverse a izquierda y derecha.
- Flecha Arriba: Saltar.
- Flecha Abajo: Lanzar piedra (Aturde a los fantasmas durante 3 segundos).

Controles Generales
- ENTER: Iniciar el juego (Pantalla de inicio) o Volver a jugar (Pantalla de Victoria/Derrota).

--- MECANICAS Y ENEMIGOS ---
- Pisoton: Si saltas y caes justo encima de un fantasma normal, lo derrotaras y rebotaras en el aire.
- Aturdimiento: Las piedras no matan, pero vuelven a los fantasmas semitransparentes e inofensivos por tiempo limitado.
- El Boss Final (Espia Maldito): No se le puede matar ni pisar. Es un obstaculo letal que levita invocando esbirros y disparando un rayo oscuro. Los jugadores deben esquivarlo y sobrevivir hasta llegar a la estrella.

--- ESTRUCTURA DE CLASES (POO) ---
El proyecto aplica principios de Programacion Orientada a Objetos (POO) como la herencia y el polimorfismo:

- Entidade (Abstracta): Clase base que gestiona la vida, el dano universal (recibirImpacto) y las fisicas de gravedad/colisiones.
  * Jugador: Controla la logica de movimiento, invulnerabilidad temporal y recoleccion. Heredada por Zig y Zag.
  * Inimigo: Define la patrulla basica. Heredada por Fantasma y BossFinal.
- Mundos (World): 
  * Pantallas de interfaz: PantallaInicio, Instrucciones, GameOver, Victoria.
  * Niveles jugables: Nivel1, Nivel2.

--- AUTORES ---
Desarrollado para la asignatura de Programacion Orientada por Objetos por:
- Victor Gonzalez
- Tania Vieira
- Pau Altemir