package es.unican.is2;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
 

public class VistaAgenteTestIT {
 
    private GestionSeguros gestSeguros;
 
    @BeforeEach
    public void setUp() throws DataAccessException {
        H2ServerConnectionManager.connection = null;
        IClientesDAO daoClientes = new ClientesDAO();
        ISegurosDAO daoSeguros = new SegurosDAO();
        gestSeguros = new GestionSeguros(daoClientes, daoSeguros);
    }
 
     //-------------------------------TESTS-------------------------------//
    @Test
    public void testClienteExistenteSinSeguros() throws DataAccessException {
        Cliente result = gestSeguros.cliente("33333333A");
 
        assertThat(result).isNotNull();
        assertThat(result.getDni()).isEqualTo("33333333A");
        assertThat(result.getNombre()).isEqualTo("Luis");
        assertThat(result.getSeguros()).isEmpty();
    }
 

    @Test
    public void testClienteExistenteConUnSeguro() throws DataAccessException {
        Cliente result = gestSeguros.cliente("22222222A");
 
        assertThat(result).isNotNull();
        assertThat(result.getDni()).isEqualTo("22222222A");
        assertThat(result.getNombre()).isEqualTo("Ana");
        assertThat(result.getSeguros()).hasSize(1);
        assertThat(result.getSeguros())
            .extracting(Seguro::getMatricula)
            .containsExactly("2222AAA");
    }
 

    @Test
    public void testClienteExistenteConVariosSeguros() throws DataAccessException {
        Cliente result = gestSeguros.cliente("11111111A");
 
        assertThat(result).isNotNull();
        assertThat(result.getDni()).isEqualTo("11111111A");
        assertThat(result.getNombre()).isEqualTo("Juan");
        assertThat(result.getSeguros()).hasSize(3);
        assertThat(result.getSeguros())
            .extracting(Seguro::getMatricula)
            .containsExactlyInAnyOrder("1111AAA", "1111BBB", "1111CCC");
    }
 

    @Test
    public void testClienteNoExistente() throws DataAccessException {
        Cliente result = gestSeguros.cliente("00000000Z");
 
        assertThat(result).isNull();
    }
 

    @Test
    public void testClienteConMinusvalia() throws DataAccessException {
        Cliente result = gestSeguros.cliente("33333333A");
 
        assertThat(result).isNotNull();
        assertThat(result.getMinusvalia()).isTrue();
    }
}