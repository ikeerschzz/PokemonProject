package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import clasesJuego.Combate;
import clasesJuego.Entrenador;
import clasesJuego.Estado;
import clasesJuego.Movimiento;
import clasesJuego.Pokemon;
import clasesJuego.Tipo;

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
		
		
		//Cada uno de los Pokemon disponibles con su información
		
		Pokemon raichu = new Pokemon("Raichu", Tipo.ELÉCTRICO , 261, 261, 146, Estado.ACTIVO);
	    Pokemon megaCharizardX = new Pokemon("Mega Charizard X", Tipo.FUEGO , 297, 297, 258, Estado.ACTIVO);
	    Pokemon megaVenusaur = new Pokemon("Mega Venusaur", Tipo.PLANTA , 301, 301, 282, Estado.ACTIVO);
	    Pokemon megaBlastoise = new Pokemon("Mega Blastoise", Tipo.AGUA , 299, 299, 276, Estado.ACTIVO);
	    Pokemon arceus = new Pokemon("Arceus", Tipo.NORMAL , 381, 381, 276, Estado.ACTIVO);
	    Pokemon megaGarchomp = new Pokemon("Mega Garchomp", Tipo.DRAGÓN , 357, 357, 266, Estado.ACTIVO);
	    Pokemon scolipede = new Pokemon("Scolipede", Tipo.BICHO , 261, 261, 214, Estado.ACTIVO);
	    Pokemon megaGengar = new Pokemon("Mega Gengar", Tipo.FANTASMA , 261, 261, 196, Estado.ACTIVO);
	    Pokemon clefable = new Pokemon("Clefable", Tipo.HADA , 331, 331, 182, Estado.ACTIVO);
	    Pokemon crobat = new Pokemon("Crobat", Tipo.VENENO , 311, 311, 196, Estado.ACTIVO);
	    Pokemon zoroark = new Pokemon("Zoroark", Tipo.SINIESTRO , 261, 261, 156, Estado.ACTIVO);
	    Pokemon megaMewtwoX = new Pokemon("Mega Mewtwo X", Tipo.PSÍQUICO , 353, 353, 236, Estado.ACTIVO);
	    Pokemon megaMetagross = new Pokemon("Mega Metagross", Tipo.ACERO , 301, 301, 336, Estado.ACTIVO);
	    Pokemon megaLucario = new Pokemon("Mega Lucario", Tipo.LUCHA , 281, 281, 212, Estado.ACTIVO);
	    Pokemon megaGlalie = new Pokemon("Mega Glalie", Tipo.HIELO , 301, 301, 196, Estado.ACTIVO);
	    Pokemon lycanroc = new Pokemon("Lycanroc", Tipo.ROCA , 291, 291, 166, Estado.ACTIVO);
	    Pokemon megaStaraptor = new Pokemon("Mega Staraptor", Tipo.VOLADOR , 311, 311, 176, Estado.ACTIVO);
	    Pokemon primalGroudon = new Pokemon("Groudon Primigenio", Tipo.TIERRA , 341, 341, 356, Estado.ACTIVO);
		
	    // Creación de la lista de pokemons
		
		List<Pokemon> listaPokemon = new ArrayList<Pokemon>();
		listaPokemon.add(raichu);
		listaPokemon.add(megaCharizardX);
		listaPokemon.add(megaVenusaur);
		listaPokemon.add(megaBlastoise);
		listaPokemon.add(arceus);
		listaPokemon.add(megaGarchomp);
		listaPokemon.add(scolipede);
		listaPokemon.add(megaGengar);
		listaPokemon.add(clefable);
		listaPokemon.add(crobat);
		listaPokemon.add(zoroark);
		listaPokemon.add(megaMewtwoX);
		listaPokemon.add(megaMetagross);
		listaPokemon.add(megaLucario);
		listaPokemon.add(megaGlalie);
		listaPokemon.add(lycanroc);
		listaPokemon.add(megaStaraptor);
		listaPokemon.add(primalGroudon);
		
		
	    // Lista de movimientos
	    
	    Movimiento DobleFilo = new Movimiento("Doble Filo", Tipo.NORMAL, 120);
	    Movimiento Lanzallamas = new Movimiento("Lanzallamas", Tipo.FUEGO, 90);
	    Movimiento Escaldar = new Movimiento("Escaldar", Tipo.AGUA, 80);
	    Movimiento Energibola = new Movimiento("Energibola", Tipo.PLANTA, 90);
	    Movimiento PicoTaladro = new Movimiento("Pico Taladro", Tipo.VOLADOR, 90);
	    Movimiento BombaLodo = new Movimiento("Bomba Lodo", Tipo.VENENO, 90);
	    Movimiento Terremoto = new Movimiento("Terremoto", Tipo.TIERRA, 100);
	    Movimiento PulsoUmbrio = new Movimiento("Pulso Umbrío", Tipo.SINIESTRO, 90);
	    Movimiento JoyaDeLuz = new Movimiento("Joya de Luz", Tipo.ROCA, 80);
	    Movimiento Psíquico = new Movimiento("Psíquico", Tipo.PSÍQUICO, 90);
	    Movimiento TajoCruzado = new Movimiento("Tajo Cruzado", Tipo.LUCHA, 100);
	    Movimiento RayoHielo = new Movimiento("Rayo Hielo", Tipo.HIELO, 90);
	    Movimiento Carantoña = new Movimiento("Carantoña", Tipo.HADA, 90);
	    Movimiento BolaSombra = new Movimiento("Bola Sombra", Tipo.FANTASMA, 80);
	    Movimiento Trueno = new Movimiento("Trueno", Tipo.ELÉCTRICO, 110);
	    Movimiento GarraDragón = new Movimiento("Garra Dragón", Tipo.DRAGÓN, 80);
	    Movimiento AlAtaque = new Movimiento("Al Ataque", Tipo.BICHO, 90);
	    Movimiento Cabezahierro = new Movimiento("Cabeza de Hierro", Tipo.ACERO, 80);
		
	    
	 // Creación de la lista de pokemons
	    
	    List<Movimiento> listaMovimientos = new ArrayList<Movimiento>();
	    
	    listaMovimientos.add(DobleFilo);
	    listaMovimientos.add(Lanzallamas);
	    listaMovimientos.add(Escaldar);
	    listaMovimientos.add(Energibola);
	    listaMovimientos.add(PicoTaladro);
	    listaMovimientos.add(BombaLodo);
	    listaMovimientos.add(Terremoto);
	    listaMovimientos.add(PulsoUmbrio);
	    listaMovimientos.add(JoyaDeLuz);
	    listaMovimientos.add(Psíquico);
	    listaMovimientos.add(TajoCruzado);
	    listaMovimientos.add(RayoHielo);
	    listaMovimientos.add(Carantoña);
	    listaMovimientos.add(BolaSombra);
	    listaMovimientos.add(Trueno);
	    listaMovimientos.add(GarraDragón);
	    listaMovimientos.add(AlAtaque);
	    listaMovimientos.add(Cabezahierro);
	    
		// -----
		
		while (true) {
		
			int opcion = -1;
			
			do {
				
				for(Pokemon p : entrenador1.getEquipo()) {
					p.reiniciarEstadoActivo(p);
				}
				
				for(Pokemon p : entrenador2.getEquipo()) {
					p.reiniciarEstadoActivo(p);
				}
				
				System.out.println("--- MENU ---");
				System.out.println("0 - Comenzar combate");
				System.out.println("1 - Añadir pokemon a un equipo");
				System.out.println("2 - Eliminar pokemon de un equipo");
				System.out.println("3 - Mostrar información");
				
				opcion = input.nextInt();
				
				
				switch (opcion) {
				
				case 0:
					
					if(entrenador1.getEquipo().isEmpty() || entrenador2.getEquipo().isEmpty()) {
						
						opcion = -1;
						System.out.println("Al menos uno de los dos equipos no dispone de ningún pokemon");
						
					}
					
					else {
						
						System.out.println("Comencemos el combate!");
						System.out.println("Equipo de " + nombreUsu1 + ":");
						System.out.println(entrenador1.getEquipo());
						System.out.println();
						System.out.println("Equipo de " + nombreUsu2 + ":");
						System.out.println(entrenador2.getEquipo());
						
						Combate combate = new Combate(entrenador1, entrenador2);
						
						while (true) {
							
							if(combate.getTurnoActual() == 1) {
									
									realizarTurnoAtaque(entrenador1, entrenador2, input, combate);
									
									
									if (combate.detectarFinalCombate(entrenador2)) {
										
										break;
										
									}
									
									System.out.println("Siguiente turno! Es el turno de " + nombreUsu2);
									combate.setTurnoActual(2);
								
							}
							
							else if (combate.getTurnoActual() == 2){
								
						    	
						    		realizarTurnoAtaque(entrenador2, entrenador1, input, combate);
									
									
									if (combate.detectarFinalCombate(entrenador1)) {
										
										break;
										
									}
									
									System.out.println("Siguiente turno! Es el turno de " + nombreUsu1);
									combate.setTurnoActual(1);

								
							}
							
						}
						
						combate.determinarGanador();
						
						
					}
					
					break;
					
				case 1:
					
					// Eleccion de entrenador
					
					System.out.println("A qué entrenador quieres añadirle un pokemon? A " + nombreUsu1 + " o a " + nombreUsu2 + "? (1 o 2)");
					int añadirPokemon = input.nextInt();
					
					if (añadirPokemon == 1) {
						System.out.println("Pokemons disponibles: ");
						for (int i = 1; i < listaPokemon.size()+1; i++) {
							System.out.println(i + "- " +listaPokemon.get(i-1).getNombre());
						}
						
						// Elección de pokemon
						
						System.out.println("¿Qué pokemon quieres añadir a tu equipo? (1-18)");
						int eleccion = input.nextInt();
						input.nextLine();
						entrenador1.agregarPokemon(listaPokemon.get(eleccion-1));
						
						// Añadir movimientos
						
						List<Movimiento> aux = new ArrayList<Movimiento>(listaMovimientos);
						for(int i = 0; i < 4; i++) {
							int random = (int)(Math.random() * aux.size());;
							entrenador1.getEquipo().getLast().agregarMovimiento(aux.get(random));
							aux.remove(aux.get(random));
						}
						
						
						/* do {
							int random = (int) Math.random()*(listaMovimientos.size()-1);
							if (!entrenador1.devolverUltimoPokemon().getMovimientos().contains(listaMovimientos.get(random))) {
								entrenador1.devolverUltimoPokemon().agregarMovimiento(listaMovimientos.get(random));
							}
						} while (listaMovimientos.size() <= 4); */
						
						System.out.println(entrenador1.devolverUltimoPokemon().getNombre() + " añadido al equipo de " + nombreUsu1 + ". Se le han asignado movimientos aleatorios");
					}
					
					else if (añadirPokemon == 2) {
						
						System.out.println("Pokemons disponibles: ");
						for (int i = 1; i < listaPokemon.size()+1; i++) {
							System.out.println(i + "- " +listaPokemon.get(i-1).getNombre());
						}
						
						// Elección de pokemon
						
						System.out.println("¿Qué pokemon quieres añadir a tu equipo? (1-18)");
						int eleccion = input.nextInt();
						entrenador2.agregarPokemon(listaPokemon.get(eleccion-1));
						
						// Añadir movimientos
						
						
						List<Movimiento> aux = new ArrayList<Movimiento>(listaMovimientos);
						for(int i = 0; i < 4; i++) {
							int random = (int)(Math.random() * aux.size());
							entrenador2.getEquipo().getLast().agregarMovimiento(aux.get(random));
							aux.remove(aux.get(random));
						}
						
						
						/* while (listaMovimientos.size() <= 4) {
							int random = (int) Math.random()*(listaMovimientos.size()-1);
							if (!entrenador2.devolverUltimoPokemon().getMovimientos().contains(listaMovimientos.get(random))) {
								entrenador2.devolverUltimoPokemon().agregarMovimiento(listaMovimientos.get(random));
							}
						} */
						
						System.out.println(listaPokemon.get(eleccion-1).getNombre() + " añadido al equipo de " + nombreUsu2 + ". Se le han asignado movimientos aleatorios");
					}
					
					else {
						System.out.println("Nº de entrenador no válido");
					}
					
					break;
					
				case 2:
					
					
					// Eleccion de entrenador
					
					System.out.println("A qué entrenador quieres quitarle un pokemon? A " + nombreUsu1 + " o a " + nombreUsu2 + "? (1 o 2)");
					int eliminarPokemon = input.nextInt();
					
					if (eliminarPokemon == 1 && !entrenador1.getEquipo().isEmpty()) {
						
						System.out.println("Pokemons de " + nombreUsu1 + ":");
						for (int i = 1; i < entrenador1.getEquipo().size() + 1; i++) {
							System.out.println(i + "- " + entrenador1.getEquipo().get(i-1).getNombre());
						}
						
						// Elección de pokemon
						
						System.out.println("¿Qué pokemon quieres eliminar del equipo de " + nombreUsu1 + "? (1-" + entrenador1.getEquipo().size() + ")");
						int eleccion = input.nextInt();
						System.out.println(entrenador1.getEquipo().get(eleccion-1).getNombre() + " eliminado del equipo de " + nombreUsu1);
						entrenador1.getEquipo().remove(eleccion-1);
						

					}
					
					
					else if (eliminarPokemon == 2 && !entrenador2.getEquipo().isEmpty()) {
						
						System.out.println("Pokemons de " + nombreUsu2 + ":");
						for (int i = 1; i < entrenador2.getEquipo().size() + 1; i++) {
							System.out.println(i + "- " + entrenador2.getEquipo().get(i-1).getNombre());
						}
						
						// Elección de pokemon
						
						System.out.println("¿Qué pokemon quieres eliminar del equipo de " + nombreUsu2 + "? (1-" + entrenador2.getEquipo().size() + ")");
						int eleccion = input.nextInt();
						System.out.println(entrenador2.getEquipo().get(eleccion-1).getNombre() + " eliminado del equipo de " + nombreUsu2);
						entrenador2.getEquipo().remove(eleccion-1);
						
					}
					
					else {
						System.out.println("Error: O has seleccionado una opción inválida o el equipo estaba vacío");
					}
					
					break;
					
				case 3:
					
					System.out.println("De qué entrenador quieres ver su información? " + nombreUsu1 + " o " + nombreUsu2 + "? (1 o 2)");
					int verInfo = input.nextInt();
					
					if (verInfo == 1) {
						System.out.println("Información de " + nombreUsu1);
						System.out.println(entrenador1);
					}
					
					else if(verInfo == 2) {
						System.out.println("Información de " + nombreUsu2);
						System.out.println(entrenador2);
					}
					
					else {
						System.out.println("Número de entrenador no válido");
					}
					
				}
				
			} while (opcion != 0);
		
		}
		
	}
	
	public static void realizarTurnoAtaque(Entrenador entrenadorAtaca, Entrenador entrenadorRecibe, Scanner input, Combate combate) {
    	
    	if (entrenadorAtaca.getPokemonActivo().getEstado() == Estado.DEBILITADO) {
    		System.out.println("Este pokemon está debilitado, debes cambiar a otro");
    		System.out.println("Pokemons disponibles: ");
    		System.out.println(entrenadorAtaca.getEquipo());
    		System.out.println("¿Que pokemon deseas sacar a combatir? ");
    		int eleccion = input.nextInt();
    		
    		entrenadorAtaca.setPokemonActivo(entrenadorAtaca.getEquipo().get(eleccion-1));
    		System.out.println(entrenadorAtaca.getEquipo().get(eleccion-1) + "! A combatir!");
    	}
    	

    	System.out.println("MENÚ DE TURNO");
    	System.out.println("1) - Atacar");
    	System.out.println("2) - Cambiar Pokemon");
    	System.out.println("3) - Curar vida");
    	
    	int opcion = input.nextInt();
    	
    	switch (opcion) {
			
    	
    		case 1:
    			
    			if (entrenadorAtaca.getPokemonActivo().getEstado() != Estado.DEBILITADO) {
    				
    				System.out.println("Movimientos de " + entrenadorAtaca.getPokemonActivo().getNombre() + ":");
        	    	System.out.println(entrenadorAtaca.getPokemonActivo().getMovimientos());
        	    	System.out.println("¿Qué movimiento deseas utilizar contra el " + entrenadorRecibe.getPokemonActivo().getNombre() + " enemigo? (1 - 4)");
        	    	int eleccion = input.nextInt();
        	    	Movimiento movimientoAtaque = entrenadorAtaca.getPokemonActivo().getMovimientos().get(eleccion-1);
        	    	entrenadorRecibe.getPokemonActivo().recibirDano(movimientoAtaque, combate);
        	    	break;
        	    	
    			} else {
    				
    				System.out.println("El pokemon está debilitado, debes cambiar.");
    				break;
    				
    			}
    	    	
    			
    		case 2:
    			
    			System.out.println("Tu equipo: ");
    			System.out.println(entrenadorAtaca.getEquipo());
    			System.out.println("¿A qué pokemon quieres cambiar? (1 - " + entrenadorAtaca.getEquipo().size() + ")");
    			int pokemonCambio = input.nextInt();
    			
    			Pokemon pokemonChange = entrenadorAtaca.getEquipo().get(pokemonCambio-1);
    			entrenadorAtaca.cambiarPokemon(entrenadorAtaca.getPokemonActivo(), pokemonChange);
    			break;
    			
    		case 3:
    			
    			System.out.println("¿Cuanta vida quieres curar a " + entrenadorAtaca.getPokemonActivo().getNombre() + "?");
    			int vidaCurada = input.nextInt();
    			entrenadorAtaca.getPokemonActivo().curarVida(entrenadorAtaca.getPokemonActivo(), vidaCurada);
    			break;
			
    		default:
    			
    			System.out.println("Opción no válida");
			
    	}
    	
    	
    }
		

}
