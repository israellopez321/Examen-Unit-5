package domotica;

/**
 * Clase MandoTv que hereda de Mando y implementa ModificanVolumen
 */
public class MandoTV extends Mando implements ModificanVolumen {

	private int volumen;
	private String canal;
	
	/**
	 * Constructor inicial que permite crear un MandoTv que hereda de la clase abstracta Mando
	 * @param modelo
	 * @param precio
	 * @param canal
	 */
	public MandoTV(String modelo, double precio, String canal) {
		super(modelo, precio);
		this.volumen = 30;
		this.canal = canal;
	}

	// Getters y setters

	public int getVolumen() {
		return volumen;
	}

	public String getCanal() {
		return canal;
	}

	public void setCanal(String canal) {
		this.canal = canal;
	}
	
	/**
	 * Metodo sobreescrito toString para mostrar la informacion del Mando
	 */
	@Override
	public String toString() {
		return "Mando TV |modelo: " + modelo + "| precio=: " + precio + "| estaEncendido: " + estaEncendido + "| volumen: " + volumen + "| canal: " + canal + "|";
	}

	@Override
	public void apagar() {
		estaEncendido = false;
		System.out.println("Mando TV apagado.");
	}
	
	@Override
	public void encender() {
		estaEncendido = true;
		System.out.println("Mando TV encendido.");
	}
	
	/**
	 * Metodo que permite cambiar el canal del mando
	 * @param canalACambiar al canal que se va a cambiar
	 */
	public void cambiarCanal(String canalACambiar) {
		if(estaEncendido) {
			canal = canalACambiar;
			System.out.println("Canal cambiado a " + canalACambiar);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	@Override
	public void subirVolumen() {
		if(estaEncendido && volumen <= 95) {
			volumen += 5;
			System.out.println("VolumenActual: " + volumen);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	@Override 
	public void bajarVolumen() {
		if(estaEncendido && volumen >= 5) {
			volumen -= 5;
			System.out.println("VolumenActual: " + volumen);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	
	
	
	
	
	
	
}
