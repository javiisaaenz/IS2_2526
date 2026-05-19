package es.unican.is2;
/* Clase que representa un transporte realizado por un conductor */
public class Transporte {
	
	private double horas;
	private int ton;
	private int personas;
	private CategoriaTransporte cat;
	

	//WMC = CC constructor + CC horas() + CC CategoriaTransporte() + CC ton() + CC getPersonas() = 5 + 1 + 1 + 1 + 1 = 9
	//WMCn = WMC / numero de metodos = 9 / 5 = 1,8
	//CCog clase = 4 + 0 + 0 + 0 + 0 = 4
	//CCcogn = CCog clase / numero de metodos = 4 / 5 = 0,8
	//CBO clase = 1 (depende de CategoriaTransporte)
	//DIT clase = 0 (no hereda de ninguna clase)
	//NOC clase = 0 (ninguna clase hereda de Transporte.java)
	
	/**
	 * Constructor de la clase Transporte
	 * @param horas Horas que ha durado el transporte
	 * @param cat Categoria del transporte
	 * @param valor En caso de ser un transporte de tipo Personas, 
	 * representa el numero de personas, en caso de ser de tipo Mercancias 
	 * representa las toneladas
	 */ 

	//CC Transporte() = 4 por cada nodo de condicion + 1 = 5
	//CCog Transporte() = 1 + 1 + 1 + 1 = 4
	public Transporte(double horas, CategoriaTransporte cat, int valor) throws IllegalArgumentException {
		if (horas <= 0 || valor <= 0 || cat == null) { //+1 por el if +1 por cadena de operador
			throw new IllegalArgumentException();
		}
		this.horas = horas;
		this.cat = cat;
		if (cat.equals(CategoriaTransporte.Personas)) { //+1 por el if
			this.personas = valor;
		} else  { 										//+1 por el else
			this.ton = valor;
		}
	}
	//CC horas() = 1
	//CCog horas() = 0
	public double horas() {
		return horas;
	}
	//CC CategoriaTransporte() = 1
	//CCog CategoriaTransporte() = 0
	public CategoriaTransporte categoria() {
		return cat;
	}
	//CC ton() = 1
	//CCog ton() = 0
	public int ton() {
		return ton;
	}
	
	//CC getPersonas() = 1
	//CCog getPersonas() = 0
	public int getPersonas() {
		return personas;
	}
	
}
