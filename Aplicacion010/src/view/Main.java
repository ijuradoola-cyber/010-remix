package view;

import controller.LoginController;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VentanaLogin ventanaLogin = new VentanaLogin();
		
		new LoginController(ventanaLogin);

	}

}
