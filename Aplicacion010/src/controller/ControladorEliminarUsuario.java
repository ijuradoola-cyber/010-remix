package controller;

import java.awt.event.*;
import gui.*;
import view.VentanaLogin;
import dao.*;

public class ControladorEliminarUsuario {

	private VentanaEliminarUsuario vista;
	private UsuarioDAO usuarioDAO;

	public ControladorEliminarUsuario(VentanaEliminarUsuario vista) {
		this.vista = vista;
		this.usuarioDAO = new UsuarioDAO();

		// Accion del boton btnAdd
		this.vista.btnAdd.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAddUsuario crear = new VentanaAddUsuario();
				crear.setVisible(true);
				vista.dispose();
			}

		});

		// Accion del boton btnAld
		this.vista.btnAld.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaEditarUsuario editar = new VentanaEditarUsuario();
				editar.setVisible(true);
				vista.dispose();
			}

		});

		// Accion del boton btnEzbt
		this.vista.btnEzbt.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaEliminarUsuario eliminar = new VentanaEliminarUsuario();
				eliminar.setVisible(true);
				vista.dispose();
			}

		});

		// Accion del boton btnLog
		this.vista.btnLog.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaLogin login = new VentanaLogin();
				new LoginController(login);
				vista.dispose();
			}

		});

		// Accion del boton btnAtz
		this.vista.btnAtz.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdmin admin = new VentanaAdmin();
				admin.setVisible(true);
				vista.dispose();
			}

		});

		// Accion del boton btnGorde
		this.vista.btnGorde.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarUsuario();
			}

		});
	}

	private void eliminarUsuario() {
		String nan = vista.textNan.getText();

		usuarioDAO.eliminarUsuario(nan);
	}
}
