package gui;

import controller.*;

/**
 * Clase principal que inicia la aplicacion
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class Main {

	public static void main(String[] args) {

		VentanaLogin login = new VentanaLogin();

		new LoginController(login);

	}

}
