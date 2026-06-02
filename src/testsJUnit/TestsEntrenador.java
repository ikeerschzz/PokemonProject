package testsJUnit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import clasesJuego.*;

class TestsEntrenador {

	
	// Comprobar que se crea un entrenador valido
	
	@Test
	void crearEntrenadorValido() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    assertEquals("Iker", entrenador.getNombre());
	    assertEquals('A', entrenador.getRango());
	    assertTrue(entrenador.getEquipo().isEmpty());
	    assertNull(entrenador.getPokemonActivo());
	}

	
	// Comprobar que un pokemon se agrega correctamente al equipo del entrenador
	
	@Test
	void agregarPokemon() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon = new Pokemon("Zoroark", Tipo.SINIESTRO, 100, 100, 10, Estado.ACTIVO);

	    entrenador.agregarPokemon(pokemon);

	    assertEquals(1, entrenador.getEquipo().size());
	}
	
	
	// Comprobar que el pokemon que ocupa la primera posicion en el equipo es el pokemon activo al empezar el combate

	@Test
	void primerPokemonSeConvierteEnActivo() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon = new Pokemon("Kyogre", Tipo.AGUA, 100, 100, 10, Estado.ACTIVO);

	    entrenador.agregarPokemon(pokemon);

	    assertNotNull(entrenador.getPokemonActivo());
	    assertEquals("Kyogre", entrenador.getPokemonActivo().getNombre());
	}
	
	
	// Comprobar que un equipo no puede tener más de 6 pokemon

	@Test
	void noAgregarMasDeSeisPokemon() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    for (int i = 0; i < 7; i++) {

	        entrenador.agregarPokemon(new Pokemon("Pokemon Nº" + i, Tipo.NORMAL, 100, 100, 10, Estado.ACTIVO));
	    }

	    assertEquals(6, entrenador.getEquipo().size());
	}
	
	
	// Comprobar que el pokemon activo se puede cambiar por otro

	@Test
	void cambiarPokemonCorrectamente() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon1 = new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 100, 10, Estado.ACTIVO);
	    Pokemon pokemon2 = new Pokemon("Charizard", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO);

	    entrenador.agregarPokemon(pokemon1);
	    entrenador.agregarPokemon(pokemon2);

	    Pokemon pokemonActivo = entrenador.getPokemonActivo();
	    Pokemon pokemonCambio = entrenador.getEquipo().get(1);

	    entrenador.cambiarPokemon(pokemonActivo, pokemonCambio);

	    assertEquals("Charizard", entrenador.getPokemonActivo().getNombre());
	}
	
	
	// Comprobar que no se puede poner como activo un pokemon debilitado

	@Test
	void noCambiarAPokemonDebilitado() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon1 = new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 100, 10, Estado.ACTIVO);
	    Pokemon pokemon2 = new Pokemon("Charizard", Tipo.FUEGO, 100, 100, 10, Estado.DEBILITADO);


	    entrenador.agregarPokemon(pokemon1);
	    entrenador.agregarPokemon(pokemon2);

	    Pokemon pokemonActivo = entrenador.getPokemonActivo();
	    Pokemon pokemonCambio = entrenador.getEquipo().get(1);

	    entrenador.cambiarPokemon(pokemonActivo, pokemonCambio);

	    assertEquals("Pikachu", entrenador.getPokemonActivo().getNombre());
	}
	
	
	// Comprobacion de que no se intenta cambiar al pokemon activo por sí mismo

	@Test
	void noCambiarAlMismoPokemon() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon = new Pokemon("Giratina", Tipo.FANTASMA, 100, 100, 10, Estado.ACTIVO);

	    entrenador.agregarPokemon(pokemon);

	    Pokemon pokemonActivo = entrenador.getPokemonActivo();

	    entrenador.cambiarPokemon(pokemonActivo, pokemonActivo);

	    assertEquals("Giratina", entrenador.getPokemonActivo().getNombre());
	}
	
	
	// Comprobacion de que el método devuelve correctamente el pokemon que está en combate

	@Test
	void devolverPokemonActivo() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon = new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 100, 10, Estado.ACTIVO);

	    entrenador.agregarPokemon(pokemon);

	    assertEquals(entrenador.getPokemonActivo(), entrenador.devolverPokemon());
	}
	
	
	// Comprobar que el equipo del entrenador todavía tiene algún pokemon disponible para luchar

	@Test
	void comprobarEquipoConPokemonDisponibles() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon = new Pokemon("Crobat", Tipo.VENENO, 100, 100, 10, Estado.ACTIVO);

	    entrenador.agregarPokemon(pokemon);

	    assertTrue(entrenador.comprobarEquipo());
	}
	
	
	// Comprobar que el equipo de un entrenador no tiene ningún pokemon disponible para luchar

	@Test
	void comprobarEquipoSinPokemonDisponibles() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon = new Pokemon("Clefable", Tipo.HADA, 100, 0, 10, Estado.DEBILITADO);

	    entrenador.agregarPokemon(pokemon);

	    assertFalse(entrenador.comprobarEquipo());
	}
	
	
	// Comprobar el conteo de pokemons debilitados

	@Test
	void contarPokemonDebilitados() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    Pokemon pokemon1 = new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 100, 10, Estado.DEBILITADO);
	    Pokemon pokemon2 = new Pokemon("Charizard", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO);
	    Pokemon pokemon3 = new Pokemon("Mewtwo", Tipo.PSÍQUICO, 100, 100, 10, Estado.DEBILITADO);
	    
	    entrenador.agregarPokemon(pokemon1);
	    entrenador.agregarPokemon(pokemon2);
	    entrenador.agregarPokemon(pokemon3);

	    assertEquals(2, entrenador.numeroDebilitados());
	}
	
	
	// Comprobar que el entrenador sube de rango correctamente

	@Test
	void subirRango() {

	    Entrenador entrenador = new Entrenador("Iker", 'B');

	    entrenador.subirRango();

	    assertEquals('A', entrenador.getRango());
	}

	
	// Comprobar que un entrenador no puede tener un rango superior al rango A
	
	@Test
	void subirRangoDesdeA() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    entrenador.subirRango();

	    assertEquals('A', entrenador.getRango());
	}
	
	
	// Comprobar que el entrenador baja de rango correctamente

	@Test
	void bajarRango() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    entrenador.bajarRango();

	    assertEquals('B', entrenador.getRango());
	}
	
	
	// Comprobar que el entrenador no puede tener un rango inferior al rango Z

	@Test
	void bajarRangoDesdeZ() {

	    Entrenador entrenador = new Entrenador("Iker", 'Z');

	    entrenador.bajarRango();

	    assertEquals('Z', entrenador.getRango());
	}
	
	
	// Comprobar que el método devuelve correctamente el último pokemon añadido al equipo

	@Test
	void devolverUltimoPokemon() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    entrenador.agregarPokemon(new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 100, 10, Estado.ACTIVO));

	    entrenador.agregarPokemon(new Pokemon("Charizard", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO));

	    assertEquals("Charizard", entrenador.devolverUltimoPokemon().getNombre());
	}

	
	// Comprobar que el método toString() no tiene ningun valor nulo
	
	@Test
	void toStringNoEsNull() {

	    Entrenador entrenador = new Entrenador("Iker", 'A');

	    assertNotNull(entrenador.toString());
	}

}
