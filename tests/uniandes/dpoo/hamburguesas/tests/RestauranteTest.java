package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.HamburguesaException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest {

    private Restaurante nuevoRestauranteCargado() throws IOException, HamburguesaException {
        Restaurante r = new Restaurante();
        r.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );
        return r;
    }

    @BeforeEach
    void asegurarCarpetaFacturas() {
        File carpeta = new File("./facturas/");
        if (!carpeta.exists()) carpeta.mkdirs();
    }

    @Test
    void testCargaDatos() throws Exception {
        Restaurante r = nuevoRestauranteCargado();
        assertNotNull(r.getIngredientes());
        assertNotNull(r.getMenuBase());
        assertNotNull(r.getMenuCombos());

        assertFalse(r.getIngredientes().isEmpty(), "Ingredientes no deben estar vacíos");
        assertFalse(r.getMenuBase().isEmpty(), "Menú base no debe estar vacío");
        assertFalse(r.getMenuCombos().isEmpty(), "Menú combos no debe estar vacío");
    }

    @Test
    void testFlujoCompletoCierreFactura() throws Exception {
        Restaurante r = nuevoRestauranteCargado();

        r.iniciarPedido("Ana", "Calle 45");
        assertNotNull(r.getPedidoEnCurso(), "Debe existir un pedido en curso");

        ProductoMenu alguno = r.getMenuBase().get(0);
        r.getPedidoEnCurso().agregarProducto(alguno);
        
        int id = r.getPedidoEnCurso().getIdPedido();
        File esperado = new File("./facturas/factura_" + id + ".txt");
        if (esperado.exists()) esperado.delete(); 
        r.cerrarYGuardarPedido();

        assertTrue(esperado.exists(), "Debe crearse la factura en './facturas/factura_" + id + ".txt'");
        assertNull(r.getPedidoEnCurso(), "Después de cerrar, no debe haber pedido en curso");
    }

    @Test
    void testYaHayPedidoEnCurso() throws Exception {
        Restaurante r = nuevoRestauranteCargado();
        r.iniciarPedido("Ana", "Calle 45");

        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {r.iniciarPedido("Beto", "Calle 9");
        });
    }

    @Test
    void testNoHayPedidoAlCerrar() throws Exception {
        Restaurante r = nuevoRestauranteCargado();
        assertThrows(NoHayPedidoEnCursoException.class, () -> {r.cerrarYGuardarPedido();
        });
    }
}

