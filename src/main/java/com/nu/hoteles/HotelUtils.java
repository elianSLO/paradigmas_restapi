package com.nu.hoteles;

import java.util.ArrayList;
import java.util.List;

public class HotelUtils {

	private List<Hotel> hoteles = new ArrayList<>();

	public HotelUtils() {
		hoteles.add(new Hotel(1, "Hotel Plaza", "Buenos Aires", 150.0));
		hoteles.add(new Hotel(2, "Hotel Costa", "Mar del Plata", 120.0));
		hoteles.add(new Hotel(3, "Hotel Luna", "Mendoza", 130.0));
	}

	public List<Hotel> obtenerHoteles() {
		return hoteles;
	}

	public Hotel buscarPorId(int id) {
		for (Hotel h : hoteles) {
			if (h.getId() == id)
				return h;
		}
		return null;
	}

	/*
	 * public Hotel agregarHotel(Hotel nuevo) { // Usa el método buscarPorId() para
	 * ver si ya existe un hotel con ese ID if (buscarPorId(nuevo.getId()) != null)
	 * { return null; // Ya existe un hotel con ese ID entonces no lo agrega }
	 * 
	 * hoteles.add(nuevo); return nuevo; }
	 */

	public Hotel agregarHotel(Hotel hotel) {
		// Si el hotel o sus datos minimos son nulos, devolver null
		if (hotel == null || hotel.getNombre() == null || hotel.getCiudad() == null || hotel.getPrecio() <= 0) {
			return null;
		}

		// Generar ID automaticamente
		int nuevoId = hoteles.size() + 1;
		hotel.setId(nuevoId);

		// Verificar que no haya otro con el mismo nombre y ciudad
		for (Hotel h : hoteles) {
			if (h.getNombre().equalsIgnoreCase(hotel.getNombre())
					&& h.getCiudad().equalsIgnoreCase(hotel.getCiudad())) {
				return null; // Ya existe un hotel igual
			}
		}

		hoteles.add(hotel);
		return hotel;
	}

	public Hotel actualizarHotel(int id, Hotel datosNuevos) {
		Hotel existente = buscarPorId(id);
		if (existente == null)
			return null;

		// Actualiza solo los datos que vienen distintos o no vacios
		if (datosNuevos.getNombre() != null)
			existente.setNombre(datosNuevos.getNombre());
		if (datosNuevos.getCiudad() != null)
			existente.setCiudad(datosNuevos.getCiudad());
		if (datosNuevos.getPrecio() > 0)
			existente.setPrecio(datosNuevos.getPrecio());

		return existente;
	}

	public boolean eliminarHotel(int id) {
		Hotel h = buscarPorId(id);
		if (h != null) {
			hoteles.remove(h);
			return true;
		}
		return false;
	}
}
