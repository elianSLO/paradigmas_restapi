package com.nu.hoteles;

import static spark.Spark.*; // Funciones principales de Spark (get, post, put, delete, port)

public class App {

	public static void main(String[] args) {

		port(8080); // Configura el puerto donde se ejecutará la API

		HotelCRUD.inicializarAPI();

		System.out.println("API REST iniciada en http://localhost:8080/api/hoteles");
	}
}
