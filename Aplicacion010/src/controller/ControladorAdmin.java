package controller;

import java.awt.event.*;
import gui.*;

/**
 * Clase que controla las funcionalidades de la ventana Admin.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AdminUsuarios</li>
 * <li>Navegar a la ventana AdminTemas</li>
 * <li>Navegar a la ventana AdminKontzultak</li>
 * <li>Navegar a la ventana Login</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorAdmin {

	/**
	 * Ventana de inicio del administrador.
	 */
	private VentanaAdmin vista;

	/**
	 * Constructor del controlador de Admin. Permite escuchar los eventos de la
	 * ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaAdmin, la ventana que recibe.
	 */
	public ControladorAdmin(VentanaAdmin vista) {
		this.vista = vista;

		// Accion del boton Usuarios
		this.vista.btnUsu.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdminUsuarios users = new VentanaAdminUsuarios();
				new ControladorAdminUsuarios(users);
				vista.dispose();
			}

		});

		// Accion del boton Kontzultak
		this.vista.btnKon.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdminKontzultak kon = new VentanaAdminKontzultak();
				new ControladorAdminKontzultak(kon);
				vista.dispose();
			}

		});

		// Accion del boton Temas
		this.vista.btnTem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdminTemas temas = new VentanaAdminTemas();
				new ControladorAdminTemas(temas);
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
