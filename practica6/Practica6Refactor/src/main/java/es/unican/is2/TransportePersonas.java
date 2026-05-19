package es.unican.is2;

    //WMC = 4 + 4 + 1 = 9
	//WMCn = WMC / numero de metodos = 9 / 3 = 3
	//CCog clase = 4
	//CCcogn = CCog clase / numero de metodos = 4 / 3 = 1.333
	//CBO clase = 1 (depende de transporteAbstract)
	//DIT clase = 1 
	//NOC clase = 0
public class TransportePersonas extends TransporteAbstract{
    private final int personas;

    private static final double EXTRA_HORA_NO_COLECTIVO = 0.5;
    private static final double EXTRA_HORA_COLECTIVO = 1;

    public TransportePersonas(double horas, int personas) {
        //WMC = 1 CCog=0
        super(horas); //WMC+2 CCog+1
        if (personas <= 0) { //WMC+1 CCog+1
            throw new IllegalArgumentException();
        }
        this.personas = personas;
        //WMC = 4 CCog=2
    }

    @Override
    public double getExtra() {
        //WMC = 1 CCog=0
        double extra = super.getExtra(); //WMC+1
        double multiplicador;
        if (personas < 10) { //WMC +1 CCog=1
            multiplicador = EXTRA_HORA_NO_COLECTIVO;
        } else { //WMC+1 Ccog+1
            multiplicador = EXTRA_HORA_COLECTIVO;
        }
        return extra + (multiplicador * this.horas);
        //WMC = 4 CCog=2
    }

    //WMC = 1 CCog=0
    public int getPersonas() {
        return personas;
    }
    
}
