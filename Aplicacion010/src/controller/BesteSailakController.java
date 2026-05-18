package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import dao.ConsultaDAO;
import dao.TemaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import gui.VentanaLogin;
import model.Consulta;
import model.Tema;
import model.Usuario;

/**
 * Clase que controla las funcionalidades de la ventana TrabajadorBesteSailak.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana de tramites "Tramiteak"</li>
 * <li>Navegar a la ventana de informacion "Informazioa"</li>
 * <li>Navegar a la ventana de consultas "Kontzultak"</li>
 * <li>Crear un registro de una llamada de otros departamentos "Beste Sailak"</li>
 * <li>Volver al menu principal del trabajador</li>
 * <li>Volver al login</li>
 * </ul>
 * 
 * @author Unax
 * @version 1.1
 * @since 18-05-2026
 */
public class BesteSailakController implements ActionListener {

	/**
	 * Ventana empleada
	 */
	private TrabajadorBesteSailak besteV;

	/**
	 * DAO de Tema
	 */
	private TemaDAO daoTema;
	/**
	 * DAO de Consulta
	 */
	private ConsultaDAO daoCons;

	/**
	 * Usuario que ha iniciado sesion
	 */
	private Usuario usuarioLogeado;

	/**
	 * Constructor del controller de Beste Sailak. Permite a los botones estar en escucha y ser llamado en otros lugares.
	 * 
	 * @param ventana Ventana empleada en el controller
	 * @param usuarioLogeado Usuario que ha iniciado sesion
	 */
	public BesteSailakController(TrabajadorBesteSailak ventana, Usuario usuarioLogeado) {

		this.besteV = ventana;
		this.daoTema = new TemaDAO();
		this.daoCons = new ConsultaDAO();
		this.usuarioLogeado = usuarioLogeado;

		this.besteV.btnTramiteak.addActionListener(this);
		this.besteV.btnInformazioa.addActionListener(this);
		this.besteV.btnBesteS.addActionListener(this);
		this.besteV.btnKontzultak.addActionListener(this);
		this.besteV.btnGorde.addActionListener(this);
		this.besteV.btnAtzera.addActionListener(this);
		this.besteV.btnIrten.addActionListener(this);

		this.besteV.setVisible(true);

		cargarSailak();

	}

	/**
	 * Detecta que boton ha sido pulsado y se realiza una accion diferente en base a eso.
	 * 
	 * @param e Es la accion que ha ocurrido
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == besteV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();

			new TramiteakController(ventanaTramiteak, usuarioLogeado);

			besteV.dispose();

		}

		if (e.getSource() == besteV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();

			new InformazioaController(ventanaInfo, usuarioLogeado);

			besteV.dispose();

		}

		if (e.getSource() == besteV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();

			new BesteSailakController(ventanaBesteS, usuarioLogeado);

			besteV.dispose();

		}

		if (e.getSource() == besteV.btnKontzultak) {

			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();

			new KontzultakController(ventanaKontzultak, usuarioLogeado);

			besteV.dispose();

		}

		if (e.getSource() == besteV.btnGorde) {
			
			String besteSeleccionado = besteV.getSeleccionado();
			
		    if (besteSeleccionado != null) {
		        
		    	String[] opciones = {"-", "Euskeraz", "Gazteleraz"};

		    	String selecIdioma = (String) JOptionPane.showInputDialog(
		    			
		    	    null,
		    	    "Zein hizkuntzatan zegoen deia",
		    	    "Deiaren hizkuntza",
		    	    JOptionPane.QUESTION_MESSAGE,
		    	    null,
		    	    opciones,
		    	    opciones[0]
		    	    		
		    	);

		    	if (selecIdioma != null && selecIdioma != "-") {
		    		
		    		String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		    		
		    		Tema tema = daoTema.devolverTema(besteSeleccionado);
		    		
		    		Consulta nuevaConsulta = new Consulta(daoCons.generarSiguienteCodConsulta(),adaptarIdioma(selecIdioma),fecha,usuarioLogeado.getDni(),tema.getCodTema(),tema.getNombre(),tema.getTipo());
		    	    
		    		daoCons.crearConsulta(nuevaConsulta);
		    		
		    		JOptionPane.showMessageDialog(null, "Kontzulta zuzen sortuta");
		    		
		    	}
		    	
		    	if (selecIdioma != null && selecIdioma.equals("-")) {
		    		
		    		JOptionPane.showMessageDialog(null, "Hizkunta bat hautatu");
		    		
		    	}
		    	
		    }
			
		}

		if (e.getSource() == besteV.btnAtzera) {

			MenuTrabajador ventanaTrabajador = new MenuTrabajador();

			new MenuTrabajadorController(ventanaTrabajador, usuarioLogeado);

			besteV.dispose();

		}

		if (e.getSource() == besteV.btnIrten) {

			VentanaLogin ventanaLogin = new VentanaLogin();

			new LoginController(ventanaLogin);

			besteV.dispose();

		}
		
	}
	
	/**
	 * Carga los nombres de otros departamentos "Beste Sailak", para posteriormente mostrarlos como un radioButton
	 * seleccionable en la ventana.
	 */
    private void cargarSailak() {
    	
        ArrayList<String> sailak = daoTema.getSailakTramiteak(1);
        besteV.cargaSailak(sailak);

	}
    
    /**
     * Convierte el idioma seleccionado para adaptarlo a la DB.
     * 
     * @param idioma Idioma seleccionado por el usuario
     * @return Idioma seleccionado por el usuario adaptado a la DB
     */
	private String adaptarIdioma (String idioma) {
		
		switch (idioma) {
		
			case "Euskeraz" -> idioma = "Euskera";
			case "Gazteleraz" -> idioma = "Espanol";
		
		}
		
		return idioma;
		
	}
    
}
