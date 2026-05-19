package es.unican.is2;

public class TransportePersonas extends TransporteAbstract{
    private final int personas;

    private static final double EXTRA_HORA_NO_COLECTIVO = 0.5;
    private static final double EXTRA_HORA_COLECTIVO = 1;

    public TransportePersonas(double horas, int personas) {
        super(horas);
        if (personas <= 0) {
            throw new IllegalArgumentException();
        }
        this.personas = personas;
    }

    @Override
    public double getExtra() {
        double extra = super.getExtra();
        double multiplicador;
        if (personas < 10) {
            multiplicador = EXTRA_HORA_NO_COLECTIVO;
        } else {
            multiplicador = EXTRA_HORA_COLECTIVO;
        }
        return extra + (multiplicador * this.horas);
    }

    public int getPersonas() {
        return personas;
    }
    
}
