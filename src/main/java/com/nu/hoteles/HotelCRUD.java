package com.nu.hoteles;

import static spark.Spark.*; // Funciones principales de Spark (get, post, put, delete, port)
import com.google.gson.Gson; // Permite convertir objetos Java a JSON y viceversa

public class HotelCRUD {

	private static final Gson gson = new Gson();
	private static final HotelUtils servicio = new HotelUtils();

	public static void inicializarAPI() {

		// Configuracion de todos los endpoints
		after((req, res) -> res.type("application/json"));

		// Devuelve la lista completa de hoteles
		get("/api/hoteles", (req, res) -> gson.toJson(servicio.obtenerHoteles()));

		// Devuelve un hotel por ID
		get("/api/hoteles/:id", (req, res) -> {
			int id = Integer.parseInt(req.params(":id"));
			var hotel = servicio.buscarPorId(id);
			if (hotel == null) {
				res.status(404);
				return "{\"error\":\"Hotel no encontrado\"}";
			}
			return gson.toJson(hotel);
		});

		// Agrega un nuevo hotel
		post("/api/hoteles", (req, res) -> {
			res.type("application/json"); // Asegura que la respuesta sea JSON

			Hotel nuevo = gson.fromJson(req.body(), Hotel.class);

			// Validar que estén todos los datos obligatorios (sin ID)
			if (nuevo.getNombre() == null || nuevo.getCiudad() == null || nuevo.getPrecio() <= 0) {
				res.status(400);
				return "{\"error\":\"Faltan datos del hotel\"}";
			}

			// Intentar agregar (HotelUtils asigna el ID automáticamente y devuelve null si
			// ya existe)
			Hotel agregado = servicio.agregarHotel(nuevo);

			if (agregado == null) {
				res.status(409);
				return "{\"error\":\"Ya existe un hotel con esos datos\"}";
			}

			res.status(201);
			return gson.toJson(agregado);
		});

		// Actualiza un hotel existente
		put("/api/hoteles/:id", (req, res) -> {
			int id = Integer.parseInt(req.params(":id"));
			Hotel datos = gson.fromJson(req.body(), Hotel.class);
			var actualizado = servicio.actualizarHotel(id, datos);
			if (actualizado == null) {
				res.status(404);
				return "{\"error\":\"Hotel no encontrado\"}";
			}
			return gson.toJson(actualizado);
		});

		// Borra un hotel
		delete("/api/hoteles/:id", (req, res) -> {
			int id = Integer.parseInt(req.params(":id"));
			boolean ok = servicio.eliminarHotel(id);
			if (!ok) {
				res.status(404);
				return "{\"error\":\"Hotel no encontrado\"}";
			}
			return "{\"mensaje\":\"Hotel eliminado\"}";
		});
	}
}
