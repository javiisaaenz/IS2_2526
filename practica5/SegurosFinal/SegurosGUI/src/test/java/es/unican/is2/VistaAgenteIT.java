package es.unican.is2;

import org.assertj.swing.fixture.FrameFixture;
import org.junit.jupiter.api.*;
import org.junit.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class VistaAgenteIT {

    private FrameFixture frame;

    @BeforeEach
    public void setUp() throws DataAccessException {
        H2ServerConnectionManager.connection = null;
        IClientesDAO daoClientes = new ClientesDAO();
        ISegurosDAO daoSeguros = new SegurosDAO();
        GestionSeguros gestion = new GestionSeguros(daoClientes, daoSeguros);

        VistaAgente vista = new VistaAgente(gestion, gestion, gestion);
        frame = new FrameFixture(vista);
        vista.setVisible(true);
    }

    @AfterEach
    public void tearDown() {
        frame.cleanUp();
    }

    //-------------------------------TESTS-------------------------------//
    @Test
    public void testClienteExistenteSinSeguros() {
        frame.textBox("txtDNICliente").enterText("33333333A");
        frame.button("btnBuscar").click();

        frame.textBox("txtNombreCliente").requireText("Luis");
        frame.list("listSeguros").requireItemCount(0);
    }

   
    @Test
    public void testClienteExistenteConUnSeguro() {
        frame.textBox("txtDNICliente").enterText("22222222A");
        frame.button("btnBuscar").click();

        frame.textBox("txtNombreCliente").requireText("Ana");
        frame.list("listSeguros").requireItemCount(1);
        assertArrayEquals(
            new String[]{"2222AAA TERCEROS_LUNAS"},
            frame.list("listSeguros").contents());
    }

   
    @Test
    public void testClienteExistenteConVariosSeguros() {
        frame.textBox("txtDNICliente").enterText("11111111A");
        frame.button("btnBuscar").click();

        frame.textBox("txtNombreCliente").requireText("Juan");
        frame.list("listSeguros").requireItemCount(3);
        assertArrayEquals(
            new String[]{"2222AAA TERCEROS_LUNAS"},
            frame.list("listSeguros").contents());

    }

    
    @Test
    public void testClienteNoExistente() {
        frame.textBox("txtDNICliente").enterText("00000000Z");
        frame.button("btnBuscar").click();

        frame.textBox("txtNombreCliente").requireText("Error en BBDD");
        frame.textBox("txtTotalCliente").requireText("");
        frame.list("listSeguros").requireItemCount(0);
    }


    @Test
    public void testErrorConexionBaseDatos() throws Exception {
        
        H2ServerConnectionManager.connection.close();
        H2ServerConnectionManager.connection = null;
 
        
        frame.textBox("txtDNICliente").enterText("11111111A");
        frame.button("btnBuscar").click();
 
        
        frame.textBox("txtNombreCliente").requireText("Error en BBDD");
        frame.textBox("txtTotalCliente").requireText("");
        frame.list("listSeguros").requireItemCount(0);
    }
}