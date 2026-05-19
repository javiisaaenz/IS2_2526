package es.unican.is2;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

public class ConjuntoOrdenadoTest {
 
    private ConjuntoOrdenado<Integer> conjuntoVacio;
    private ConjuntoOrdenado<Integer> conjuntoUnElemento;
    private ConjuntoOrdenado<Integer> conjuntoVariosElementos;
 
    //----------Auxiliar----------
 
    @Before
    public void setUp() {
        conjuntoVacio = new ConjuntoOrdenado<>();

        conjuntoUnElemento = new ConjuntoOrdenado<>();
        conjuntoUnElemento.add(10);

        conjuntoVariosElementos = new ConjuntoOrdenado<>();
        conjuntoVariosElementos.add(30);
        conjuntoVariosElementos.add(10);
        conjuntoVariosElementos.add(20);
    }
 
    //----------Método Add----------
 
    //Añadir elemento a conjunto vacío
    @Test
    public void testAdd_ElementoEnConjuntoVacio() {
        boolean resultado = conjuntoVacio.add(5);
        assertTrue("add debe retornar true si se ha añadido correctamente", resultado);
        assertEquals("El tamaño debe ser 1", 1, conjuntoVacio.size());
        assertEquals("El elemento añadido debe estar en la posición 0",
                Integer.valueOf(5), conjuntoVacio.get(0));
    }
 
    //Añadir elemento menor al resto
    @Test
    public void testAdd_ElementoMenorAlResto() {
        conjuntoVariosElementos.add(5); 
        assertEquals("El elemento menor debe quedar en la posición 0",
                Integer.valueOf(5), conjuntoVariosElementos.get(0));
        assertEquals("El tamaño debe aumentar en 1", 4, conjuntoVariosElementos.size());
    }
 
    //Añadir elemento mayor al resto
    @Test
    public void testAdd_ElementoMayorAlResto() {
        conjuntoVariosElementos.add(40); 
        assertEquals("El elemento mayor debe quedar en la última posición",
                Integer.valueOf(40), conjuntoVariosElementos.get(3));
        assertEquals("El tamaño debe aumentar en 1", 4, conjuntoVariosElementos.size());
    }
 
    //Añadir elemento intermedio
    @Test
    public void testAdd_ElementoIntermedio() {
        conjuntoVariosElementos.add(15);
        assertEquals("El elemento intermedio debe quedar en la posición 1",
                Integer.valueOf(15), conjuntoVariosElementos.get(1));
        assertEquals("El tamaño debe aumentar en 1", 4, conjuntoVariosElementos.size());
    }

    //Añadir elemento que existe en posición intermedia
    @Test
    public void testAdd_ElementoDuplicado() {
        boolean resultado = conjuntoVariosElementos.add(20);
        assertFalse("add debe retornar false si el elemento ya existe", resultado);
        assertEquals("El tamaño no debe cambiar al intentar añadir el duplicado",
                3, conjuntoVariosElementos.size());
    }

    //Añadidos tras cobertura
        //Añadir elemento nulo en conjunto vacio
    @Test(expected = NullPointerException.class)
    public void testAdd_ElementoNulo() {
        conjuntoVacio.add(null);
    }
 
    //Añadir elemento nulo en conjunto no vacio
    @Test(expected = NullPointerException.class)
    public void testAdd_ElementoNuloEnConjuntoNoVacio() {
        conjuntoVariosElementos.add(null);
    }
        
    //Añadir elemento que existe en primera posición
    @Test
    public void testAdd_DuplicadoPrimerElemento() {
        boolean resultado = conjuntoVariosElementos.add(10);
        assertFalse(resultado);
    }

    //Añadir elemento que existe en última posición
    @Test
    public void testAdd_DuplicadoUltimoElemento() {
        boolean resultado = conjuntoVariosElementos.add(30); 
        assertFalse(resultado);
    }
 
    //----------Método Get----------
 
    //Acceso al único elemento
    @Test
    public void testGet_UnicoElemento() {
        assertEquals("Debe retornar el único elemento",
                Integer.valueOf(10), conjuntoUnElemento.get(0));
    }
 
    //Acceso al primer elemento
    @Test
    public void testGet_PrimerElemento() {
        assertEquals("Debe retornar el menor elemento",
                Integer.valueOf(10), conjuntoVariosElementos.get(0));
    }
 
    //Acceso al último elemento
    @Test
    public void testGet_UltimoElemento() {
        int last = conjuntoVariosElementos.size() - 1;
        assertEquals("Debe retornar el mayor elemento",
                Integer.valueOf(30), conjuntoVariosElementos.get(last));
    }
 
    //Acceso al elemento intermedio
    @Test
    public void testGet_ElementoIntermedio() {
        assertEquals("Debe retornar el elemento en posición 1",
                Integer.valueOf(20), conjuntoVariosElementos.get(1));
    }
 
    //Indice negativo
    @Test(expected = IndexOutOfBoundsException.class)
    public void testGet_IndiceNegativo() {
        conjuntoVariosElementos.get(-1);
    }
 
    //Indice igual al tamaño
    @Test(expected = IndexOutOfBoundsException.class)
    public void testGet_IndiceIgualASize() {
        conjuntoVariosElementos.get(conjuntoVariosElementos.size());
    }
 
