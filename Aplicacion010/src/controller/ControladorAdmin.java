package controller;

import java.awt.event.*;
import gui.*;
import view.VentanaLogin;

public class ControladorAdmin {

	private VentanaAdmin vista;

	public ControladorAdmin(VentanaAdmin vista) {
		this.vista = vista;

		// Accion del boton Usuarios
		this.vista.btnUsu.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdminUsuarios users = new VentanaAdminUsuarios();
				users.setVisible(true);
				vista.dispose();
			}

		});

		// Accion del boton Temas
		this.vista.btnTem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				AdminTemas temas = new AdminTemas();
				temas.setVisible(true);
				vista.dispose();
			}

		});

		// Accion del boton Logout
		if (this.vista.btnLogout != null) {
			this.vista.btnLogout.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
					VentanaLogin login = new VentanaLogin();
					new LoginController(login);
					vista.dispose();
				}

			});
		}
	}

}
