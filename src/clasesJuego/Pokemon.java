package clasesJuego;

import java.util.ArrayList;
import java.util.List;

public class Pokemon {

    private String nombre;
    private Tipo tipo;
    private int vidaMaxima;
    private int vidaActual;
    private int defensa;
    private Estado estado;
    private ArrayList<Movimiento> movimientos;

    // Constructor de la clase Pokemon.java
    
    public Pokemon(String nombre, Tipo tipo, int vidaMaxima, int vidaActual, int defensa, Estado estado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaActual;
        this.defensa = defensa;
        this.estado = estado;
        this.movimientos = new ArrayList<>();
    }
    
    public Pokemon(Pokemon pokemonClonar) {
        this.nombre = pokemonClonar.getNombre();
        this.tipo = pokemonClonar.getTipo();
        this.vidaMaxima = pokemonClonar.getVidaMaxima();
        this.vidaActual = pokemonClonar.getVidaActual();
        this.defensa = pokemonClonar.getDefensa();
        this.estado = pokemonClonar.getEstado();
        this.movimientos = new ArrayList<>();
    }
    
    // Método para añadir movimientos a un pokemon (hasta un máximo de 4)
    
    public void agregarMovimiento(Movimiento movimiento) {
        if (movimientos.size() < 4) {
            movimientos.add(movimiento);
        }
    }
    
    // Método para reducir el daño teniendo en cuenta la compatibilidad de tipos
    // También debilita pokemons si el daño causado es mayor a la vida actual
    
    public void recibirDano(Movimiento movimiento, Combate combate) {
    	
    	int danioCausado = combate.calcularDanioTurno(movimiento, this);
    	
    	if (danioCausado == 0) {
    		System.out.println(this.getNombre() + " es inmune al movimiento " + movimiento.getNombre());	
    	}
    	
    	else if(danioCausado > this.getVidaActual()) {
    		this.setVidaActual(0);
    		System.out.println("El ataque ha causado " + danioCausado + " de daño!");
    		System.out.println(this.getNombre() + " se ha debilitado!");
    		this.setEstado(estado.DEBILITADO);
    	}
    	
    	else {
    		this.setVidaActual(this.getVidaActual() - danioCausado);
    		System.out.println("El ataque ha causado " + danioCausado + " de daño!");
    	}
    	
    }
    
    // Método para aumentar la vida la cantidad de putnos que el usuario especifíque
    
    public void curarVida(Pokemon pokemonCurado, int vida) {
    	
    	pokemonCurado.setVidaActual(pokemonCurado.getVidaActual() + vida);
    	if(pokemonCurado.getVidaActual() > pokemonCurado.getVidaMaxima()) {
    		pokemonCurado.setVidaActual(pokemonCurado.getVidaMaxima());
    	}
    	
    }
    
    public boolean comprobarSiEstaDebilitado() {
    	
    	if (getEstado() == Estado.DEBILITADO) {
    		return true;
    	} else {
    		return false;
    	}
    	
    }
    
    public void reiniciarEstadoActivo (Pokemon pokemon) {
    	pokemon.setEstado(Estado.ACTIVO);
    	pokemon.setVidaActual(pokemon.getVidaMaxima());
    }
    
    

    // Getters y setters de la información del pokemon
    
    public String getNombre() {
    	return nombre;
    	}
    
    public void setNombre(String nombre) {
    	this.nombre = nombre;
    	}

    public Tipo getTipo() {
    	return tipo;
    	}
    
    public void setTipo(Tipo tipo) {
    	this.tipo = tipo;
    	}

    public int getVidaMaxima() {
    	return vidaMaxima;
    	}
    
    public void setVidaMaxima(int vidaMaxima) {
    	this.vidaMaxima = vidaMaxima;
    	}

    public int getVidaActual() {
    	return vidaActual;
    	}
    
    public void setVidaActual(int vidaActual) {
    	this.vidaActual = vidaActual;
    	}

    public int getDefensa() {
    	return defensa;
    	}
    public void setDefensa(int defensa) {
    	this.defensa = defensa;
    	}

    public Estado getEstado() {
    	return estado;
    	}
    
    public void setEstado(Estado estado) {
    	this.estado = estado;
    	}

    public List<Movimiento> getMovimientos() {
    	return movimientos;
    	}


	@Override
	public String toString() {
		return "\n\tPokemon: " + nombre + "\n\t\tTipo: " + tipo + "\n\t\tVida: " + vidaActual + "/" + vidaMaxima + "\n\t\tDefensa: " + defensa + "\n\t\tEstado: " + estado + "\n\t\tMovimientos: " + movimientos;
	}
    
    
    
    }