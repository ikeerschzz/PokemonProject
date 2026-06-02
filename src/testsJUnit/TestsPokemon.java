package testsJUnit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import clasesJuego.*;

class TestsPokemon {

	// Validacion con la creacion de un pokemon
	
	@Test
	void crearPokemonValido() {

	    Pokemon pokemon = new Pokemon("Lucario", Tipo.LUCHA, 100, 100, 50, Estado.ACTIVO);

	    assertEquals("Lucario", pokemon.getNombre());
	    assertEquals(Tipo.LUCHA, pokemon.getTipo());
	    assertEquals(100, pokemon.getVidaMaxima());
	    assertEquals(100, pokemon.getVidaActual());
	    assertEquals(50, pokemon.getDefensa());
	    assertEquals(Estado.ACTIVO, pokemon.getEstado());
	    
	}

	// Validacion de la copia de un pokemon (Recordar que hice un constructor de copia para que dos pokemons iguales no tuvieran los mismos movimientos)
	
	@Test
    void constructorCopia() {

        Pokemon original = new Pokemon("Pikachu", Tipo.ELÉCTRICO, 100, 100, 10, Estado.ACTIVO);

        Pokemon copia = new Pokemon(original);

        assertEquals(original.getNombre(), copia.getNombre());
        assertEquals(original.getTipo(), copia.getTipo());
        assertEquals(original.getVidaMaxima(), copia.getVidaMaxima());
        assertEquals(original.getVidaActual(), copia.getVidaActual());
        assertEquals(original.getDefensa(), copia.getDefensa());
        assertEquals(original.getEstado(), copia.getEstado());
        
    }
	
	
	// Validacion de que un movimiento se añade correctamente al set de movimientos de un pokemon	

    @Test
    void agregarMovimiento() {

        Pokemon pokemon = new Pokemon("Charizard", Tipo.FUEGO, 100, 100, 15, Estado.ACTIVO);

        Movimiento movimiento = new Movimiento("Lanzallamas", Tipo.FUEGO, 90);

        pokemon.agregarMovimiento(movimiento);

        assertEquals(1, pokemon.getMovimientos().size());
        
    }
    
    
    // Validacion de que un pokemon no puede tener más de 4 movimientos

    @Test
    void noAgregarMasDeCuatroMovimientos() {

        Pokemon pokemon = new Pokemon("Blastoise", Tipo.AGUA, 100, 100, 20, Estado.ACTIVO);

        for (int i = 0; i < 5; i++) {
            pokemon.agregarMovimiento(new Movimiento("Escaldar" + i, Tipo.AGUA, 90));
        }

        assertEquals(4, pokemon.getMovimientos().size());
        
    }

    
    // Validacion de que la vida se añade correctamente a la vida actual
    
    @Test
    void curarVida() {

        Pokemon pokemon = new Pokemon("Venusaur",  Tipo.PLANTA, 100, 50, 10, Estado.ACTIVO);

        pokemon.curarVida(pokemon, 20);

        assertEquals(70, pokemon.getVidaActual());
        
    }
    
    
    // Validacion de que la vida actual no puede superar la vida máxima del pokemon

    @Test
    void curarVidaSinSuperarVidaMaxima() {

        Pokemon pokemon = new Pokemon("Venusaur", Tipo.PLANTA, 100, 90, 10, Estado.ACTIVO);

        pokemon.curarVida(pokemon, 50);

        assertEquals(100, pokemon.getVidaActual());
        
    }
    
    
    // Validar si un pokemon está debilitado

    @Test
    void comprobarSiEstaDebilitado() {

        Pokemon pokemon = new Pokemon("Gengar", Tipo.FANTASMA, 100, 0, 10, Estado.DEBILITADO);
        assertTrue(pokemon.comprobarSiEstaDebilitado());
        
    }
    
    
    // Validar si un pokemon sigue vivo

    @Test
    void comprobarSiNoEstaDebilitado() {

        Pokemon pokemon = new Pokemon("Gengar", Tipo.FANTASMA, 100, 100, 10, Estado.ACTIVO);
        assertFalse(pokemon.comprobarSiEstaDebilitado());
        
    }
    
    
    // Validación que podemos retornar el estado de un pokemon a Activo y a su vida máxima

    @Test
    void reiniciarEstadoActivo() {

        Pokemon pokemon = new Pokemon("Dragonite", Tipo.DRAGÓN, 150, 0, 20, Estado.DEBILITADO);

        pokemon.reiniciarEstadoActivo(pokemon);

        assertEquals(Estado.ACTIVO, pokemon.getEstado());
        assertEquals(150, pokemon.getVidaActual());
        
    }

    
    // Validacion de que un pokemon recibe daño correctamente sin debilitarse
    
    @Test
    void recibirDanioNormal() {

        Entrenador entrenador1 = new Entrenador("Iker", 'A');
        Entrenador entrenador2 = new Entrenador("Adri", 'Z');

        Combate combate = new Combate(entrenador1, entrenador2);

        Pokemon defensor = new Pokemon("Venusaur", Tipo.PLANTA, 100, 100, 10, Estado.ACTIVO);

        Movimiento movimientoAtaque = new Movimiento("Lanzallamas", Tipo.FUEGO, 50);

        defensor.recibirDano(movimientoAtaque, combate);

        assertTrue(defensor.getVidaActual() < 100);
        
    }

    
    // Validación de que un pokemon recibe daño, se debilita y su vida no baja de 0
    
    @Test
    void recibirDanioYDebilitarPokemon() {

        Entrenador entrenador1 = new Entrenador("Iker", 'A');
        Entrenador entrenador2 = new Entrenador("Adri", 'Z');

        Combate combate = new Combate(entrenador1, entrenador2);
        
        Pokemon pokemonDefensor = new Pokemon("Scolipede", Tipo.PLANTA, 20, 20, 1, Estado.ACTIVO);

        Movimiento movimientoAtaque = new Movimiento("Lanzallamas", Tipo.FUEGO, 100);

        pokemonDefensor.recibirDano(movimientoAtaque, combate);

        assertEquals(0, pokemonDefensor.getVidaActual());
        assertEquals(Estado.DEBILITADO, pokemonDefensor.getEstado());
        
    }
	
	
}
	
