package es.unican.is2;

public class TransporteMercancia extends TransporteAbstract{
    private final int tons;
    private static final int EXTRA_POR_TON = 2;
    public TransporteMercancia(double horas, int tons) {
        super(horas);
        if (tons <= 0) {
            throw new IllegalArgumentException();
        }
        this.tons = tons;
    }

    @Override
    public double getExtra() {
        return super.getExtra() + (EXTRA_POR_TON * tons);
    }

    public int getTons() {
        return tons;
    }
    
}
