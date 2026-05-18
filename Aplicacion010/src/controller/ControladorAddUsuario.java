package controller;

import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import gui.*;
import model.*;
import dao.*;

/**
 * Clase que controla las funcionalidades de la ventana AddUsuario.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana AddUsuario</li>
 * <li>Navegar a la ventana EditarUsuario</li>
 * <li>Navegar a la ventana EliminarUsuario</li>
 * <li>Navegar a la ventana Login</li>
 * <li>Navegar a la ventana Admin</li>
 * <li>Añadir usuarios</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class ControladorAddUsuario {

	/**
	 * Ventana para añadir usuarios
	 */
	private VentanaAddUsuario vista;

	/**
	 * DAO del usuario
	 */
	private UsuarioDAO usuarioDAO;

	/**
	 * Constructor del controlador de AddUsuario. Permite escuchar los eventos de la
	 * ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaAddUsuario, la ventana que recibe.
	 */
	public ControladorAddUsuario(VentanaAddUsuario vista) {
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
				crearUsuario();
			}

		});
	}

	/**
	 * Método que recoge información para llamar al DAO e insertar un usuario.
	 */
	private void crearUsuario() {
		boolean yes = true;
		String nan = vista.textNan.getText();
		nan = nan.toUpperCase();
		String izena = vista.textIzena.getText();
		String abizenak = vista.textAbizenak.getText();
		String username = vista.textUsername.getText();
		String pasahitza = vista.textPasahitza.getText();
		String telefonoa = vista.textTelefonoa.getText();
		String helbidea = vista.textHelbidea.getText();
		String posta = vista.textPosta.getText();

		if (nan.trim().isEmpty() || izena.trim().isEmpty() || abizenak.trim().isEmpty() || username.trim().isEmpty()
				|| pasahitza.trim().isEmpty() || telefonoa.trim().isEmpty() || helbidea.trim().isEmpty()
				|| posta.trim().isEmpty()) {
			JOptionPane.showMessageDialog(vista, "Eremu guztiak bete", "Akatsa", JOptionPane.ERROR_MESSAGE);
			yes = false;
		}

		if (yes) {
			if (!posta.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
				JOptionPane.showMessageDialog(vista, "Posta formatu okerra (adibidea@email.com)", "Akatsa",
						JOptionPane.ERROR_MESSAGE);
				yes = false;
			}
		}

		if (yes) {
			if (!nan.matches("^[0-9]{8}[a-zA-Z]$")) {
				JOptionPane.showMessageDialog(vista, "NAN formatu okerra (12345678A)", "Akatsa",
						JOptionPane.ERROR_MESSAGE);
				yes = false;
			}
		}

		ArrayList<Usuario> lista = usuarioDAO.getUsuarios();

		if (yes) {
			for (int i = 0; i < lista.size(); i++) {
				if (nan.equalsIgnoreCase(lista.get(i).getDni())) {
					JOptionPane.showMessageDialog(vista, "NAN errepikatua", "Akatsa", JOptionPane.ERROR_MESSAGE);
					yes = false;
					break;
				}
				if (username.equalsIgnoreCase(lista.get(i).getUsername())) {
					JOptionPane.showMessageDialog(vista, "Erabiltzaile izen errepikatua", "Akatsa",
							JOptionPane.ERROR_MESSAGE);
					yes = false;
					break;
				}
				if (posta.equalsIgnoreCase(lista.get(i).getCorreo())) {
					JOptionPane.showMessageDialog(vista, "Posta errepikatua", "Akatsa", JOptionPane.ERROR_MESSAGE);
					yes = false;
					break;
				}
			}
		}

		if (yes) {
			String item = "";

			int rol = 0;

			item = vista.comboBox.getSelectedItem().toString();

			if (item.equals("Admin")) {
				rol = 0;
			} else {
				rol = 1;
			}

			Usuario u = new Usuario(nan, izena, abizenak, username, pasahitza, telefonoa, helbidea, posta, rol);
			boolean bien = usuarioDAO.crearUsuario(u);

			if (bien) {
				JOptionPane.showMessageDialog(vista, "Erabiltzailea gorde egin da", "Informazioa",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(vista, "Ezin izan da erabiltzailea gorde", "Akatsa",
						JOptionPane.ERROR_MESSAGE);
			}
		}

	}

}