    //Índice mayor al tamaño
    @Test(expected = IndexOutOfBoundsException.class)
    public void testGet_IndiceMayorQueSize() {
        conjuntoVariosElementos.get(100);
    }
 
    //Índice 0 en conjunto vacío
    @Test(expected = IndexOutOfBoundsException.class)
    public void testGet_ConjuntoVacio() {
        conjuntoVacio.get(0);
    }
 
    //----------Método Remove----------
 
    //Eliminar único elemento
    @Test
    public void testRemove_UnicoElemento() {
        Integer eliminado = conjuntoUnElemento.remove(0);
        assertEquals("Debe retornar el elemento eliminado",
                Integer.valueOf(10), eliminado);
        assertEquals("El tamaño debe ser 0 tras eliminar el único elemento",
                0, conjuntoUnElemento.size());
    }
 
    //Eliminar primer elemento
    @Test
    public void testRemove_PrimerElemento() {
        Integer eliminado = conjuntoVariosElementos.remove(0);
        assertEquals("Debe retornar el primer elemento (10)", Integer.valueOf(10), eliminado);
        assertEquals("El tamaño debe disminuir en 1", 2, conjuntoVariosElementos.size());
        assertEquals("El nuevo primer elemento debe ser 20",
                Integer.valueOf(20), conjuntoVariosElementos.get(0));
    }
 
    //Eliminar último elemento
    @Test
    public void testRemove_UltimoElemento() {
        int last = conjuntoVariosElementos.size() - 1;
        Integer eliminado = conjuntoVariosElementos.remove(last);
        assertEquals("Debe retornar el último elemento (30)", Integer.valueOf(30), eliminado);
        assertEquals("El tamaño debe disminuir en 1", 2, conjuntoVariosElementos.size());
    }
 
    //Eliminar elemento intermedio
    @Test
    public void testRemove_ElementoIntermedio() {
        Integer eliminado = conjuntoVariosElementos.remove(1); // elimina el 20
        assertEquals("Debe retornar el elemento en posición 1 (20)", Integer.valueOf(20), eliminado);
        assertEquals("El tamaño debe disminuir en 1", 2, conjuntoVariosElementos.size());
        assertEquals("Posición 0 debe seguir siendo 10",
                Integer.valueOf(10), conjuntoVariosElementos.get(0));
        assertEquals("Posición 1 debe ser ahora 30",
                Integer.valueOf(30), conjuntoVariosElementos.get(1));
    }
 
    //Índice negativo
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemove_IndiceNegativo() {
        conjuntoVariosElementos.remove(-1);
    }
 
    //Íindice igual a tamaño
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemove_IndiceIgualASize() {
        conjuntoVariosElementos.remove(conjuntoVariosElementos.size());
    }
 
    //Eliminar en conjunto vacío
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemove_ConjuntoVacio() {
        conjuntoVacio.remove(0);
    }
 
    //----------Método Size----------
 
    //Conjunto vacío
    @Test
    public void testSize_ConjuntoVacio() {
        assertEquals("size() debe retornar 0 en conjunto vacío", 0, conjuntoVacio.size());
    }
 
    //Conjunto con un elemento
    @Test
    public void testSize_UnElemento() {
        assertEquals("size() debe retornar 1 con un elemento", 1, conjuntoUnElemento.size());
    }
 
    //Conjunto con varios elementos
    @Test
    public void testSize_VariosElementos() {
        assertEquals("size() debe retornar 3 con tres elementos", 3, conjuntoVariosElementos.size());
    }
 
    //Tamaño se actualiza correctamente al añadir
    @Test
    public void testSize_ActualizaTrasAdd() {
        conjuntoVacio.add(1);
        assertEquals("size debe ser 1 tras un add", 1, conjuntoVacio.size());
        conjuntoVacio.add(2);
        assertEquals("size debe ser 2 tras dos adds", 2, conjuntoVacio.size());
    }
 
    //Tamaño se actualiza correctamente al eliminar
    @Test
    public void testSize_ActualizaTrasRemove() {
        conjuntoVariosElementos.remove(0);
        assertEquals("size debe disminuir en 1 tras remove", 2, conjuntoVariosElementos.size());
    }
 
    //----------Método clear----------
 
    //En Conjunto con varios elementos
    @Test
    public void testClear_ConjuntoConElementos() {
        conjuntoVariosElementos.clear();
        assertEquals("Tras clear() el tamaño debe ser 0", 0, conjuntoVariosElementos.size());
    }
 
    //En Conjunto vacío
    @Test
    public void testClear_ConjuntoVacio() {
        conjuntoVacio.clear(); // no debe lanzar excepción
        assertEquals("Tras clear() en conjunto vacío el tamaño sigue siendo 0",
                0, conjuntoVacio.size());
    }
 
    //En Conjunto con un elemento
    @Test
    public void testClear_UnElemento() {
        conjuntoUnElemento.clear();
        assertEquals("Tras clear() el tamaño debe ser 0", 0, conjuntoUnElemento.size());
    }
 
    //El Conjunto se puede usar después de hacer clear
    @Test
    public void testClear_ReusoDespues() {
        conjuntoVariosElementos.clear();
        conjuntoVariosElementos.add(99);
        assertEquals("Tras clear() y un add el tamaño debe ser 1",
                1, conjuntoVariosElementos.size());
        assertEquals("El elemento añadido tras clear() debe estar en posición 0",
                Integer.valueOf(99), conjuntoVariosElementos.get(0));
    }
}