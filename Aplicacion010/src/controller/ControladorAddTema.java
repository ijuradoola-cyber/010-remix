package controller;

import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import gui.*;
import model.*;
import dao.*;

/**
 * Clase que controla las funcionalidades de la ventana AddTema.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddTema</li>
 * <li>Navegar a la ventana EditarTema</li>
 * <li>Navegar a la ventana EliminarTema</li>
 * <li>Navegar a la ventana AdminTemas</li>
 * <li>Añadir temas</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorAddTema {

	/**
	 * Ventana para añadir temas
	 */
	private VentanaAddTema vista;

	/**
	 * DAO del tema
	 */
	private TemaDAO temaDAO;

	/**
	 * Constructor del controlador de AddTema. Permite escuchar los eventos de la
	 * ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista AddTema, la ventana que recibe.
	 */
	public ControladorAddTema(VentanaAddTema vista) {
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
				crearTema();
			}

		});
	}

	/**
	 * Método que recoge información para llamar al DAO e insertar un tema.
	 */
	private void crearTema() {
		boolean yes = true;
		String nombre = vista.txtGaia.getText();

		if (nombre.trim().isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Hutsunea bete", "Akatsa", JOptionPane.ERROR_MESSAGE);
			yes = false;
		}

		if (yes) {
			ArrayList<Tema> lista = temaDAO.getTemasCompletos();
			for (int i = 0; i < lista.size(); i++) {
				if (nombre.equalsIgnoreCase(lista.get(i).getNombre())) {
					JOptionPane.showMessageDialog(vista, "Izen errepikatua", "Akatsa", JOptionPane.ERROR_MESSAGE);
					yes = false;
				}
			}
		}

		if (yes) {
			String codTema = temaDAO.generarCodTema();
			String tipo = vista.comboBox.getSelectedItem().toString();

			Tema t = new Tema(codTema, nombre, tipo);
			boolean bien = temaDAO.crearTema(t);

			if (bien) {
				JOptionPane.showMessageDialog(vista, "Gaia gorde egin da", "Informazioa",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(vista, "Ezin izan da gaia gorde", "Akatsa",
						JOptionPane.ERROR_MESSAGE);
			}
		}

	}

}
