package main;

import java.util.Scanner;

import clasesJuego.Entrenador;

public class Main {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);	
	
		// Creación de los entrenadores preguntando por su nombre
		
		System.out.print("Bienvenido Entrenador! Es hora de que aprendas algo sobre pokemon!"
				+ "\n"
				+ "Aunque primero me gustaría saber tu nombre: ");
		String nombreUsu1 = input.nextLine();
		
		System.out.println("Encantado de conocerte " + nombreUsu1 + "!");
		System.out.println("Ahora quiero que me presentes a tu rival, ¿como se llama? ");
		String nombreUsu2 = input.nextLine();
		
		System.out.println(nombreUsu1 + ", " + nombreUsu2 + ", bienvenidos a este maravilloso mundo. A continuación os dejaré"
				+ " elegir vuestros pokemon para que aprendais a combatir y subáis de rango en la liga Pokémon.");
		
		
		
		Entrenador entrenador1 = new Entrenador(nombreUsu1, 'Z');
		Entrenador entrenador2 = new Entrenador(nombreUsu2, 'Z');
		
		// -----
		
		
		
		
		
	}

}
