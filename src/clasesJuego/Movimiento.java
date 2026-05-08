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
}
