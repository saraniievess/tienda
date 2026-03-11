package tienda;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ProductoTest {

	@Test
	void test() {
		Producto producto = new Producto("Camiseta", 20);
		assertEquals("Camiseta", producto.getNombre());
		assertEquals(20, producto.getPrecio());
		
		producto.setNombre("Pantalón");
		producto.setPrecio(30);
		
		assertEquals("Pantalón", producto.getNombre());
		assertEquals(30, producto.getPrecio());
		
		producto.setPrecio(-10);
		
		assertThrows(IllegalArgumentException.class, () -> {
			producto.setPrecio(-10);
		});
		}

}
