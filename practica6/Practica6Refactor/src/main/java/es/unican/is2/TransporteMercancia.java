package es.unican.is2;

    //WMC = 4 + 2 = 6
	//WMCn = WMC / numero de metodos = 6 / 3 = 2
	//CCog clase = 2
	//CCcogn = CCog clase / numero de metodos = 2 / 3 = 0,666
	//CBO clase = 1 (depende de transporteAbstract)
	//DIT clase = 1 
	//NOC clase = 1
public class TransporteMercancia extends TransporteAbstract{
    private final int tons;
    private static final int EXTRA_POR_TON = 2;

    //CC = 4 CCog = 2
    public TransporteMercancia(double horas, int tons) {
        //CC = 1 CCog=0
        super(horas); //CC+2 CCog+1
        if (tons <= 0) { //CC +1 CCog+1
            throw new IllegalArgumentException();
        }
        this.tons = tons;
    }

    //CC = 2 CCog = 0
    @Override
    public double getExtra() {
        return super.getExtra() + (EXTRA_POR_TON * tons);
    }

    //CC = 0 CCog = 0
    public int getTons() {
        return tons;
    }
    
}
