package es.unican.is2;

public class TransporteMercanciaPeligrosas extends TransporteMercancia{

    public TransporteMercanciaPeligrosas(double horas, int tons) {
        super(horas, tons);
    }

    @Override
    public double getExtra() {
        return super.getExtra() + 50;
    }
    
}
