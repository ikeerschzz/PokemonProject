package testsJUnit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import clasesJuego.*;

class TestsCombate {

	// Comprobar que un combate es creado correctamente
	
	@Test
	void crearCombate() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    assertEquals(entrenador1, combate.getEntrenador1());
	    assertEquals(entrenador2, combate.getEntrenador2());
	    assertEquals(1, combate.getTurnoActual());
	    assertNull(combate.getGanador());
	    
	}
	
	
	// Comprobar el multipliacador de daño de un ataque supereficaz
	
	@Test
	void multiplicadorSupereficaz() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    assertEquals(2.0, combate.multiDanioPorTipos(Tipo.FUEGO, Tipo.PLANTA));
	    
	}
	
	
	// Comprobar el multiplicador de daño de un ataque poco eficaz
	
	@Test
	void multiplicadorPocoEficaz() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    assertEquals(0.5, combate.multiDanioPorTipos(Tipo.FUEGO, Tipo.AGUA));
	    
	}
	
	
	// Comprobar el multiplicador de daño de un ataque sin efecto
	
	@Test
	void multiplicadorNormalFantasma() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    assertEquals(0.0, combate.multiDanioPorTipos(Tipo.NORMAL, Tipo.FANTASMA));
	    
	}
	
	
	// Comprobar que un ataque causa daño
	
	@Test
	void calcularDanioNormal() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    Pokemon pokemonDefensor = new Pokemon("Venusaur", Tipo.PLANTA, 100, 100, 10, Estado.ACTIVO);
	
	    Movimiento movimientoAtaque = new Movimiento("Lanzallamas", Tipo.FUEGO, 50);
	
	    int daño = combate.calcularDanioTurno(movimientoAtaque, pokemonDefensor);
	
	    assertTrue(daño > 0);
	    
	}
	
	
	// Comprbar que un ataque causa un mínimo de 1 de daño
	
	@Test
	void calcularDanioMinimoUno() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    Pokemon pokemonDefensor = new Pokemon("Snorlax", Tipo.NORMAL, 100, 100, 500, Estado.ACTIVO);
	
	    Movimiento movimientoAtaque = new Movimiento( "Placaje", Tipo.NORMAL, 1);
	
	    assertEquals(1, combate.calcularDanioTurno(movimientoAtaque, pokemonDefensor));
	    
	}
	
	
	// Comprobar que se analiza correctamente que un pokemon está debilitado
	
	@Test
	void detectarPokemonDebilitado() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	    
	    Pokemon pokemon = new Pokemon("Gengar", Tipo.FANTASMA, 100, 0, 10, Estado.DEBILITADO);
	
	    assertTrue(combate.detectarDebilitado(pokemon));
	    
	}
	
	
	// Comprobar que se analiza correctamente que un pokemon no está debilitado
	
	@Test
	void detectarPokemonNoDebilitado() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	    
	    Pokemon pokemon = new Pokemon("Gengar", Tipo.FANTASMA, 100, 100, 10, Estado.ACTIVO);
	
	    assertFalse(combate.detectarDebilitado(pokemon));
	    
	}
	
	
	// Comprobar que el combate debe finalizar cuando no haya pokemons disponibles
	
	@Test
	void detectarFinalCombate() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    entrenador1.agregarPokemon(new Pokemon("Lycanroc", Tipo.ROCA, 100, 0, 10, Estado.DEBILITADO));
	    entrenador2.agregarPokemon(new Pokemon("Regice", Tipo.HIELO, 100, 0, 10, Estado.DEBILITADO));
	
	    assertTrue(combate.detectarFinalCombate(entrenador1));
	    
	}
	
	
	// Comprobar que el combate no puede finalizar si ambos entrenadores tienen pokemons activos
	
	@Test
	void detectarCombateNoFinalizado() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    entrenador1.agregarPokemon(new Pokemon("Arceus", Tipo.NORMAL, 100, 100, 10, Estado.ACTIVO));
	    entrenador2.agregarPokemon(new Pokemon("Gengar", Tipo.FANTASMA, 100, 100, 10, Estado.ACTIVO));
	
	    assertFalse(combate.detectarFinalCombate(entrenador1));
	    
	}
	
	
	// Comprobar que ha ganado el entrenador Nº1
	
	@Test
	void determinarGanadorEntrenador1() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	    
	    entrenador1.agregarPokemon(new Pokemon("Charizard", Tipo.FUEGO, 100, 100, 100, Estado.ACTIVO));
	    entrenador2.agregarPokemon(new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 0, 10, Estado.DEBILITADO));
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    combate.determinarGanador();
	
	    assertEquals("Iker", combate.getGanador());
	    
	}
	
	
	// Comprobar que ha ganado el entrenador Nº2
	
	@Test
	void determinarGanadorEntrenador2() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    entrenador1.agregarPokemon(new Pokemon("Charizard", Tipo.FUEGO, 100, 0, 10, Estado.DEBILITADO));
	    entrenador2.agregarPokemon(new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 0, 10, Estado.ACTIVO));
	    
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    combate.determinarGanador();
	
	    assertEquals("Adri", combate.getGanador());
	    
	}
	
	
	// Comprobar que no puede haber un ganador
	
	@Test
	void noDeterminarGanador() {
	
	    Entrenador entrenador1 = new Entrenador("Iker", 'A');
	    Entrenador entrenador2 = new Entrenador("Adri", 'Z');
	
	    entrenador1.agregarPokemon(new Pokemon("Charizard", Tipo.NORMAL, 100, 100, 10, Estado.ACTIVO));
	    entrenador2.agregarPokemon(new Pokemon("Pikachu", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO));
	
	    Combate combate = new Combate(entrenador1, entrenador2);
	
	    combate.determinarGanador();
	
	    assertNull(combate.getGanador());
	    
	}

}
