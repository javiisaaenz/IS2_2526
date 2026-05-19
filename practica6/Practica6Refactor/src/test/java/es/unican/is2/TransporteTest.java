package es.unican.is2;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;

public class TransporteTest {

    @Test
    public void testConstructor() {

        // Casos validos
        TransporteMercancia tm = new TransporteMercancia(1, 1);
        assertEquals(1, tm.getHoras(), 0.001);
        assertEquals(1, tm.getTons());

        TransportePersonas tp = new TransportePersonas(10, 10);
        assertEquals(10, tp.getHoras(), 0.001);
        assertEquals(10, tp.getPersonas());

        TransporteMercanciaPeligrosas sut = new TransporteMercanciaPeligrosas(10, 1000);
        assertEquals(10, sut.getHoras(), 0.001);
        assertEquals(1000, sut.getTons());

        // Casos no validos
        assertThrows(IllegalArgumentException.class, () -> new TransporteMercancia(0, 1));

        assertThrows(IllegalArgumentException.class, () -> new TransporteMercancia(1, 0));
        assertThrows(IllegalArgumentException.class, () -> new TransportePersonas(10, 0));
        assertThrows(IllegalArgumentException.class, () -> new TransporteMercanciaPeligrosas(10, 0));
    }

}
