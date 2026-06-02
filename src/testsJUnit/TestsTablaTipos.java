package testsJUnit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import clasesJuego.*;


class TablaTiposTest {

	// Comprobar efectividad entre fuego y planta (x2.0)
	
	@Test
	void fuegoContraPlanta() {
		
	    assertEquals(2.0, TablaTipos.getMultiplicador(Tipo.FUEGO, Tipo.PLANTA));
	    
	}
	
	
	// Comprobar efectividad entre agua y fuego (x2.0)
	
	@Test
	void aguaContraFuego() {
	
	    assertEquals(2.0, TablaTipos.getMultiplicador(Tipo.AGUA, Tipo.FUEGO));
	    
	}
	
	
	// Comprobar efectividad entre lucha y normal (x2.0)
	
	@Test
	void luchaContraNormal() {
	
	    assertEquals(2.0, TablaTipos.getMultiplicador(Tipo.LUCHA,Tipo.NORMAL));
	    
	}
	
	
	// Comprobar efectividad entre fuego y agua (x0.5)
	
	@Test
	void fuegoContraAgua() {
	
	    assertEquals(0.5, TablaTipos.getMultiplicador(Tipo.FUEGO, Tipo.AGUA));
	    
	}
	
	
	// Comprobar efectividad entre planta y fuego (x0.5)
	
	@Test
	void plantaContraFuego() {
	
	    assertEquals(
	            0.5,
	            TablaTipos.getMultiplicador(
	                    Tipo.PLANTA,
	                    Tipo.FUEGO));
	}
	
	
	// Comprobar efectividad entre normal y fantasma (x0.0)
	
	@Test
	void normalContraFantasma() {
	
	    assertEquals(
	            0.0,
	            TablaTipos.getMultiplicador(
	                    Tipo.NORMAL,
	                    Tipo.FANTASMA));
	}
	
	
	// Comprobar efectividad entre eléctrico y tierra (x0.0)
	
	@Test
	void electricoContraTierra() {
	
	    assertEquals(
	            0.0,
	            TablaTipos.getMultiplicador(
	                    Tipo.ELÉCTRICO,
	                    Tipo.TIERRA));
	}
	
	
	// Comprobar efectividad entre dragon y hada (x0.0)
	
	@Test
	void dragonContraHada() {
	
	    assertEquals(
	            0.0,
	            TablaTipos.getMultiplicador(
	                    Tipo.DRAGÓN,
	                    Tipo.HADA));
	}
	
	
	// Comprobar efectividad neutra (x1.0)
	
	@Test
	void relacionNeutra() {
	
	    assertEquals(1.0, TablaTipos.getMultiplicador(Tipo.FUEGO, Tipo.ELÉCTRICO));
	}
	

}
