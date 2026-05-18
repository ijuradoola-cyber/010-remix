package controller;

import java.awt.event.*;
import gui.*;
import model.*;
import dao.*;

/**
 * Clase que controla las funcionalidades de la ventana EditarUsuario.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddUsuario</li>
 * <li>Navegar a la ventana EditarUsuario</li>
 * <li>Navegar a la ventana EliminarUsuario</li>
 * <li>Navegar a la ventana Login</li>
 * <li>Navegar a la ventana Admin</li>
 * <li>Editar usuarios</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorEditarUsuario {

	/**
	 * Ventana para editar usuarios
	 */
	private VentanaEditarUsuario vista;

	/**
	 * DAO del usuario
	 */
	private UsuarioDAO usuarioDAO;

	/**
	 * Constructor del controlador de EditarUsuario. Permite escuchar los eventos de
	 * la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaEditarUsuario, la ventana que recibe.
	 */
	public ControladorEditarUsuario(VentanaEditarUsuario vista) {
		this.vista = vista;
		this.usuarioDAO = new UsuarioDAO();

		// Accion del boton btnAdd
		this.vista.btnAdd.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAddUsuario crear = new VentanaAddUsuario();
				new ControladorAddUsuario(crear);
				vista.dispose();
			}

		});

		// Accion del boton btnAld
		this.vista.btnAld.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaEditarUsuario editar = new VentanaEditarUsuario();
				new ControladorEditarUsuario(editar);
				vista.dispose();
			}

		});

		// Accion del boton btnEzbt
		this.vista.btnEzbt.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaEliminarUsuario eliminar = new VentanaEliminarUsuario();
				new ControladorEliminarUsuario(eliminar);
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
				new ControladorAdmin(admin);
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

	/**
	 * Método que recoge información para llamar al DAO y modificar un usuario.
	 */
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
