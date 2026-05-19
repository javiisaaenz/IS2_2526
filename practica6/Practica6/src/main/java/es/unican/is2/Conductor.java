package es.unican.is2;
import java.util.ArrayList;

/**
 * Clase que representa a un conductor, con sus datos personales
 * y los transportes que ha realizado. 
 */
public class Conductor {

	private ArrayList<Transporte> transportes = new ArrayList<Transporte>();
	private String dni;
	private String nombre;
	private String apellido1;
	private String apellido2;
	private String dire;

	//Para el calculo para el WMC de la propia clase, vamos a ir calculando la Complejidad Ciclomatica de cada metodo

	// WMC = CC constructor + CC dni() + CC getDni() + CC getNombre() + CC getApellido1() + CC apellido2() + CC getDire() + CC sueldo() + CC anhadeTransporte()
	// WMC = 5 + 1 + 1 + 1 + 1 + 1 + 1 + 6  + 1 = 18
	// WMCn = WMC / numero de metodos = 18 / 8 = 2,25
	//CCog clase = 2 + 0 + 0+ 0 + 0 + 0 + 0 + 7 + 0 = 9 
	//CCcogn = CCog clase / numero de metodos = 9 / 8 = 1,125
	//CBO clase = 1 (depende de Transporte)
	//DIT clase = 0 (no hereda de ninguna clase)
	//NOC clase = 0 (ninguna clase hereda de Conductor.java)

	//CC conductor(constructor) = 4 (por cada nodo de condicion) + 1 = 5
	//CCog Conductor() =  1 + 1 = 2
	public Conductor(String dni, String nombre, String apellido1,
			String apellido2, String direccion) {
		if (dni == null || nombre == null || apellido1 == null || direccion == null) { // +1 por if +1 por cadena de operador
			throw new IllegalArgumentException();
		}
		this.dni = dni;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.dire = direccion;
	}
	//CC dni() = 1
	//CCcog dni() = 0
	public String dni() {
		return dni;
	}
	//CC getDni() = 1
	//CCcog getDni() = 0
	public String getDni() {
		return dni;
	}

	//CC getNombre() = 1
	//CCog getNombre() = 0
	public String getNombre() {
		return nombre;
	}

	//CC getApellido1() = 1
	//CCcog getApellido1() = 0
	public String getApellido1() {
		return apellido1;
	}
	//CC apellido2() = 1
	//CCcog apellido2() = 0
	public String apellido2() {
		return apellido2;
	}
	//CC getDire() = 1
	//CCog getDire() = 0
	public String getDire() {
		return dire;
	}
	//CC sueldo() = 1 + 1 + 1 + 1(if) + 1(for) = 6
	//CCog sueldo() =  1 + 1 + 1 + 1 + 2 + 1 = 7
	public double sueldo() {
		double sueldoTransportes = 0;
		for (Transporte t : transportes) {   	 // +1 por for
			double sueldoExtraTransporte = 0.0;
			switch (t.categoria()) {			// + 1 por switch + 1 por anidado
				case Mercancias:
					sueldoExtraTransporte = t.ton() * 2;
					break;
				case MercanciasPeligrosas:
					sueldoExtraTransporte = t.ton() * 2 + 50;
					break;
				case Personas:
					if (t.getPersonas() < 10)	// +1 por if +2 por anidacion
						sueldoExtraTransporte = t.horas() * 0.5;
					else						// +1 por else
						sueldoExtraTransporte = t.horas();
					break;
			}
			sueldoTransportes += t.horas() * 5 + sueldoExtraTransporte;
		}
		return 700 + sueldoTransportes;
	}
	//CC anhadeTransporte() ) = 1
	//CCog anhadeTransporte() = 0
	public void anhadeTransporte(Transporte t) {
		transportes.add(t);
	}

}
