package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest {

    @Test
    void testPrecioConAgregadosYQuitados() {
        ProductoMenu base = new ProductoMenu("Hamburguesa", 10000);
        ProductoAjustado aj = new ProductoAjustado(base);

        Ingrediente queso = new Ingrediente("Queso", 2000);
        Ingrediente tocineta = new Ingrediente("Tocineta", 2500);
        Ingrediente cebolla = new Ingrediente("Cebolla", 1000);

        aj.agregarIngrediente(queso);
        aj.agregarIngrediente(tocineta);
        aj.quitarIngrediente(cebolla); 

        assertEquals(10000 + 2000 + 2500, aj.getPrecio());
    }

    @Test
    void testGenerarTextoFactura() {
        ProductoMenu base = new ProductoMenu("Hamburguesa", 12000);
        ProductoAjustado aj = new ProductoAjustado(base);

        Ingrediente queso = new Ingrediente("Queso", 2000);
        Ingrediente pepinillos = new Ingrediente("Pepinillos", 1000);
        Ingrediente cebolla = new Ingrediente("Cebolla", 1000);

        aj.agregarIngrediente(queso);
        aj.agregarIngrediente(pepinillos);
        aj.quitarIngrediente(cebolla);

        String fac = aj.generarTextoFactura();
        assertNotNull(fac);

        assertTrue(fac.contains("Hamburguesa"), "Debe incluir el nombre del producto base");
        assertTrue(fac.contains("12000"), "Debe incluir el precio del producto base");
        assertTrue(fac.contains("+Queso"));
        assertTrue(fac.contains("2000"));
        assertTrue(fac.contains("+Pepinillos"));
        assertTrue(fac.contains("1000"));
        assertTrue(fac.contains("-Cebolla"));

        int total = 12000 + 2000 + 1000;
        assertTrue(fac.contains(Integer.toString(total)),
                   "El total debe ser base + sum(agregados)");
    }
}
