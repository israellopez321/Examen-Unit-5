package domotica;

/**
 * Clase MandoAspiradora que hereda de Mando y implementa ModificanVelocidad
 */
public class MandoAspiradora extends Mando implements ModificanVelocidad {

	private int velocidad;

	/**
	 * Constructor inicial que permite crear el objeto MandoAspiradora heredado de Mando cuya 
	 * velocidad por defecto es 0
	 * @param modelo
	 * @param precio
	 */
	public MandoAspiradora(String modelo, double precio) {
		super(modelo, precio);
		this.velocidad = 0;
	}
	
	/**
	 * Getter velocidad
	 * @return
	 */
	public int getVelocidad() {
		return velocidad;
	}

	@Override
	public void apagar() {
		estaEncendido = false;
		System.out.println("Mando Minicadena apagado.");
	}
	
	@Override
	public void encender() {
		estaEncendido = true;
		System.out.println("Mando Minicadena encendido.");
	}

	/**
	 * Metodo sobreescrito toString para mostrar la informacion del Mando
	 */
	@Override
	public String toString() {
		return "Mando Aspiradora | modelo: " + modelo + "| precio=: " + precio + "| estaEncendido: " + estaEncendido + "| velocidad: " + velocidad + "|";
	}

	@Override
	public void bajarVelocidad() {
		if(estaEncendido && velocidad >= 1) {
			velocidad -= 1;
			System.out.println("VelocidadActual: " + velocidad);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	@Override
	public void subirVelocidad() {
		if(estaEncendido && velocidad <= 2) {
			velocidad += 1;
			System.out.println("VelocidadActual: " + velocidad);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	
	
	
	
}
