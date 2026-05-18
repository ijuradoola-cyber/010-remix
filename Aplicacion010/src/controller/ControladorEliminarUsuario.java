package controller;

import java.awt.event.*;
import gui.*;
import dao.*;

/**
 * Clase que controla las funcionalidades de la ventana EliminarUsuario.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddUsuario</li>
 * <li>Navegar a la ventana EditarUsuario</li>
 * <li>Navegar a la ventana EliminarUsuario</li>
 * <li>Navegar a la ventana Login</li>
 * <li>Navegar a la ventana Admin</li>
 * <li>Eliminar usuarios</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorEliminarUsuario {

	/**
	 * Ventana para eliminar usuarios
	 */
	private VentanaEliminarUsuario vista;

	/**
	 * DAO del usuario
	 */
	private UsuarioDAO usuarioDAO;

	/**
	 * Constructor del controlador de EliminarUsuario. Permite escuchar los eventos
	 * de la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaEliminarUsuario, la ventana que recibe.
	 */
	public ControladorEliminarUsuario(VentanaEliminarUsuario vista) {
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
				eliminarUsuario();
			}

		});
	}

	/**
	 * Recoge información para llamar al DAO y eliminar un usuario
	 */
	private void eliminarUsuario() {
		String nan = vista.textNan.getText();

		usuarioDAO.eliminarUsuario(nan);
	}
}
