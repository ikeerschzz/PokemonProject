package clasesJuego;

public class Movimiento {

    private String nombre;
    private Tipo tipo;
    private int potencia;

    // Constructor de la clase Movimiento.java
    
    public Movimiento(String nombre, Tipo tipo, int potencia) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.potencia = potencia;
    }
    
    

    // Getters y setters de la información del movimiento
    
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

    public int getPotencia() {
    	return potencia;
    	}
    
    public void setPotencia(int potencia) {
    	this.potencia = potencia;
    	}



	@Override
	public String toString() {
		return "\n\t\t\t" + nombre + "\n\t\t\tTipo: " + tipo + "\n\t\t\tPotencia: " + potencia;
	}
    
    
    
}
