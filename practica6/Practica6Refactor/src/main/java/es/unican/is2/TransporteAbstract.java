package es.unican.is2;

public abstract class TransporteAbstract {
    public double horas;
    private static final int EXTRA_PASE_POR_HORA = 5;

    public TransporteAbstract(double horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException();
        }
        this.horas = horas;
    }
    
    public double getExtra() {
        return EXTRA_PASE_POR_HORA * this.horas;
    }

    public double getHoras() {
        return horas;
    }
    
}
