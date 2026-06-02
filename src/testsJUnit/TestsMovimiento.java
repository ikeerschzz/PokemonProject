package testsJUnit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import clasesJuego.*;

class TestsMovimiento {

	
	// Comprobar que el movimiento creado es válido
	
	@Test void crearMovimientoValido() {
		
		Movimiento movimiento = new Movimiento("Lanzallamas", Tipo.FUEGO, 90);
		
		assertEquals("Lanzallamas", movimiento.getNombre());
		assertEquals(Tipo.FUEGO, movimiento.getTipo());
		assertEquals(90, movimiento.getPotencia());
		
	}
	
	
	// Comprobar que se puede cambiar de nombre un movimiento
	
	@Test void cambiarNombre() {
		
		Movimiento movimiento = new Movimiento("Ascuas", Tipo.FUEGO, 40);
		movimiento.setNombre("Lanzallamas");
		
		assertEquals("Lanzallamas", movimiento.getNombre());

	}
	
	
	// Comprobar que se puede cambiar de tipo un movimiento
	
	@Test void cambiarTipo() {
		
		Movimiento movimiento = new Movimiento("Impactrueno", Tipo.NORMAL, 40);
		movimiento.setTipo(Tipo.ELÉCTRICO);
		
		assertEquals(Tipo.ELÉCTRICO, movimiento.getTipo());
		
	}
	
	// Comprobar que se puede cambiar la potencia de un movimiento
	
	@Test void cambiarPotencia() {
		
		Movimiento movimiento = new Movimiento( "Placaje", Tipo.NORMAL, 40);
		
		movimiento.setPotencia(80);
		
		assertEquals(80, movimiento.getPotencia());
		
	}
	
	
	// Comprobar que el método toString() no tiene ningún valor nulo
	
	@Test void toStringNoEsNull() {
		
		Movimiento movimiento = new Movimiento( "Lanzallamas", Tipo.FUEGO, 90);
		
		assertNotNull(movimiento.toString());
		
	}
	
	
	// Comprobar que el método toString() contiene el nombre del movimiento
	
	@Test void toStringContieneNombreMovimiento() {
		
		Movimiento movimiento = new Movimiento( "Lanzallamas", Tipo.FUEGO, 90);
		
		assertTrue(movimiento.toString().contains("Lanzallamas"));
		
	}

}
