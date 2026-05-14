package controller;

import java.awt.event.*;
import gui.*;
import view.VentanaLogin;
import model.*;
import dao.*;

public class ControladorEditarUsuario {

	private VentanaEditarUsuario vista;
	private UsuarioDAO usuarioDAO;

	public ControladorEditarUsuario(VentanaEditarUsuario vista) {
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
				editarUsuario();
			}

		});
	}

	private void editarUsuario() {
		String item = "";

		String nan = vista.textNan.getText();
		nan = nan.toUpperCase();
		String izena = vista.textIzena.getText();
		String abizenak = vista.textAbizenak.getText();
		String username = vista.textUsername.getText();
		String pasahitza = vista.textPasahitza.getText();
		String telefonoa = vista.textTelefonoa.getText();
		String helbidea = vista.textHelbidea.getText();
		String posta = vista.textPosta.getText();
		int rol = 0;

		item = vista.comboBox.getSelectedItem().toString();

		if (item.equals("Admin")) {
			rol = 0;
		} else {
			rol = 1;
		}

		Usuario u = new Usuario(nan, izena, abizenak, username, pasahitza, telefonoa, helbidea, posta, rol);
		usuarioDAO.modificarUsuario(u);
	}
}
