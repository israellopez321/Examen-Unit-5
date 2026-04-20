package domotica;

/**
 * Clase MandoMini que hereda de Mando y implementa ModificanVolumen
 */
public class MandoMini extends Mando implements ModificanVolumen {

	private int volumen;

	/**
	 * Constructor general que permite crear un objeto MandoMini heredado de Mando
	 * @param modelo
	 * @param precio
	 */
	public MandoMini(String modelo, double precio) {
		super(modelo, precio);
		this.volumen = 30;
	}

	/**
	 * Getter Volumen
	 * @return
	 */
	public int getVolumen() {
		return volumen;
	}

	/**
	 * Metodo sobreescrito toString para mostrar la informacion del Mando
	 */
	@Override
	public String toString() {
		return  "Mando Minicadena |modelo: " + modelo + "| precio=: " + precio + "| estaEncendido: " + estaEncendido + "| volumen:" + volumen + "|";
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
	
	@Override
	public void subirVolumen() {
		if(estaEncendido && volumen <= 90) {
			volumen += 10;
			System.out.println("VolumenActual: " + volumen);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	@Override 
	public void bajarVolumen() {
		if(estaEncendido && volumen >= 10) {
			volumen -= 10;
			System.out.println("VolumenActual: " + volumen);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	
	

}
