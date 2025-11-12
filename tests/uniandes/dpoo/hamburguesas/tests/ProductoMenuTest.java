package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

    @Test
    void testConstructorYPrecio() {
        ProductoMenu p = new ProductoMenu("Papas medianas", 6000);
        assertEquals("Papas medianas", p.getNombre());
        assertEquals(6000, p.getPrecio());
    }

    @Test
    void testGenerarTextoFactura() {
        ProductoMenu p = new ProductoMenu("Hamburguesa Sencilla", 12000);
        String fac = p.generarTextoFactura();
        assertNotNull(fac);
        assertTrue(fac.contains("Hamburguesa Sencilla"), "Debe incluir el nombre");
        assertTrue(fac.contains("12000") || fac.matches(".*\\$?12\\,?000.*"), "Debe incluir el precio");
    }
}
