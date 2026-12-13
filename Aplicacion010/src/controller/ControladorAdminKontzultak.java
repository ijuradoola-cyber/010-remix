package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import dao.ConsultaDAO;
import dao.UsuarioDAO;
import gui.VentanaAdmin;
import gui.VentanaAdminKontzultak;
import model.Consulta;
import dao.Etiquetas;

/**
 * Clase que controla las funcionalidades de la ventana AdminKontzultak.
 * 
 * Permite:
 * <ul>
 * <li>Realizar consultas de los registros con filtros</li>
 * <li>Volver al menú del administrador</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 19-05-2026
 */
public class ControladorAdminKontzultak {

	/**
	 * Ventana de las consultas del administrador
	 */
	private VentanaAdminKontzultak vista;

	/**
	 * DAO de las consultas
	 */
	private ConsultaDAO daoConsulta;

	/**
	 * DAO de los usuarios (para obtener el username del autor de la consulta)
	 */
	private UsuarioDAO daoUsuario;

	/**
	 * Constructor del controlador de AdminKontzultak. Permite escuchar los eventos
	 * de la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param vista VentanaAdminKontzultak, la ventana que recibe.
	 */
	public ControladorAdminKontzultak(VentanaAdminKontzultak vista) {
		this.vista = vista;
		this.daoConsulta = new ConsultaDAO();
		this.daoUsuario = new UsuarioDAO();

		// Accion del boton btnBilatu
		this.vista.btnBilatu.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarTabla(aplicarFiltro(daoConsulta.getConsultas()));
			}

		});

		// Accion del boton btnAtzera
		this.vista.btnAtzera.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				VentanaAdmin admin = new VentanaAdmin();
				new ControladorAdmin(admin);
				vista.dispose();
			}

		});
		
		this.vista.btnExportar.addActionListener(e -> ExportarTabla.exportar(vista.table, vista));

		this.vista.setVisible(true);
	}

	/**
	 * Permite actualizar la tabla, dándole los títulos y las columnas según el
	 * ArrayList. Incluye una columna con el username del usuario que hizo la
	 * consulta.
	 * 
	 * @param listaConsultas ArrayList de Consulta que guarda las consultas
	 *                       recibidas del select.
	 */
	private void actualizarTabla(ArrayList<Consulta> listaConsultas) {

		String[] columnas = { "Data", "Hizkuntza", "Gaia", "Saila / Tramitea", "Erabiltzailea" };

		DefaultTableModel model = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		for (Consulta c : listaConsultas) {
			String username = daoUsuario.getUsernamePorDni(c.getDniUsuario());
			Object[] fila = { Etiquetas.fecha(c.getFecha()), Etiquetas.idioma(c.getIdioma()),
					Etiquetas.gaia(c.getDepartamento()), c.getNomTema(), username };
			model.addRow(fila);
		}

		vista.table.setModel(model);
		vista.table.getTableHeader().setReorderingAllowed(false);

	}

	/**
	 * Permite aplicar el filtro que se necesite a la consulta que se vaya a hacer a
	 * la base de datos.
	 * 
	 * @param listaConsultas ArrayList de Consulta que se recorrerá para añadirlo a
	 *                       la salida.
	 * @return ArrayList de Consulta con el resultado filtrado.
	 */
	private ArrayList<Consulta> aplicarFiltro(ArrayList<Consulta> listaConsultas) {

		ArrayList<Consulta> listaFiltrada = new ArrayList<>();

		String añoFiltro = vista.textUrtea.getText().trim();
		String mesFiltro = convertirMes((String) vista.cbHilea.getSelectedItem());
		String idiomaFiltro = convertirIdioma((String) vista.cbHizkuntza.getSelectedItem());
		String gaiaFiltro = convertirGaia((String) vista.cbGaia.getSelectedItem());
		String sailaTramiteaFiltro = vista.textSailaTramitea.getText().trim().toLowerCase();

		for (Consulta c : listaConsultas) {

			if (c.getFecha() == null)
				continue;

			String fechaCompleta = c.getFecha();
			String añoObjeto = fechaCompleta.substring(0, 4);
			String mesObjeto = fechaCompleta.substring(5, 7);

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
	 * Transforma el mes seleccionado, de escrito a número en string.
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
	 * Convierte el idioma seleccionado para adaptarlo a la base de datos.
	 * 
	 * @param idiomaSelec Idioma seleccionado por el usuario.
	 * @return Idioma adaptado al formato de la BD.
	 */
	private String convertirIdioma(String idiomaSelec) {

		if (idiomaSelec.equalsIgnoreCase("Gaztelera")) {
			return "Espanol";
		} else {
			return idiomaSelec;
		}

	}

	/**
	 * Convierte el tema seleccionado para adaptarlo a la base de datos.
	 * 
	 * @param gaiaSelec Tema seleccionado por el usuario.
	 * @return Tema adaptado a la BD.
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