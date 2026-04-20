package domotica;

/**
 * Clase MandoAire que hereda de Mando y implementa ModificanVelocidad
 */
public class MandoAire extends Mando implements ModificanVelocidad {

	private String modo;
	private double temperatura;
	private int velocidad;
	
	/**
	 * Constructor inicial que crea el objeto MandoAire que hereda de Mando y cuyo  modo por defecto
	 * es frio y velocidad por defecto 0
	 * @param modelo
	 * @param precio
	 * @param temperatura
	 */
	public MandoAire(String modelo, double precio, double temperatura) {
		super(modelo, precio);
		this.modo = "frio";
		this.temperatura = temperatura;
		this.velocidad = 0;
	}

	public String getModo() {
		return modo;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public int getVelocidad() {
		return velocidad;
	}
	
	/**
	 * Metodo sobreescrito toString para mostrar la informacion del Mando
	 */
	@Override
	public String toString() {
		return "Mando AireAcondicionado |modelo: " + modelo + "| precio=: " + precio + "| estaEncendido: " + estaEncendido + "| modo: " + modo + "| temperatura: " + temperatura + "| velocidad:" + velocidad + "|";
	}

	/**
	 * Metodo que permite cambiar la temperatura del dispositivo
	 * @param temperaturaACambiar temperatura a la que se va a cambiar 
	 */
	public boolean cambiarTemperatura(double temperaturaACambiar) {
		boolean esPosible = false;
		if(estaEncendido) {
			esPosible = true;
			temperatura = temperaturaACambiar;
			System.out.println("Temperatura cambiada a " + temperaturaACambiar);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
		return esPosible;
	}
	
	/**
	 * Metodo que permite alternar el modo del mando de frio a calor
	 */
	public void cambiarModo() {
		switch (modo.toLowerCase()) {
        case "calor":
            modo = "frio";
            break;
        default:
            modo = "calor";
            break;
		}
		
		System.out.println("Has puesto el modo: " + modo);
	}
	
	@Override
	public void apagar() {
		estaEncendido = false;
		System.out.println("Mando aire acondicionado apagado.");
	}
	
	@Override
	public void encender() {
		estaEncendido = true;
		System.out.println("Mando aire acondicionado encendido.");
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
		if(estaEncendido && velocidad <= 4) {
			velocidad += 1;
			System.out.println("VelocidadActual: " + velocidad);
		}else if (!estaEncendido) {
		    throw new IllegalStateException("Error: El Mando está apagado.");
		}
	}
	
	
	
	
	
	
	
	
	
	
}
