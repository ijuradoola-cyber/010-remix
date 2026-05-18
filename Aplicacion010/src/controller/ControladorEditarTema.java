package controller;

import java.awt.event.*;
import gui.*;
import dao.*;

/**
 * Clase que controla las funcionalidades de la ventana EditarTema.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddTema</li>
 * <li>Navegar a la ventana EditarTema</li>
 * <li>Navegar a la ventana EliminarTema</li>
 * <li>Navegar a la ventana AdminTemas</li>
 * <li>Editar temas</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorEditarTema {

	/**
	 * Ventana para editar temas
	 */
	private VentanaEditarTema vista;

	/**
	 * DAO del tema
	 */
	private TemaDAO temaDAO;

	/**
	 * Constructor del controlador de EditarTema. Permite escuchar los eventos de la
	 * ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista EditarTema, la ventana que recibe.
	 */
	public ControladorEditarTema(VentanaEditarTema vista) {
		this.vista = vista;
		this.temaDAO = new TemaDAO();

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
				VentanaAdminTemas temas = new VentanaAdminTemas();
				new ControladorAdminTemas(temas);
				vista.dispose();
			}

		});

		// Accion del boton btnGorde
		this.vista.btnGorde.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				editarTema();
			}

		});
	}

	/**
	 * Método que recoge información para llamar al DAO y modificar un tema.
	 */
	private void editarTema() {
		String[] datos = new String[2];
		datos[0] = vista.textOld.getText();
		datos[1] = vista.textNew.getText();

		temaDAO.modificarTema(datos);
	}

}
