package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
	 * Constructor del controller de Informazioa. Permite a los botones estar en escucha y ser llamado en otros lugares.
	 * 
	 * @param ventana Ventana empleada en el controller
	 * @param usuarioLogeado Usuario que ha iniciado sesion
	 */
	public InformazioaController(TrabajadorInformazioa ventana, Usuario usuarioLogeado) {

		this.infoV = ventana;
		this.daoTema = new TemaDAO();
		this.daoCons = new ConsultaDAO();
		this.usuarioLogeado = usuarioLogeado;

		this.infoV.btnTramiteak.addActionListener(this);
		this.infoV.btnInformazioa.addActionListener(this);
		this.infoV.btnBesteS.addActionListener(this);
		this.infoV.btnKontzultak.addActionListener(this);
		this.infoV.btnGorde.addActionListener(this);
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
		
		if (e.getSource() == infoV.btnGorde) {
		        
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
		    		
		    	Tema tema = daoTema.devolverTema("Informazioa");
		    		
		    	Consulta nuevaConsulta = new Consulta(daoCons.generarSiguienteCodConsulta(),adaptarIdioma(selecIdioma),fecha,usuarioLogeado.getDni(),tema.getCodTema(),tema.getNombre(),tema.getTipo());
		    		
		    	daoCons.crearConsulta(nuevaConsulta);
		    		
		    	JOptionPane.showMessageDialog(null, "Kontzulta zuzen sortuta");
		    	    
		    }
		    	
		    if (selecIdioma != null && selecIdioma.equals("-")) {
		    		
		    	JOptionPane.showMessageDialog(null, "Hizkunta bat hautatu");
		    		
		    }
		    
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
