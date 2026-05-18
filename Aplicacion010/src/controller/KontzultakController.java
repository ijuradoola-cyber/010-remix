package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import dao.ConsultaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import gui.VentanaLogin;
import model.Consulta;
import model.Usuario;

/**
 * Clase que controla las funcionalidades de la ventana TrabajadorKontzultak.
 * Permite filtrar seleccionar unas consultas concretas según los filtros
 * establecidos.
 * 
 * Permite:
 * <ul>
 * <li>Navegar a la ventana de tramites "Tramiteak"</li>
 * <li>Navegar a la ventana de informacion "Informazioa"</li>
 * <li>Navegar a la ventana de otros departamentos "Beste Sailak"</li>
 * <li>Realizar consultas de los registros con filtros</li>
 * <li>Volver al menu principal del trabajador</li>
 * <li>Volver al login</li>
 * </ul>
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */

public class KontzultakController implements ActionListener {

	/**
	 * Ventana de las consultas del trabajador
	 */
	private TrabajadorKontzultak konV;
	/**
	 * DAO de las consultas
	 */
	private ConsultaDAO daoConsulta;

	/**
	 * Usuario que ha iniciado sesion
	 */
	private Usuario usuarioLogeado;

	/**
	 * Constructor del controlador de TrabajadorKontzultak. Permite escuchar los
	 * eventos de la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param ventana TrabajadorKontzultak, la ventana que recibe.
	 * @param usuarioLogeado Usuario que ha iniciado sesion
	 */
	public KontzultakController(TrabajadorKontzultak ventana, Usuario usuarioLogeado) {

		this.konV = ventana;
		this.daoConsulta = new ConsultaDAO();
		this.usuarioLogeado = usuarioLogeado;

		// Asociacion botones a ActionListener

		this.konV.btnTramiteak.addActionListener(this);
		this.konV.btnInformazioa.addActionListener(this);
		this.konV.btnBesteS.addActionListener(this);
		this.konV.btnKontzultak.addActionListener(this);
		this.konV.btnBilatu.addActionListener(this);
		this.konV.btnAtzera.addActionListener(this);
		this.konV.btnIrten.addActionListener(this);

		this.konV.setVisible(true);

	}

	/**
	 * Detecta que boton ha sido pulsado y se realiza una accion diferente en base a eso.
	 * 
	 * @param e Es la accion que ha ocurrido
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == konV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();

			new TramiteakController(ventanaTramiteak, usuarioLogeado);

		}

		if (e.getSource() == konV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();

			new InformazioaController(ventanaInfo, usuarioLogeado);

		}

		if (e.getSource() == konV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();

			new BesteSailakController(ventanaBesteS, usuarioLogeado);

		}

		if (e.getSource() == konV.btnKontzultak) {

			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();

			new KontzultakController(ventanaKontzultak, usuarioLogeado);

			konV.dispose();

		}

		if (e.getSource() == konV.btnBilatu) {

			actualizarTabla(aplicarFiltro(daoConsulta.getConsultas()));

		}

		if (e.getSource() == konV.btnAtzera) {

			MenuTrabajador ventanaTrabajador = new MenuTrabajador();

			new MenuTrabajadorController(ventanaTrabajador, usuarioLogeado);

			konV.dispose();

		}

		if (e.getSource() == konV.btnIrten) {

			VentanaLogin ventanaLogin = new VentanaLogin();

			new LoginController(ventanaLogin);

			konV.dispose();

		}

	}

	/**
	 * Permite actualizar la tabla, dándole los títulos y las columnas según el
	 * ArrayList
	 * 
	 * @param listaConsultas ArrayList de Consulta que guarda las consultas
	 *                       recibidas del select.
	 */
	private void actualizarTabla(ArrayList<Consulta> listaConsultas) {

		String[] columnas = { "Data", "Hizuntza", "Gaia", "Saila" };

		DefaultTableModel model = new DefaultTableModel(columnas, 0);

		for (Consulta c : listaConsultas) {

			Object[] fila = {

					c.getFecha(), c.getIdioma(), c.getDepartamento(), c.getNomTema()

			};

			model.addRow(fila);

		}

		konV.table.setModel(model);

	}

