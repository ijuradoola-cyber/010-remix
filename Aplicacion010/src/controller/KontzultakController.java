package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.table.DefaultTableModel;

import dao.ConsultaDAO;
import dao.TemaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import gui.VentanaLogin;
import model.Consulta;
import model.Usuario;
import dao.Etiquetas;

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
 * <li>Editar contenido de consultas</li>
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
	 * DAO de Tema
	 */
	private TemaDAO daoTema;

	/**
	 * Usuario que ha iniciado sesion
	 */
	private Usuario usuarioLogeado;

	/**
	 * Constructor del controlador de TrabajadorKontzultak. Permite escuchar los
	 * eventos de la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param ventana        TrabajadorKontzultak, la ventana que recibe.
	 * @param usuarioLogeado Usuario que ha iniciado sesion
	 */
	public KontzultakController(TrabajadorKontzultak ventana, Usuario usuarioLogeado) {

		this.konV = ventana;
		this.daoConsulta = new ConsultaDAO();
		this.daoTema = new TemaDAO();
		this.usuarioLogeado = usuarioLogeado;

		// Asociacion botones a ActionListener

		this.konV.btnTramiteak.addActionListener(this);
		this.konV.btnInformazioa.addActionListener(this);
		this.konV.btnBesteS.addActionListener(this);
		this.konV.btnKontzultak.addActionListener(this);
		this.konV.btnBilatu.addActionListener(this);
		this.konV.btnExportar.addActionListener(this);
		this.konV.btnAtzera.addActionListener(this);
		this.konV.btnIrten.addActionListener(this);

		this.konV.setVisible(true);

	}

	/**
	 * Detecta que boton ha sido pulsado y se realiza una accion diferente en base a
	 * eso.
	 * 
	 * @param e Es la accion que ha ocurrido
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == konV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();

			new TramiteakController(ventanaTramiteak, usuarioLogeado);

			konV.dispose();
		}

		if (e.getSource() == konV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();

			new InformazioaController(ventanaInfo, usuarioLogeado);

			konV.dispose();
		}

		if (e.getSource() == konV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();

			new BesteSailakController(ventanaBesteS, usuarioLogeado);

			konV.dispose();
		}

		if (e.getSource() == konV.btnKontzultak) {

			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();

			new KontzultakController(ventanaKontzultak, usuarioLogeado);

			konV.dispose();

		}

		if (e.getSource() == konV.btnBilatu) {

			actualizarTabla(aplicarFiltro(daoConsulta.getConsultas()));

		}
		
		if (e.getSource() == konV.btnExportar) {
			
			ExportarTabla.exportar(konV.table, konV);
			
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

		// Se crea un array de Strings para determinar el nombre de las columnas
		String[] columnas = { "ID", "Data", "Hizkuntza", "Gaia", "Saila / Tramitea" };
		
		if (konV.table.isEditing()) {
			konV.table.getCellEditor().cancelCellEditing();
		}

		// Se crea el modelo para la tabla
		DefaultTableModel model = new DefaultTableModel(columnas, 0) {

			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {

				// Se quita la opcion de editar la columna oculta del ID (Pos. 0), la de fecha
				// (Pos. 1) y gaia (Pos. 3)
				return column != 0 && column != 1 && column != 3;

			}

		};

		// Se recorre la lista de consultas y se añaden las filas a la tabla
		for (Consulta c : listaConsultas) {

			Object[] fila = { c.getCodConsulta(), Etiquetas.fecha(c.getFecha()), Etiquetas.idioma(c.getIdioma()),
					Etiquetas.gaia(c.getDepartamento()), c.getNomTema() };

			model.addRow(fila);

		}

		konV.table.setModel(model);
		
		konV.table.getTableHeader().setReorderingAllowed(false);

		int[] anchos = { 0, 130, 100, 110, 220 };
		for (int i = 1; i < anchos.length; i++) {
			konV.table.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}

		konV.table.getColumnModel().getColumn(0).setMinWidth(0);
		konV.table.getColumnModel().getColumn(0).setMaxWidth(0);
		konV.table.getColumnModel().getColumn(0).setWidth(0);

		// Listener para guardar todo

		model.addTableModelListener(e -> {

			HashMap<String, String> mapaTemas = daoTema.getMapaTemas();

			int fila = e.getFirstRow();
			int columna = e.getColumn();

			// Evitar errores
			if (fila < 0 || (columna != 2 && columna != 4)) {

				return;

			}

			String codCons = (String) model.getValueAt(fila, 0);
			String idioma = convertirIdioma((String) model.getValueAt(fila, 2));
			String saila = (String) model.getValueAt(fila, 4);

			// Se revisa en el HashMap la relacion del saila y se obtiene su cogido de tema
			String codTema = mapaTemas.get(saila);

			daoConsulta.actualizarConsulta(codCons, idioma, codTema);
			
			if (columna == 4) {
				String tipo = daoTema.devolverTema(saila).getTipo();
				model.setValueAt(Etiquetas.gaia(tipo), fila, 3);
			}

		});

		// Lista desplegable para editar los campos de la columna hizkuntza

		javax.swing.JComboBox<String> cbIdioma = new javax.swing.JComboBox<>();

		cbIdioma.addItem("Euskera");
		cbIdioma.addItem("Gaztelera");

		// Se define que el editor de la columna es la lista desplegable
		konV.table.getColumnModel().getColumn(2).setCellEditor(new javax.swing.DefaultCellEditor(cbIdioma));

		// Lista desplegable para editar los campos de la columna Saila
		javax.swing.JComboBox<String> cbSaila = new javax.swing.JComboBox<>();

		// Se crea un ArrayList<String> y se carga con los nombres de los tramites,
		// departamentos e informacion
		ArrayList<String> listaSailak = daoTema.getSailakTramiteak(2);

		// Se añade cada nombre a la lista
		for (String saila : listaSailak) {

			cbSaila.addItem(saila);

		}

		// Se define que el editor de la columna es la lista desplegable, y en este
		// caso, dinamica
		konV.table.getColumnModel().getColumn(4).setCellEditor(new javax.swing.DefaultCellEditor(cbSaila));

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
	 * Transforma el mes seleccionado, de escrito a número en string para que sea
	 * más fácil de gestionar a la hora de hacer una consulta.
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
