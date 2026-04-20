package principal;

import domotica.*;

public class Main {
	
	public static void main(String[] args) {
		Mando[] catalogo = new Mando[5];

        catalogo[0] = new MandoTV("Echo Dot", 49.99, "Disney");
        catalogo[1] = new MandoMini("Asus", 29.99);
        catalogo[2] = new MandoAire("Nest", 199.99, 22.0);
        catalogo[3] = new MandoAspiradora("Arlo Pro", 149.99);
        catalogo[4] = new MandoTV("LG", 30.99, "Tele 5");
        
        iniciar(catalogo);
	}
	
	/**
	 * Funcion la cual inicia los procesos del Main 
	 * @param catalogo Array de Mando
	 */
	public static void iniciar(Mando[] catalogo) {
        
       //Ordenar la tabla
        System.out.println("---Catálogo ordenado por precio---");
        java.util.Arrays.sort(catalogo);

        for (Mando mandos : catalogo) {
            System.out.println(mandos);
        }
        
        System.out.println("---Acciones sobre cada dispositivo---");

        //Recorre la tabla y ejecuta sus metodos
        for (Mando mandos : catalogo) {
            try {
                mandos.encender();

                // Mando TV
                if (mandos instanceof MandoTV mandoTele) {
                    mandoTele.subirVolumen();
                    mandoTele.subirVolumen();
                    mandoTele.cambiarCanal("Boing");
                    System.out.println("Modelo: " + mandoTele.getModelo());
                    System.out.println(mandoTele);
                }

                // Mando Mini
                else if (mandos instanceof MandoMini mandoMini) {
                    mandoMini.subirVolumen();
                    mandoMini.bajarVolumen();
                    System.out.println(mandoMini);
                }

                // Mando Aire
                else if (mandos instanceof MandoAire mandoDelAire) {
                    mandoDelAire.cambiarModo();
                    mandoDelAire.cambiarTemperatura(24);
                    mandoDelAire.subirVelocidad();
                    mandoDelAire.subirVelocidad();
                    mandoDelAire.bajarVelocidad();
                    System.out.println(mandoDelAire);
                }

                // Mando Aspiradora
                else if (mandos instanceof MandoAspiradora mandoDeAspiradora) {
                    mandoDeAspiradora.subirVelocidad();
                    mandoDeAspiradora.bajarVelocidad();
                    System.out.println(mandoDeAspiradora);
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println(mandos);
        }


        //ERROR Aspiradora
        System.out.println("--- Prueba de error con Aspiradora apagado ---");

        MandoAspiradora prueba = new MandoAspiradora("Aspireitor 3k", 149.99);

        try {
            prueba.encender();
            prueba.apagar(); 
            prueba.subirVelocidad(); 
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    	
    }
	
}
