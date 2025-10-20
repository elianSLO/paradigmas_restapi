package com.nu.hoteles;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HotelUtilsTest {

	private HotelUtils utils;

	@BeforeEach
	void setUp() {
		utils = new HotelUtils();
	}

	// Test: Agregar un hotel nuevo
	@Test
	void testAgregarHotelNuevo() {
		Hotel nuevo = new Hotel(10, "Hotel Test", "Rosario", 200.0);
		Hotel resultado = utils.agregarHotel(nuevo);
		assertNotNull(resultado); // se debe agregar correctamente
		assertEquals("Hotel Test", resultado.getNombre());
	}

	// Test: Intentar agregar un hotel con ID repetido
	@Test
	void testAgregarHotelDuplicado() {
		Hotel duplicado = new Hotel(1, "Hotel Repetido", "Buenos Aires", 300.0);
		Hotel resultado = utils.agregarHotel(duplicado);
		assertNull(resultado); // debe devolver null porque el ID ya existe
	}

	// Test: Actualizar los datos de un hotel existente
	@Test
	void testActualizarHotel() {
		Hotel nuevosDatos = new Hotel(0, "Hotel Actualizado", "Córdoba", 250.0);
		Hotel actualizado = utils.actualizarHotel(1, nuevosDatos);
		assertNotNull(actualizado);
		assertEquals("Hotel Actualizado", actualizado.getNombre());
		assertEquals("Córdoba", actualizado.getCiudad());
	}

	// Test: Eliminar un hotel existente
	@Test
	void testEliminarHotel() {
		boolean eliminado = utils.eliminarHotel(1);
		assertTrue(eliminado); // debe eliminarse correctamente
		assertNull(utils.buscarPorId(1)); // ya no debería existir
	}
}
