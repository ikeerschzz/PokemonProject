package clasesJuego;

public class Combate {

    private String entrenador1;
    private String entrenador2;
    private int turnoActual; // 1 o 2
    private String ganador;

    // Constructor de la clase Combate.java
    
    public Combate(String entrenador1, String entrenador2) {
        this.entrenador1 = entrenador1;
        this.entrenador2 = entrenador2;
        this.turnoActual = 1; // Comienza atacando el jugador 1
        this.ganador = null;
    }
    
    
    public void realizarTurnoAtaque(Pokemon pokemon) {
    	
    	if(pokemon.getEstado() == Estado.DEBILITADO) {
    		System.out.println("Este pokemon está debilitado");
    	}
    	
    }
    
    // Calcula el daño teniendo en cuenta la compatibilidad de tipos
    
    public int calcularDanioTurno (Movimiento movimiento, Pokemon pokemonRecibe) {
    	
    	int potenciaAtaque = movimiento.getPotencia();
    	int defensaPokemon = pokemonRecibe.getDefensa();
    	int multiplicadorDanio = (int) multiDanioPorTipos(movimiento.getTipo(), pokemonRecibe.getTipo());
    	
    	int danioCausado = (potenciaAtaque*multiplicadorDanio) - (defensaPokemon/2);
    	
    	if (danioCausado <= 0)
    		danioCausado = 1;
    	
    	return danioCausado;
    }
    
    
    public boolean detectarDebilitado(Pokemon pokemon) {
    	
    	if (pokemon.getVidaActual() == 0) {
    		return true;
    	} else {
    		return false;
    	}
    	
    }
    
    public double multiDanioPorTipos(Tipo movimiento, Tipo pokemonRecibe) {
    	
    	double multiplicadorDaño = TablaTipos.getMultiplicador(movimiento, pokemonRecibe);
    	return multiplicadorDaño;
    }
    
    

    // Getters y setters de la información de Combate
    
    public String getEntrenador1() {
    	return entrenador1;
    	}
    
    public void setEntrenador1(String entrenador1) {
    	this.entrenador1 = entrenador1;
    	}

    public String getEntrenador2() {
    	return entrenador2;
    	}
    
    public void setEntrenador2(String entrenador2) {
    	this.entrenador2 = entrenador2;
    	}

    public int getTurnoActual() {
    	return turnoActual;
    	}
    
    public void setTurnoActual(int turnoActual) {
    	this.turnoActual = turnoActual;
    	}

    public String getGanador() {
    	return ganador;
    	}
    
    public void setGanador(String ganador) {
    	this.ganador = ganador;
    	}
}
