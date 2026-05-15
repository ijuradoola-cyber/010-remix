package controller;

import java.awt.event.*;
import gui.*;
import view.VentanaLogin;

/**
 * Clase que controla las funcionalidades de la ventana AdminUsuarios.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddUsuario</li>
 * <li>Navegar a la ventana EditarUsuario</li>
 * <li>Navegar a la ventana EliminarUsuario</li>
 * <li>Navegar a la ventana Login</li>
 * <li>Navegar a la ventana Admin</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorAdminUsuarios {

	/**
	 * Ventana para administrar el menú de gestión de usuarios
	 */
	private VentanaAdminUsuarios vista;

	/**
	 * Constructor del controlador de AdminUsuarios. Permite escuchar los eventos de
	 * la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaAdminUsuarios, la ventana que recibe.
	 */
	public ControladorAdminUsuarios(VentanaAdminUsuarios vista) {
		this.vista = vista;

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
	}

}
