package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import model.Usuario;
import view.VentanaLogin;

/**
 * Kontroladore generikoa langilearen azpileihoentzat.
 * Alboko barrako nabigazioa kudeatzen du.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class TrabajadorViewController implements ActionListener {

	private JFrame vista;
	private Usuario usuarioLogeado;

	// Botoiak (azpileiho guztiek izen berdinak dituzte)
	private JButton btnTramiteak;
	private JButton btnInformazioa;
	private JButton btnBesteS;
	private JButton btnKontzultak;
	private JButton btnAtzera;
	private JButton btnIrten;

	public TrabajadorViewController(TrabajadorTramiteak ventana, Usuario usuario) {
		this.vista = ventana;
		this.usuarioLogeado = usuario;
		this.btnTramiteak = ventana.btnTramiteak;
		this.btnInformazioa = ventana.btnInformazioa;
		this.btnBesteS = ventana.btnBesteS;
		this.btnKontzultak = ventana.btnKontzultak;
		this.btnAtzera = ventana.btnAtzera;
		this.btnIrten = ventana.btnIrten;
		registrarListeners();
		ventana.setVisible(true);
	}

	public TrabajadorViewController(TrabajadorInformazioa ventana, Usuario usuario) {
		this.vista = ventana;
		this.usuarioLogeado = usuario;
		this.btnTramiteak = ventana.btnTramiteak;
		this.btnInformazioa = ventana.btnInformazioa;
		this.btnBesteS = ventana.btnBesteS;
		this.btnKontzultak = ventana.btnKontzultak;
		this.btnAtzera = ventana.btnAtzera;
		this.btnIrten = ventana.btnIrten;
		registrarListeners();
		ventana.setVisible(true);
	}

	public TrabajadorViewController(TrabajadorBesteSailak ventana, Usuario usuario) {
		this.vista = ventana;
		this.usuarioLogeado = usuario;
		this.btnTramiteak = ventana.btnTramiteak;
		this.btnInformazioa = ventana.btnInformazioa;
		this.btnBesteS = ventana.btnBesteS;
		this.btnKontzultak = ventana.btnKontzultak;
		this.btnAtzera = ventana.btnAtzera;
		this.btnIrten = ventana.btnIrten;
		registrarListeners();
		ventana.setVisible(true);
	}

	public TrabajadorViewController(TrabajadorKontzultak ventana, Usuario usuario) {
		this.vista = ventana;
		this.usuarioLogeado = usuario;
		this.btnTramiteak = ventana.btnTramiteak;
		this.btnInformazioa = ventana.btnInformazioa;
		this.btnBesteS = ventana.btnBesteS;
		this.btnKontzultak = ventana.btnKontzultak;
		this.btnAtzera = ventana.btnAtzera;
		this.btnIrten = ventana.btnIrten;
		registrarListeners();
		ventana.setVisible(true);
	}

	private void registrarListeners() {
		btnTramiteak.addActionListener(this);
		btnInformazioa.addActionListener(this);
		btnBesteS.addActionListener(this);
		btnKontzultak.addActionListener(this);
		btnAtzera.addActionListener(this);
		btnIrten.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == btnTramiteak) {
			TrabajadorTramiteak tramiteak = new TrabajadorTramiteak();
			new TrabajadorViewController(tramiteak, usuarioLogeado);
			vista.dispose();
		}

		if (e.getSource() == btnInformazioa) {
			TrabajadorInformazioa info = new TrabajadorInformazioa();
			new TrabajadorViewController(info, usuarioLogeado);
			vista.dispose();
		}

		if (e.getSource() == btnBesteS) {
			TrabajadorBesteSailak sailak = new TrabajadorBesteSailak();
			new TrabajadorViewController(sailak, usuarioLogeado);
			vista.dispose();
		}

		if (e.getSource() == btnKontzultak) {
			TrabajadorKontzultak kontzultak = new TrabajadorKontzultak();
			new TrabajadorViewController(kontzultak, usuarioLogeado);
			vista.dispose();
		}

		if (e.getSource() == btnAtzera) {
			MenuTrabajador menu = new MenuTrabajador();
			new MenuTrabajadorController(menu, usuarioLogeado);
			vista.dispose();
		}

		if (e.getSource() == btnIrten) {
			VentanaLogin login = new VentanaLogin();
			new LoginController(login);
			vista.dispose();
		}

	}

}
