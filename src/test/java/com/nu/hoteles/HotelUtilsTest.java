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
		// No pasamos el ID, ya que se genera automáticamente
		Hotel nuevo = new Hotel(0, "Hotel Test", "Rosario", 200.0);

		Hotel resultado = utils.agregarHotel(nuevo);

		assertNotNull(resultado, "El hotel debería haberse agregado correctamente");
		assertEquals("Hotel Test", resultado.getNombre());
		assertTrue(resultado.getId() > 0, "El ID debe asignarse automáticamente");
	}

	// Test: Intentar agregar un hotel duplicado (mismo nombre y ciudad)
	@Test
	void testAgregarHotelDuplicado() {
		// Primero agregamos un hotel válido
		Hotel original = new Hotel(0, "Hotel Repetido", "Buenos Aires", 300.0);
		utils.agregarHotel(original);

		// Intentamos agregar otro hotel con mismo nombre y ciudad
		Hotel duplicado = new Hotel(0, "Hotel Repetido", "Buenos Aires", 400.0);
		Hotel resultado = utils.agregarHotel(duplicado);

		// Debe devolver null porque ya existe uno igual
		assertNull(resultado, "No debe permitir agregar un hotel duplicado (nombre + ciudad)");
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
