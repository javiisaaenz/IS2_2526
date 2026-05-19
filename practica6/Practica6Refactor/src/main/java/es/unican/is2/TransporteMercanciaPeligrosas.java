package es.unican.is2;

    //WMC = 4 + 3 = 7
	//WMCn = WMC / numero de metodos = 7 / 2 = 3.5
	//CCog clase = 2
	//CCcogn = CCog clase / numero de metodos = 2 / 2 = 1
	//CBO clase = 1 (depende de transporteMercancias)
	//DIT clase = 2
    //NOC clase = 0
    
public class TransporteMercanciaPeligrosas extends TransporteMercancia{

    //CC = 4 CCog=2
    public TransporteMercanciaPeligrosas(double horas, int tons) {
        super(horas, tons);
    }

    //CC = 3 CCog = 0
    @Override
    public double getExtra() {
        return super.getExtra() + 50;//CC + 2 
    }
    
}
