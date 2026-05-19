package es.unican.is2;
import java.util.LinkedList;
import java.util.List;
import fundamentos.*;

/**
 * Gestion de una empresa de transportes
 */
public class GestionTransportesGUI {

	//WMC = CC main() + CC mensaje() = 17 + 1 = 18
	//WMCn = WMC / numero de metodos = 18 / 2 = 9
	//CCog clase = 34 + 0 = 34
	//CCcogn = CCog clase / numero de metodos = 34 / 2 = 17
	//CBO clase = 4 (depende de gestionTransportes, Conductor, Transporte y CategoriaTransporte)
	//DIT clase = 0 (no hereda de ninguna clase)
	//NOC clase = 0 (ninguna clase hereda de GestionTransportesGUI.java)

	/**
	 * Programa principal basado en menu
	 */
	//CC main() =  1 (while) + 7(cases) + 6 (ifs/condiciones) + 2(for)  + 1 = 17
	//CCog main() = 1 + 2 + 3 + 3 + 4 + 1 + 3 + 1+ 3 + 4 + 1 + 3 + 1 + 4 = 34
	public static void main(String[] args) {
		// opciones del menu
		final int ANHADE_CONDUCTOR = 0, ANHADE_TRANSPORTE = 1, 
		SUELDO_CONDUCTOR = 2, MEJOR_CONDUCTOR = 3;

		// variables auxiliares
		String dni;
		Lectura lect;
		Conductor c;

		// crea la empresa de transportes
		gestionTransportes gt = new gestionTransportes();
		// crea la ventana de menu
		Menu menu = new Menu("Transportes");
		menu.insertaOpcion("Anhade conductor", ANHADE_CONDUCTOR);
		menu.insertaOpcion("Anhade transporte", ANHADE_TRANSPORTE);
		menu.insertaOpcion("Sueldo conductor", SUELDO_CONDUCTOR);
		menu.insertaOpcion("Mejor conductor", MEJOR_CONDUCTOR);
		
		int opcion;

		// lazo de espera de comandos del usuario
		while(true) {											//+1 por el while
			opcion = menu.leeOpcion();

			// realiza las acciones dependiendo de la opcion elegida
			switch (opcion) {									//+1 por el switch + 1 anidado
			case  ANHADE_CONDUCTOR:
				lect = new Lectura("Datos Conductor");
				lect.creaEntrada("DNI", "");
				lect.creaEntrada("Nombre","");
				lect.creaEntrada("Apellido1", "");
				lect.creaEntrada("Apellido2", "");
				lect.creaEntrada("Direccion", "");
				lect.esperaYCierra();
				dni = lect.leeString("DNI");
				String nombre = lect.leeString("Nombre");
				String apellido1 = lect.leeString("Apellido1");
				String apellido2 = lect.leeString("Apellido2");
				String direccion = lect.leeString("Direccion");
				// Anhade el conductor
				if (!gt.anhadeConductor(dni, nombre, apellido1, apellido2, direccion))  //+1 por el if + 2 anidado 
					mensaje("ERROR", "Ya existe un conductor con DNI "+dni);
				break;

			case ANHADE_TRANSPORTE:
				lect = new Lectura("Nuevo transporte");
				lect.creaEntrada("DNI", "");
				lect.creaEntrada("Tipo Transporte: P | M | MP", "");
				lect.creaEntrada("Horas", 0);
				lect.creaEntrada("Personas", 0);
				lect.creaEntrada("Toneladas", 0);
				lect.esperaYCierra();
				dni = lect.leeString("DNI");
				String tipo = lect.leeString("Tipo Transporte: P | M | MP");
				int horas = lect.leeInt("Horas");
				int personas = lect.leeInt("Personas");
				int toneladas = lect.leeInt("Toneladas");

				Transporte t = null;
				c = gt.buscaConductor(dni);
				if (c!=null) {									//+1 por el if + 2 anidado
					switch (tipo) {								//+1 por el switch + 3 anidado 
						case "P":
							t = new Transporte(horas,CategoriaTransporte.Personas, personas);
							c.anhadeTransporte(t);
							break;
						case "M":
							t = new Transporte(horas, CategoriaTransporte.Mercancias, toneladas);
							c.anhadeTransporte(t);
							break;
						case "MP":
							t = new Transporte(horas, CategoriaTransporte.MercanciasPeligrosas, toneladas);
							c.anhadeTransporte(t);
							break;		
					}
				} else {										//+1 por el else
					mensaje("ERROR", "No existe un conductor con DNI "+dni);
				}
				break;
				
			case SUELDO_CONDUCTOR:
				lect = new Lectura("Transportes Peligrosos");
				lect.creaEntrada("DNI", "");
				lect.esperaYCierra();
				dni = lect.leeString("DNI");
				c = gt.buscaConductor(dni);
				if (c!=null){									//+1 por el if + 2 anidado
					mensaje("Sueldo", "El sueldo del conductor es: "+c.sueldo());
				} else {										//+1 por el else
					mensaje("ERROR", "No existe un conductor con DNI "+dni);
				}
 				break;

			case MEJOR_CONDUCTOR:
				List<Conductor> resultado = new LinkedList<Conductor>();
				double maxSueldo = 0.0;
				for (Conductor conductor : gt.conductores()) {							//+1 por el for + 2 anidado
					if (conductor.sueldo() > maxSueldo) {								//+1 por el if + 3 anidado
						maxSueldo = conductor.sueldo();
						resultado.clear();
						resultado.add(conductor);
					} else if (conductor.sueldo() == maxSueldo) {						//+1 por el else if
						resultado.add(conductor);
					}
				}		
				String msj = "";
				if (resultado.size() == 0) {											//+1 por el if + 2 anidado
					msj = "No hay conductores";	
				} else {																//+1 por el else
					for (Conductor conductor : resultado) {								//+1 por el for + 3 anidado
						msj += conductor.getNombre() + " "+conductor.getNombre()+"\n";
					}
				}
				mensaje("MEJOR CONDUCTOR", msj);
				break;
			}
		}
	}

	/**
	 * Metodo auxiliar que muestra un ventana de mensaje
	 * @param titulo titulo de la ventana
	 * @param txt texto contenido en la ventana
	 */
	//CC mensaje() = 1
	//CCog mensaje() = 0
	private static void mensaje(String titulo, String txt) {
		Mensaje msj = new Mensaje(titulo);
		msj.escribe(txt);

	}

}
