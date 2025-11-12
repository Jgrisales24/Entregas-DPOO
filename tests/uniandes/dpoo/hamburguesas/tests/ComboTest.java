package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {

    private ArrayList<ProductoMenu> items(int... precios) {
        ArrayList<ProductoMenu> list = new ArrayList<>();
        for (int p : precios) list.add(new ProductoMenu("X"+p, p));
        return list;
    }

    @Test
    void testGetNombre() {
        Combo c = new Combo("Especial", 0.10, items(10000, 5000));
        assertEquals("Especial", c.getNombre());
    }

    @Test
    void testGetPrecioConDescuento() {
        Combo c = new Combo("10%", 0.10, items(12000, 6000, 5000)); 
        int esperado = (int)Math.round(23000 * (1.0 - 0.10));
        assertEquals(esperado, c.getPrecio());
    }

    @Test
    void testGenerarTextoFactura() {
        Combo c = new Combo("7%", 0.07, items(10000, 6000)); 
        String fac = c.generarTextoFactura();
        assertNotNull(fac);
        assertTrue(fac.contains("Combo 7%"));
        assertTrue(fac.contains("Descuento: 0.07"));
        int esperado = (int)Math.round(16000 * (1.0 - 0.07));
        assertTrue(fac.contains(Integer.toString(esperado)));
    }
}

