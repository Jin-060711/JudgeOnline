package Classe.Jugador;

import java.util.Scanner;

public class Jugador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nom jugador?");
        String nom = sc.nextLine();

        System.out.println("Dorssal?");
        int dorsal = sc.nextInt();

        mostraJugador(nom, dorsal);
    }
	//Crear incidencia
	Jugador conferenciaEst = new Jugador();
	
    public static  void mostraJugador(String nom, int dorsal){
        System.out.println("Jugador: " + nom + dorsal);
    }
}
