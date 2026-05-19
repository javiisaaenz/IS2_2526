package es.unican.is2;


	//WMC = 2 + 1 + 1 = 4
	//WMCn = WMC / numero de metodos = 4 / 3 = 1,333
	//CCog clase = 1
	//CCcogn = CCog clase / numero de metodos = 1 / 3 = 0,333
	//CBO clase = 0
	//DIT clase = 0 (no hereda de ninguna clase)
	//NOC clase = 3
	
public abstract class TransporteAbstract {
    protected double horas;
    private static final int EXTRA_PASE_POR_HORA = 5;
   
    public TransporteAbstract(double horas) {
        //WMC = 1 CCog=0
        if (horas <= 0) { //WMC+1 CCog+1
            throw new IllegalArgumentException();
        }
        this.horas = horas;
        //WMC=2 Ccog=1
    }
    
    //WMC = 1 CCog=0
    public double getExtra() {
        return EXTRA_PASE_POR_HORA * this.horas;
    }

    //WMC = 1 CCog=0
    public double getHoras() {
        return horas;
    }
    
}
