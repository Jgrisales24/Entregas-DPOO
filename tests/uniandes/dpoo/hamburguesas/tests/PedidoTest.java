package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;


public class PedidoTest {

    private static final double IVA = 0.19;

    private Pedido nuevoPedidoBasico() {
        return new Pedido("Cliente Test", "Calle 123");
    }

    @Test
    void testTotales() {
        Pedido p = nuevoPedidoBasico();
        p.agregarProducto(new ProductoMenu("Item1", 10000));
        p.agregarProducto(new ProductoMenu("Item2", 5000));

        int netoEsperado = 10000 + 5000;
        int ivaEsperado = (int) (netoEsperado * IVA); 
        int totalEsperado = netoEsperado + ivaEsperado;

        assertEquals(totalEsperado, p.getPrecioTotalPedido(), "Total debe ser neto + IVA");
    }

    @Test
    void testGenerarTextoFacturaContenido() {
        Pedido p = nuevoPedidoBasico();
        p.agregarProducto(new ProductoMenu("Hamburguesa", 12000));
        p.agregarProducto(new ProductoMenu("Papas", 6000));

        String fac = p.generarTextoFactura();
        assertNotNull(fac);
        assertTrue(fac.contains("Cliente: Cliente Test"));
        assertTrue(fac.contains("Dirección: Calle 123"));
        assertTrue(fac.contains("----------------"));
        assertTrue(fac.contains("Hamburguesa"));
        assertTrue(fac.contains("Papas"));
        assertTrue(fac.contains("12000"));
        assertTrue(fac.contains("6000"));

        int neto = 12000 + 6000;
        int iva = (int) (neto * IVA);
        int total = neto + iva;

        assertTrue(fac.contains("Precio Neto:  " + neto));
        assertTrue(fac.contains("IVA:          " + iva));
        assertTrue(fac.contains("Precio Total: " + total));
    }

    @Test
    void testGuardarFactura(@TempDir java.nio.file.Path tmp) throws IOException {
        Pedido p = nuevoPedidoBasico();
        p.agregarProducto(new ProductoMenu("Gaseosa", 5000));

        File destino = tmp.resolve("factura_test.txt").toFile();
        p.guardarFactura(destino);

        assertTrue(destino.exists(), "Debe crear el archivo de factura");

        String disco = Files.readString(destino.toPath(), StandardCharsets.UTF_8);

        assertTrue(disco.contains("Cliente: Cliente Test"));
        assertTrue(disco.contains("Dirección: Calle 123"));
        assertTrue(disco.contains("Gaseosa"));
        assertTrue(disco.contains("5000"));

        int neto = 5000;
        int iva = (int) (neto * IVA);
        int total = neto + iva;
        assertTrue(disco.contains("Precio Neto:  " + neto));
        assertTrue(disco.contains("IVA:          " + iva));
        assertTrue(disco.contains("Precio Total: " + total));
    }

    @Test
    void testIdPedidoCreciente() {
        Pedido p1 = new Pedido("A", "Dir A");
        Pedido p2 = new Pedido("B", "Dir B");
        assertTrue(p2.getIdPedido() > p1.getIdPedido(),
                "El id del segundo pedido debe ser mayor que el del primero");
    }

    @Test
    void testGetNombreCliente() {
        Pedido p = new Pedido("Ana", "Calle 45");
        assertEquals("Ana", p.getNombreCliente());
    }
}
