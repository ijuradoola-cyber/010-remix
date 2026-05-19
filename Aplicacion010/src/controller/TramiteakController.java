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
 * Clase que controla las funcionalidades de la ventana TrabajadorTramiteak.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana de informacion "Informazioa"</li>
 * <li>Navegar a la ventana de otros departamentos "Beste Sailak"</li>
 * <li>Navegar a la ventana de consultas "Kontzultak"</li>
 * <li>Crear un registro de una llamada de tramites "Tramiteak"</li>
 * <li>Volver al menu principal del trabajador</li>
 * <li>Volver al login</li>
 * </ul>
 * 
 * @author Unax
 * @version 1.1
 * @since 18-05-2026
 */
public class TramiteakController implements ActionListener {

	/**
	 * Ventana empleada
	 */
	private TrabajadorTramiteak trabV;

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
	 * Constructor del controller de Tramiteak. Permite a los botones estar en escucha y ser llamado en otros lugares.
	 * 
	 * @param ventana Ventana empleada en el controller
	 * @param usuarioLogeado Usuario que ha iniciado sesion
	 */
	public TramiteakController(TrabajadorTramiteak ventana, Usuario usuarioLogeado) {

		this.trabV = ventana;
		this.daoTema = new TemaDAO();
		this.daoCons = new ConsultaDAO();
		this.usuarioLogeado = usuarioLogeado;

		this.trabV.btnTramiteak.addActionListener(this);
		this.trabV.btnInformazioa.addActionListener(this);
		this.trabV.btnBesteS.addActionListener(this);
		this.trabV.btnKontzultak.addActionListener(this);
		this.trabV.btnGorde.addActionListener(this);
		this.trabV.btnAtzera.addActionListener(this);
		this.trabV.btnIrten.addActionListener(this);

		this.trabV.setVisible(true);

		cargarTramiteak();

	}
	
	/**
	 * Detecta que boton ha sido pulsado y se realiza una accion diferente en base a eso.
	 * 
	 * @param e Es la accion que ha ocurrido
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == trabV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();

			new TramiteakController(ventanaTramiteak, usuarioLogeado);

			trabV.dispose();

		}

		if (e.getSource() == trabV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();

			new InformazioaController(ventanaInfo, usuarioLogeado);

			trabV.dispose();

		}

		if (e.getSource() == trabV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();

			new BesteSailakController(ventanaBesteS, usuarioLogeado);

			trabV.dispose();

		}

		if (e.getSource() == trabV.btnKontzultak) {

			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();

			new KontzultakController(ventanaKontzultak, usuarioLogeado);

			trabV.dispose();

		}

		if (e.getSource() == trabV.btnGorde) {
			
		    String tramSeleccionado = trabV.getSeleccionado();
		    
		    if (tramSeleccionado != null) {
		        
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
		    		
		    		Tema tema = daoTema.devolverTema(tramSeleccionado);
		    		
		    		Consulta nuevaConsulta = new Consulta(daoCons.generarSiguienteCodConsulta(),adaptarIdioma(selecIdioma),fecha,usuarioLogeado.getDni(),tema.getCodTema(),tema.getNombre(),tema.getTipo());
		    		
					boolean creada = daoCons.crearConsulta(nuevaConsulta);

					if (creada) {
						
						JOptionPane.showMessageDialog(null, "Kontzulta zuzen sortuta");
						
					} else {
						
						JOptionPane.showMessageDialog(null, "Ezin izan da kontzulta sortu");
						
					}
		    	    
		    	}
		    	
		    	if (selecIdioma != null && selecIdioma.equals("-")) {
		    		
		    		JOptionPane.showMessageDialog(null, "Hizkunta bat hautatu");
		    		
		    	}
		    	
		    }
		    
		}

		if (e.getSource() == trabV.btnAtzera) {

			MenuTrabajador ventanaTrabajador = new MenuTrabajador();

			new MenuTrabajadorController(ventanaTrabajador, usuarioLogeado);

			trabV.dispose();

		}

		if (e.getSource() == trabV.btnIrten) {

			VentanaLogin ventanaLogin = new VentanaLogin();

			new LoginController(ventanaLogin);

			trabV.dispose();

		}

	}

	/**
	 * Carga los nombres de tramites "Tramiteak", para posteriormente mostrarlos como un radioButton
	 * seleccionable en la ventana.
	 */
	private void cargarTramiteak() {

		ArrayList<String> tramiteak = daoTema.getSailakTramiteak(0);
		trabV.cargaTramiteak(tramiteak);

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
