package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import gui.VentanaLogin;
import model.Usuario;

/**
 * Clase que controla las funcionalidades de la ventana TrabajadorInformazioa.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana de tramites "Tramiteak"</li>
 * <li>Navegar a la ventana de otros departamentos "Beste Sailak"</li>
 * <li>Navegar a la ventana de consultas "Kontzultak"</li>
 * <li>Volver al menu principal del trabajador</li>
 * <li>Volver al login</li>
 * </ul>
 * 
 * @author Unax
 * @version 1.1
 * @since 18-05-2026
 */
public class InformazioaController implements ActionListener {

	/**
	 * Ventana que se emplea
	 */
	private TrabajadorInformazioa infoV;

	/**
	 * Usuario que ha iniciado sesion
	 */
	private Usuario usuarioLogeado;

	/**
	 * Constructor del controller de Informazioa. Permite a los botones estar en escucha y ser llamado en otros lugares.
	 * 
	 * @param ventana Ventana empleada en el controller
	 * @param usuarioLogeado Usuario que ha iniciado sesion
	 */
	public InformazioaController(TrabajadorInformazioa ventana, Usuario usuarioLogeado) {

		this.infoV = ventana;
		this.usuarioLogeado = usuarioLogeado;

		this.infoV.btnTramiteak.addActionListener(this);
		this.infoV.btnInformazioa.addActionListener(this);
		this.infoV.btnBesteS.addActionListener(this);
		this.infoV.btnKontzultak.addActionListener(this);
		this.infoV.btnAtzera.addActionListener(this);
		this.infoV.btnIrten.addActionListener(this);

		this.infoV.setVisible(true);

	}

	/**
	 * Detecta que boton ha sido pulsado y se realiza una accion diferente en base a eso.
	 * 
	 * @param e Es la accion que ha ocurrido
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == infoV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();

			new TramiteakController(ventanaTramiteak, usuarioLogeado);

			infoV.dispose();

		}

		if (e.getSource() == infoV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();

			new InformazioaController(ventanaInfo, usuarioLogeado);

			infoV.dispose();

		}

		if (e.getSource() == infoV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();

			new BesteSailakController(ventanaBesteS, usuarioLogeado);

			infoV.dispose();

		}

		if (e.getSource() == infoV.btnKontzultak) {

			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();

			new KontzultakController(ventanaKontzultak, usuarioLogeado);

			infoV.dispose();

		}

		if (e.getSource() == infoV.btnAtzera) {

			MenuTrabajador ventanaTrabajador = new MenuTrabajador();

			new MenuTrabajadorController(ventanaTrabajador, usuarioLogeado);

			infoV.dispose();

		}

		if (e.getSource() == infoV.btnIrten) {

			VentanaLogin ventanaLogin = new VentanaLogin();

			new LoginController(ventanaLogin);

			infoV.dispose();

		}

	}

}
