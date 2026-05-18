package controller;

import java.awt.event.*;
import gui.*;

/**
 * Clase que controla las funcionalidades de la ventana AdminTemas.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddTema</li>
 * <li>Navegar a la ventana EditarTema</li>
 * <li>Navegar a la ventana EliminarTema</li>
 * <li>Navegar a la ventana Admin</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorAdminTemas {

	/**
	 * Ventana para administrar el menú de gestión de temas
	 */
	private VentanaAdminTemas vista;

	/**
	 * Constructor del controlador de AdminTemas. Permite escuchar los eventos de la
	 * ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaAdminTemas, la ventana que recibe.
	 */
	public ControladorAdminTemas(VentanaAdminTemas vista) {
		this.vista = vista;

		// Accion del boton btnAdd
		this.vista.btnAdd.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAddTema crear = new VentanaAddTema();
				new ControladorAddTema(crear);
				vista.dispose();
			}

		});

		// Accion del boton btnAld
		this.vista.btnAld.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaEditarTema editar = new VentanaEditarTema();
				new ControladorEditarTema(editar);
				vista.dispose();
			}

		});

		// Accion del boton btnEzbt
		this.vista.btnEzbt.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaEliminarTema eliminar = new VentanaEliminarTema();
				new ControladorEliminarTema(eliminar);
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
	}

}