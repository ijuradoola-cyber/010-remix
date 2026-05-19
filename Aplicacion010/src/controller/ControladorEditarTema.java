package controller;

import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import gui.*;
import model.Tema;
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
		boolean yes = true, nomAurkitua = false;

		String nombre = vista.textOld.getText();
		String nombreN = vista.textNew.getText();

		if (nombre.trim().isEmpty() || nombreN.trim().isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Eremu guztiak bete", "Akatsa", JOptionPane.ERROR_MESSAGE);
			yes = false;
		}

		if (yes) {
			ArrayList<Tema> lista = temaDAO.getTemasCompletos();

			for (int i = 0; i < lista.size(); i++) {
				if (nombre.equalsIgnoreCase(lista.get(i).getNombre())) {
					nomAurkitua = true;
					break;
				}
			}

			if (!nomAurkitua) {
				JOptionPane.showMessageDialog(vista, "Izen zahar ezezaguna", "Akatsa", JOptionPane.ERROR_MESSAGE);
				yes = false;
			}

			for (int i = 0; i < lista.size(); i++) {
				if (nombreN.equalsIgnoreCase(lista.get(i).getNombre())) {
					JOptionPane.showMessageDialog(vista, "Izen barria errepikatuta dago", "Akatsa",
							JOptionPane.ERROR_MESSAGE);
					yes = false;
					break;
				}
			}
		}

		if (yes) {
			String[] datos = new String[2];
			datos[0] = nombre;
			datos[1] = nombreN;

			boolean bien = temaDAO.modificarTema(datos);

			if (bien) {
				JOptionPane.showMessageDialog(vista, "Gaia aldatu egin da", "Informazioa",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(vista, "Ezin izan da gaia aldatu", "Akatsa", JOptionPane.ERROR_MESSAGE);
			}
		}

	}

}
