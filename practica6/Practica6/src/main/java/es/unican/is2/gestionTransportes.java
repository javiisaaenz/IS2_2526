package es.unican.is2;
import java.util.ArrayList;
import java.util.List;

public class gestionTransportes {

	private ArrayList<Conductor> cs = new ArrayList<Conductor>();
	
	//WMC = CC buscaConductor() + CC anhadeConductor() + CC conductores() = 3 + 2 + 1 = 6
	//WMCn = WMC / numero de metodos = 6 / 3 = 2
	//CCog clase = 3 + 1 + 0 = 4
	//CCcogn = CCog clase / numero de metodos = 4 / 3 = 1,33
	//CBO clase = 1 (depende de Conductor)
	//DIT clase = 0 (no hereda de ninguna clase)
	//NOC clase = 0 (ninguna clase hereda de gestionTransportes.java)
	

	//CC buscaConductor() = 1 + 1 + 1 = 3
	//CCog buscaConductor() = 3 (por el for y el if anidado)
	public Conductor buscaConductor(String DNI) {		
		for(Conductor c: cs)  //+1 por el for +2 por el if(anidado)
			if (c.dni().equals(DNI))
				return c;
		
		return null;
	}
	
	//CC anhadeConductor() = 2
	//CCog anhadeConductor() = 1 
	public boolean anhadeConductor(String dni, String nombre, String apellido1, String apellido2, String direccion) {
		if (buscaConductor(dni) != null) //+1 por el if
			return false;
		cs.add(new Conductor(dni, nombre, apellido1, apellido2,direccion));
		return true;
	}
	//CC conductores() = 1
	//CCog conductores() = 0
	public List<Conductor> conductores() {
		return cs;
	}
	
}
