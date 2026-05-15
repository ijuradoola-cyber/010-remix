package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import dao.UsuarioDAO;
import view.VentanaLogin;
import gui.*;
import model.Usuario;

/**
 * Clase que controla las funcionalidades de la ventana LoginController. Permite
 * que los usuarios se logueen y los dirige a una pantalla u otra según su rol.
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class LoginController implements ActionListener {

	/**
	 * Ventana de login
	 */
	private VentanaLogin ventanaLogin;

	/**
	 * Ventana para el DAO del usuario
	 */
	private UsuarioDAO daoUsu;

	/**
	 * Constructor del controlador de VentanaLogin. Permite escuchar los eventos de
	 * la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param ventana VentanaLogin, la ventana que recibe.
	 */
	public LoginController(VentanaLogin ventana) {

		this.ventanaLogin = ventana;
		this.daoUsu = new UsuarioDAO();

		// Asociacion de botones

		this.ventanaLogin.btnOnartu.addActionListener(this);
		this.ventanaLogin.btnIrten.addActionListener(this);

		this.ventanaLogin.setVisible(true);

	}

	/**
	 * Método que verifica el usuario y su rol para hacer posible el login.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == ventanaLogin.btnOnartu) {

			String usu = ventanaLogin.jErabiltzaile.getText();
			String passwd = new String(ventanaLogin.jPasswd.getPassword());

			Usuario usuarioLogeado = daoUsu.comprobarLogin(usu, passwd);

			if (usuarioLogeado != null) {

				// Comprobacion de tipo de usuario
				if (usuarioLogeado.getRol() == 0) {

					VentanaAdmin ventanaAdmin = new VentanaAdmin();

					ventanaAdmin.setVisible(true);

					ventanaLogin.dispose();

				} else {

					MenuTrabajador ventanaTrabajador = new MenuTrabajador();

					new MenuTrabajadorController(ventanaTrabajador, usuarioLogeado);

					ventanaLogin.dispose();

				}

			} else {

				JOptionPane.showMessageDialog(ventanaLogin, "Erabiltzaile edo pasahitza okerra", "Errorea",
						JOptionPane.ERROR_MESSAGE);

			}

		}

		if (e.getSource() == ventanaLogin.btnIrten) {

			System.exit(0);

		}

	}

}
