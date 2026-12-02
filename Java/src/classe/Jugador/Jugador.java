package classe.Jugador;

import java.util.Scanner;

public class Jugador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nom jugador?");
        String nom = sc.nextLine();

        System.out.println("Dorssal?");
        int dorsal = sc.nextInt();

        Jugador jugador1 = new Jugador();
        jugador1.fixaJugador(nom, dorsal);

        //mostraJugador(nom, dorsal);

        //Cerar instancia
        Jugador conferenciaJugador = new Jugador();
        conferenciaJugador.fixaJugador("Michael Jordan", 23);
    }


    public void fixaJugador(String nom, int dorsal){
        System.out.println("Jugador: " + nom + " " + dorsal);
    }
    
    /*
    public static  void mostraJugador(String nom, int dorsal){
        System.out.println("Jugador: " + nom + dorsal);
    }
    */

}
