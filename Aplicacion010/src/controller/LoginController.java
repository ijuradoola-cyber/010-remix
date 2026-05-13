package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import dao.UsuarioDAO;
import view.VentanaLogin;
import gui.*;
import model.Usuario;

public class LoginController implements ActionListener {

	private VentanaLogin ventanaLogin;
	private UsuarioDAO daoUsu;

	public LoginController(VentanaLogin ventana) {

		this.ventanaLogin = ventana;
		this.daoUsu = new UsuarioDAO();

		// Asociacion de botones

		this.ventanaLogin.btnOnartu.addActionListener(this);
		this.ventanaLogin.btnIrten.addActionListener(this);

		this.ventanaLogin.setVisible(true);

	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == ventanaLogin.btnOnartu) {

			String usu = ventanaLogin.jErabiltzaile.getText();
			String passwd = ventanaLogin.jPasswd.getText();

			Usuario usuarioLogeado = daoUsu.comprobarLogin(usu, passwd);

			if (usuarioLogeado != null) {

				System.out.println("Usuario " + usu + " ha ingreso al sistema.");

				// Comprobacion de tipo de usuario
				if (usuarioLogeado.getRol() == 0) {

					Admin ventanaAdmin = new Admin();

					ventanaAdmin.setVisible(true);

					ventanaLogin.dispose();

				} else {

					MenuTrabajador ventanaTrabajador = new MenuTrabajador();

					ventanaTrabajador.setVisible(true);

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
