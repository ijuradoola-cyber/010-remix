package controller;

import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import gui.*;
import model.Tema;
import dao.*;

/**
 * Clase que controla las funcionalidades de la ventana EliminarTema.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddTema</li>
 * <li>Navegar a la ventana EditarTema</li>
 * <li>Navegar a la ventana EliminarTema</li>
 * <li>Navegar a la ventana AdminTemas</li>
 * <li>Eliminar temas</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorEliminarTema {

	/**
	 * Ventana para eliminar temas
	 */
	private VentanaEliminarTema vista;

	/**
	 * DAO del tema
	 */
	private TemaDAO temaDAO;

	/**
	 * Constructor del controlador de EliminarTema. Permite escuchar los eventos de
	 * la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista EliminarTema, la ventana que recibe.
	 */
	public ControladorEliminarTema(VentanaEliminarTema vista) {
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
				eliminarTema();
			}

		});
	}

	/**
	 * Método que recoge información para llamar al DAO y eliminar un tema.
	 */
	private void eliminarTema() {
		boolean yes = true, nomAurkitua = false;
		String nombre = vista.textTema.getText();

		if (nombre.trim().isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Hutsunea bete", "Akatsa", JOptionPane.ERROR_MESSAGE);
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
				JOptionPane.showMessageDialog(vista, "Izen ezezaguna", "Akatsa", JOptionPane.ERROR_MESSAGE);
				yes = false;
			}
		}

		if (yes) {
			int num = temaDAO.eliminarTema(nombre);

			if (num == 0) {
				JOptionPane.showMessageDialog(vista, "Gaia ezabatu egin da", "Informazioa",
						JOptionPane.INFORMATION_MESSAGE);
			}
			
			if (num == 1) {
				JOptionPane.showMessageDialog(vista, "Ezin izan da gaia ezabatu, kontsultekin lotuta dago",
						"Informazioa", JOptionPane.INFORMATION_MESSAGE);
			}
			
			if(num == 2) {
				JOptionPane.showMessageDialog(vista, "Ezin izan da gaia ezabatu", "Akatsa",
						JOptionPane.ERROR_MESSAGE);
			}
		}

	}

}
