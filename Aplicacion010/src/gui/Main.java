package gui;

import controller.*;

public class Main {

	public static void main(String[] args) {

		VentanaLogin login = new VentanaLogin();

		new LoginController(login);

	}

}
