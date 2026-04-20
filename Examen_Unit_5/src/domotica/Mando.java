package domotica;

/**
 * Clase abstracta Mando de la que heredan las clases MandoTV, MandoAire, MandoAspiradora, MandoMini
 */
public abstract class Mando implements Comparable<Mando>{

	
	protected String modelo;
	protected double precio;
	protected boolean estaEncendido;
	
	/**
	 * Constructor inicial que permite crear un Mando el cual siempre va a comenzar apagado
	 * @param modelo
	 * @param precio
	 */
	public Mando(String modelo, double precio) {
		
		this.modelo = modelo;
		this.precio = precio;
		this.estaEncendido = false;
	}

	//Getters y setters
	
	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public boolean isEstaEncendido() {
		return estaEncendido;
	}
	
	/**
	 * Metodo a heredar que permite encender el mando
	 */
	public abstract void encender();
	
	/**
	 * Metodo a heredar que permite apagar el mando
	 */
	public abstract void apagar();

	/**
	 * Metodo sobreescrito equals para comparar dos Mandos por sus modelos
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mando otro = (Mando) obj;
		
		return modelo == otro.modelo;
	}

	/**
	 * Metodo sobreescrito toString para mostrar la informacion del Mando
	 */
	@Override
	public String toString() {
		return "Mando |modelo: " + modelo + "| precio=: " + precio + "| estaEncendido: " + estaEncendido + "|";
	}
	
	/**
	 * Metodo sobreescrito compareTo para ordenar por modelo
	 */
	@Override
	public int compareTo(Mando otroMando) {
		
		return this.modelo.compareTo(otroMando.modelo);
	}
	
	
	
	
	
}
