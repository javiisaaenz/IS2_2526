package es.unican.is2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    private Cliente cliente;
    private Seguro s1;
    private Seguro s2;

    @BeforeEach
    void setUp() {
        cliente = new Cliente();
        s1 = new Seguro();
        s1.setMatricula("1111AAA");       
        s2 = new Seguro();
        s2.setMatricula("2222BBB");
    }
    /**
     * Lista vacía -> añadir primer seguro
     */
    @Test
    void testAnhadeSeguro() {

        assertEquals(0, cliente.getSeguros().size());

        cliente.anhadeSeguro(s1);

        assertEquals(1, cliente.getSeguros().size());
        assertTrue(cliente.getSeguros().contains(s1));
    }

    /**
     * CP2 + AVL2
     * Lista con elementos previos
     */
    @Test
    void testAnhadeSeguroConSegurosPrevios() {

        cliente.anhadeSeguro(s1);
        cliente.anhadeSeguro(s2);

        assertEquals(2, cliente.getSeguros().size());
        assertTrue(cliente.getSeguros().contains(s1));
        assertTrue(cliente.getSeguros().contains(s2));
    }


    @Test
    void testBuscaSeguro() {

    }

    @Test
    void testEliminaSeguro() {

    }

    @Test
    void testTotalSeguros() {

    }
}