	/**
	 * Permite aplicar el filtro que se necesite a la consulta que se vaya a hacer a
	 * la base de datos.
	 * 
	 * @param listaConsultas ArrayList de Consulta que se recorrerá para añadirlo a
	 *                       la salida.
	 * @return ArrayList de Consulta con el resultado de la consulta a a la base de
	 *         datos.
	 */
	private ArrayList<Consulta> aplicarFiltro(ArrayList<Consulta> listaConsultas) {

		ArrayList<Consulta> listaFiltrada = new ArrayList<>();

		String añoFiltro = konV.textUrtea.getText().trim();
		String mesFiltro = convertirMes((String) konV.cbHilea.getSelectedItem());
		String idiomaFiltro = convertirIdioma((String) konV.cbHizkuntza.getSelectedItem());
		String gaiaFiltro = convertirGaia((String) konV.cbGaia.getSelectedItem());
		String sailaTramiteaFiltro = konV.textSailaTramitea.getText().trim().toLowerCase();

		for (Consulta c : listaConsultas) {

			if (c.getFecha() == null)
				continue;

			String fechaCompleta = c.getFecha();
			String añoObjeto = fechaCompleta.substring(0, 4);
			String mesObjeto = fechaCompleta.substring(5, 7);

			// Comprobacion para saber si pasa los filtros, si estan vacios pasan y no se
			// toma en cuenta ese campo a la hora de filtrar

			boolean pasaAño = añoFiltro.isEmpty() || añoObjeto.equals(añoFiltro);
			boolean pasaMes = mesFiltro.equals("-") || mesObjeto.equals(mesFiltro);
			boolean pasaIdioma = idiomaFiltro.equals("-")
					|| (c.getIdioma() != null && c.getIdioma().equalsIgnoreCase(idiomaFiltro));
			boolean pasaGaia = gaiaFiltro.equals("-")
					|| (c.getDepartamento() != null && c.getDepartamento().equals(gaiaFiltro));
			boolean pasaSaila = sailaTramiteaFiltro.isEmpty()
					|| (c.getNomTema() != null && c.getNomTema().toLowerCase().contains(sailaTramiteaFiltro));

			if (pasaAño && pasaMes && pasaIdioma && pasaGaia && pasaSaila) {

				listaFiltrada.add(c);
			}
		}

		return listaFiltrada;

	}

	/**
	 * Transforma el mes seleccionado, de escrito a número en string para que sea más fácil
	 * de gestionar a la hora de hacer una consulta.
	 * 
	 * @param mesEscrito Mes que se quiere convertir.
	 * @return String del número del mes seleccionado
	 */
	private String convertirMes(String mesEscrito) {

		String mesNumero = "";

		switch (mesEscrito) {

		case "Urtarrila":

			mesNumero = "01";

			break;

		case "Otsaila":

			mesNumero = "02";

			break;

		case "Martxoa":

			mesNumero = "03";

			break;

		case "Apirila":

			mesNumero = "04";

			break;

		case "Maiatza":

			mesNumero = "05";

			break;

		case "Ekaina":

			mesNumero = "06";

			break;

		case "Uztaila":

			mesNumero = "07";

			break;

		case "Abuztua":

			mesNumero = "08";

			break;

		case "Iraila":

			mesNumero = "09";

			break;

		case "Urria":

			mesNumero = "10";

			break;

		case "Azaroa":

			mesNumero = "11";

			break;

		case "Abendua":

			mesNumero = "12";

			break;

		default:

			mesNumero = "-";

		}

		return mesNumero;

	}

	/**
	 * Convierte el idioma seleccionado para adaptarlo a la base de datos
	 * 
	 * @param idiomaSelec Idioma seleccionado por el usuario
	 * @return Idioma seleccionado por el usuario adaptado al formato de la DB
	 */
	private String convertirIdioma(String idiomaSelec) {

		if (idiomaSelec.equalsIgnoreCase("Gaztelera")) {

			return "Espanol";

		} else {

			return idiomaSelec;

		}

	}

	/**
	 * Convierte el tema seleccionado para adaptarlo a la base de datos
	 * 
	 * @param gaiaSelec Tema seleccionado por el usuario
	 * @return Tema seleccionado por el usuario adaptado a la DB
	 */
	private String convertirGaia(String gaiaSelec) {

		switch (gaiaSelec) {

		case "Tramitea":

			return "Tramiteak";

		case "Beste Saila":

			return "Sailak";

		case "Informazioa":

			return gaiaSelec;

		default:

			return "-";

		}

	}

}
