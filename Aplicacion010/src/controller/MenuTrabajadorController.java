package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import dao.TemaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorTramiteak;
import gui.VentanaLogin;
import gui.TrabajadorInformazioa;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorKontzultak;
import model.Tema;
import model.Usuario;

/**
 * Clase que controla las funcionalidades de la ventana MenuTrabajador. Permite
 * navegar por el menú de trabajadores. Ademas, permite generar un archivo XML para exportar
 * los registros.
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
		this.vt.btnSortuXML.addActionListener(this);
		this.vt.btnInportatuXML.addActionListener(this);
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
		
		if (e.getSource() == vt.btnSortuXML) {
			
			ArrayList<Tema> listaTemas = daoTema.getTemasCompletos();
			
			boolean generado = daoTema.generarXML(listaTemas);
			
			if (generado) {
				
				JOptionPane.showMessageDialog(null, "XML fitxategia zuzen sortuta");
				
			} else {
				
				JOptionPane.showMessageDialog(null, "Ezin izan da XML fitxategia sortu");
				
			}
			
		}
		
		if (e.getSource() == vt.btnInportatuXML) {
			
			/*JFileChooser fileChooser = new JFileChooser();
			 
            int resultado = fileChooser.showOpenDialog(vt);
             
            if (resultado == JFileChooser.APPROVE_OPTION) {
            	
                File fichero = fileChooser.getSelectedFile();
                boolean importado = daoTema.importarXml(fichero);
                
                if (importado) {
                	
                	JOptionPane.showMessageDialog(null, "Gaia inportatuta");
                	
                } else {
                	
                	JOptionPane.showMessageDialog(null, "Ezin izan da gaia inportatu");
                	
                }
                 
            }*/
			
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

}
