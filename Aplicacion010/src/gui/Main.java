package gui;

import controller.*;

public class Main {

	public static void main(String[] args) {

		VentanaAdmin login = new VentanaAdmin();

		new ControladorAdmin(login);

	}

}
