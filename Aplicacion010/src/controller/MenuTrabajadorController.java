package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import dao.ConsultaDAO;
import dao.TemaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorTramiteak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorKontzultak;
import model.Usuario;
import view.VentanaLogin;

/**
 * Clase que controla las funcionalidades de la ventana MenuTrabajador. Permite
 * navegar por el menú de trabajadores.
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class MenuTrabajadorController implements ActionListener {

	/**
	 * Ventana del menú del trabajador
	 */
	private MenuTrabajador vt;

	/**
	 * DAO de las consultas
	 */
	private ConsultaDAO daoCons;
	/**
	 * DAO de los temas
	 */
	private TemaDAO daoTema;
	/**
	 * Clase usuario
	 */
	private Usuario usuarioLogeado;

	/**
	 * Constructor del controlador de MenuTrabajador. Permite escuchar los eventos
	 * de la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param ventana MenuTrabajador, la ventana que recibe.
	 */
	public MenuTrabajadorController(MenuTrabajador ventana, Usuario usuarioLogeado) {

		this.vt = ventana;
		this.daoCons = new ConsultaDAO();
		this.daoTema = new TemaDAO();
		this.usuarioLogeado = usuarioLogeado;

		// Asociacion botones a ActionListener

		this.vt.btnTramiteak.addActionListener(this);
		this.vt.btnInformazioa.addActionListener(this);
		this.vt.btnBesteS.addActionListener(this);
		this.vt.btnKontzultak.addActionListener(this);
		this.vt.btnAtzera.addActionListener(this);
		this.vt.btnIrten.addActionListener(this);

		this.vt.setVisible(true);

	}

	/**
	 * Escucha los eventos y actúa según cuál se accione.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		// Boton tramiteak

		if (e.getSource() == vt.btnTramiteak) {

			TrabajadorTramiteak tramiteak = new TrabajadorTramiteak();
			new TrabajadorViewController(tramiteak, usuarioLogeado);
			vt.dispose();

		}

		// Boton informazioa

		if (e.getSource() == vt.btnInformazioa) {

			TrabajadorInformazioa info = new TrabajadorInformazioa();
			new TrabajadorViewController(info, usuarioLogeado);
			vt.dispose();

		}

		// Boton beste sailak

		if (e.getSource() == vt.btnBesteS) {

			TrabajadorBesteSailak sailak = new TrabajadorBesteSailak();
			new TrabajadorViewController(sailak, usuarioLogeado);
			vt.dispose();

		}

		// Boton kontzultak

		if (e.getSource() == vt.btnKontzultak) {

			TrabajadorKontzultak kontzultak = new TrabajadorKontzultak();
			new KontzultakController(kontzultak, usuarioLogeado);
			vt.dispose();

		}

		// Boton atzera

		if (e.getSource() == vt.btnAtzera) {

			VentanaLogin ventanaLogin = new VentanaLogin();

			new LoginController(ventanaLogin);

			vt.dispose();

		}

		// Boton irten

		if (e.getSource() == vt.btnIrten) {

			System.exit(0);

		}

	}

}
