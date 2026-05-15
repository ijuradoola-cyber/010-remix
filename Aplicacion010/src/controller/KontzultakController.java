package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import dao.ConsultaDAO;
import gui.TrabajadorKontzultak;
import model.Consulta;

/**
 * Clase que controla las funcionalidades de la ventana TrabajadorKontzultak.
 * Permite filtrar seleccionar unas consultas concretas según los filtros
 * establecidos.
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
	 * Constructor del controlador de TrabajadorKontzultak. Permite escuchar los
	 * eventos de la ventana y ejecutar lo relacionado a cada evento.
	 * 
	 * @param ventana TrabajadorKontzultak, la ventana que recibe.
	 */
	public KontzultakController(TrabajadorKontzultak ventana) {

		this.konV = ventana;
		this.daoConsulta = new ConsultaDAO();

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
	 * Método que llama al método para actualizar la tabla
	 */
	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == konV.btnBilatu) {

			actualizarTabla(aplicarFiltro(daoConsulta.getConsultas()));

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

					c.getFecha(), c.getIdioma(), c.getNomTema(), c.getDepartamento()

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

		String año = konV.textUrtea.getText();
		String mes = convertirMes((String) konV.cbHilea.getSelectedItem());
		String idioma = (String) konV.cbHizkuntza.getSelectedItem();
		String gaia = (String) konV.cbGaia.getSelectedItem();
		String sailaTramitea = konV.textSailaTramitea.getText();

		for (Consulta c : listaConsultas) {

			if (c.getFecha().contains(año)) {

				listaFiltrada.add(c);

			}

		}

		return listaFiltrada;

	}

	/**
	 * Permite convertir de forma segura un mes en un entero para que sea más fácil
	 * de gestionar a la hora de hacer una consulta.
	 * 
	 * @param mesEscrito Mes que se quiere convertir.
	 * @return Entero que traduce el mes.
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

		}

		return mesNumero;

	}

}
