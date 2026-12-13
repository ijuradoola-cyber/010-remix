package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import dao.TemaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorTramiteak;
import gui.VentanaLogin;
import gui.TrabajadorInformazioa;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorKontzultak;
import model.Usuario;

import dao.ConsultaDAO;
import dao.ExportadorExcel;

/**
 * Clase que controla las funcionalidades de la ventana MenuTrabajador. Permite
 * navegar por el menú de trabajadores. Ademas, permite generar un archivo XML
 * para exportar los registros.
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
	 * DAO de Tema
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
		this.daoTema = new TemaDAO();
		this.usuarioLogeado = usuarioLogeado;

		// Asociacion botones a ActionListener

		this.vt.btnTramiteak.addActionListener(this);
		this.vt.btnInformazioa.addActionListener(this);
		this.vt.btnBesteS.addActionListener(this);
		this.vt.btnKontzultak.addActionListener(this);
		this.vt.btnSortuExcel.addActionListener(this);
		this.vt.btnAtzera.addActionListener(this);
		this.vt.btnIrten.addActionListener(this);

		this.vt.setVisible(true);

	}

	/**
	 * Escucha los eventos y actúa según cuál se accione.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == vt.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();

			new TramiteakController(ventanaTramiteak, usuarioLogeado);

			vt.dispose();

		}

		if (e.getSource() == vt.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();

			new InformazioaController(ventanaInfo, usuarioLogeado);

			vt.dispose();

		}

		if (e.getSource() == vt.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();

			new BesteSailakController(ventanaBesteS, usuarioLogeado);

			vt.dispose();

		}

		if (e.getSource() == vt.btnKontzultak) {

			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();

			new KontzultakController(ventanaKontzultak, usuarioLogeado);

			vt.dispose();

		}

		if (e.getSource() == vt.btnSortuExcel) {
			exportarExcel();
		}

		if (e.getSource() == vt.btnAtzera) {

			VentanaLogin ventanaLogin = new VentanaLogin();

			new LoginController(ventanaLogin);

			vt.dispose();

		}

		if (e.getSource() == vt.btnIrten) {

			System.exit(0);

		}

	}
	
	private void exportarExcel() {

		JFileChooser selector = new JFileChooser();
		selector.setSelectedFile(new File("kontzultak.xlsx"));

		if (selector.showSaveDialog(vt) != JFileChooser.APPROVE_OPTION) {
			return;
		}

		File destino = selector.getSelectedFile();

		if (!destino.getName().toLowerCase().endsWith(".xlsx")) {
			destino = new File(destino.getParentFile(), destino.getName() + ".xlsx");
		}

		if (destino.exists() && JOptionPane.showConfirmDialog(vt, "Fitxategia badago. Gainidatzi?", "Excel",
				JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
			return;
		}

		boolean generado = new ExportadorExcel().generarExcel(new ConsultaDAO().getConsultas(),
				daoTema.getTemasCompletos(), destino);

		JOptionPane.showMessageDialog(vt,
				generado ? "Excel fitxategia zuzen sortuta" : "Ezin izan da Excel fitxategia sortu");
	}

}
