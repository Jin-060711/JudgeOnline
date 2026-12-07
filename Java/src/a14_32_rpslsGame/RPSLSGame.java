package a14_32_rpslsGame;

import java.util.Random;
import java.util.Scanner;

public class RPSLSGame {

    public static Scanner scanner = new Scanner(System.in);
    public static int pointsPlayer = 0;
    public static int pointsComputer = 0;

    Random random = new Random();

    public String init() {
        return """
                **********************************************************************
                * ROCK PAPER SCISSORS LIZARD SPOCK                    © Joan Sèculi  *
                *                                                                    *
                * An extension of the children's game of rock paper scissors,        *
                * with two additional handshapes: lizard and Spock.                  *
                * Rules:                                                             *
                * Scissors cuts paper                                                *
                * Paper covers rock                                                  *
                * Rock crushes lizard                                                *
                * Lizard poisons Spock                                               *
                * Spock smashes scissors                                             *
                * Scissors decapitates lizard                                        *
                * Lizard eats paper                                                  *
                * Paper disproves Spock                                              *
                * Spock vaporizes rock                                               *
                * and as it always has, rock crushes scissors.                       *
                **********************************************************************
                """;
    }

    public byte menuOption() {
        byte opcion;

        System.out.println("1:ROCK 2:PAPER 3:SCISSORS 4:LIZARD 5:SPOCK");
        System.out.println("CHOOSE YOUR OPTION:");
        opcion = scanner.nextByte();

        while (opcion < 1 || opcion > 5) {
            System.out.println("ERROR. CHOOSE YOUR OPTION:");
            opcion = scanner.nextByte();
        }

        return opcion;
    }

    public byte randomRPSLS() {
        return (byte) (random.nextInt(5) + 1);
    }

    public String getText(byte val) {
        if (val == 1) return "ROCK";
        if (val == 2) return "PAPER";
        if (val == 3) return "SCISSORS";
        if (val == 4) return "LIZARD";
        return "SPOCK";
    }

    public String winner(byte player, byte computer) {
        if (player < 1 || player > 5 || computer < 1 || computer > 5) {
            return "error";
        }

        if (player == computer) {
            return "draw";
        }

        boolean ganaJugador = false;

        if (player == 1 && (computer == 3 || computer == 4)) ganaJugador = true;
        if (player == 2 && (computer == 1 || computer == 5)) ganaJugador = true;
        if (player == 3 && (computer == 2 || computer == 4)) ganaJugador = true;
        if (player == 4 && (computer == 2 || computer == 5)) ganaJugador = true;
        if (player == 5 && (computer == 1 || computer == 3)) ganaJugador = true;

        if (ganaJugador) {
            return "player";
        } else {
            return "computer";
        }
    }

    public boolean menuPlayAgain() {
        byte opcion;

        System.out.println("DO YOU WANT TO PLAY AGAIN? (1.YES, 2.NO):");
        opcion = scanner.nextByte();

        while (opcion != 1 && opcion != 2) {
            System.out.println("ERROR. DO YOU WANT TO PLAY AGAIN? (1.YES, 2.NO):");
            opcion = scanner.nextByte();
        }

        return opcion == 1;
    }

    public void play(int rand) {
        byte jugador = menuOption();
        byte ordenador = (byte) rand;

        System.out.println("Player: " + getText(jugador));
        System.out.println("Computer: " + getText(ordenador));

        String resultado = winner(jugador, ordenador);
        System.out.println("The winner is : " + resultado);

        if (resultado.equals("player")) {
            pointsPlayer++;
        } else if (resultado.equals("computer")) {
            pointsComputer++;
        }

        System.out.println("Points player: " + pointsPlayer);
        System.out.println("Points Computer: " + pointsComputer);
    }

    public static void main(String args) {
        RPSLSGame juego = new RPSLSGame();

        System.out.println(juego.init());

        boolean seguir = true;

        while (seguir) {
            byte ordenador = juego.randomRPSLS();
            juego.play(ordenador);
            seguir = juego.menuPlayAgain();
        }
    }
}
