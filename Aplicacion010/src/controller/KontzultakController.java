package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import dao.ConsultaDAO;
import gui.TrabajadorKontzultak;
import model.Consulta;

public class KontzultakController implements ActionListener {
	
	private TrabajadorKontzultak konV;
	private ConsultaDAO daoConsulta;
	
	public KontzultakController (TrabajadorKontzultak ventana) {
		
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
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == konV.btnBilatu) {
			
			actualizarTabla(aplicarFiltro(daoConsulta.getConsultas()));
			
		}
		
	}
	
	private void actualizarTabla(ArrayList<Consulta> listaConsultas) {
		
		String[] columnas = {"Data","Hizuntza","Gaia","Saila"};
		
		DefaultTableModel model = new DefaultTableModel(columnas,0);
		
		for (Consulta c : listaConsultas) {
			
			Object[] fila = {
					
					c.getFecha(),
					c.getIdioma(),
					c.getNomTema(),
					c.getDepartamento()
					
			};
			
			model.addRow(fila);
			
		}
		
		konV.table.setModel(model);
		
	}
	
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
	
	private String convertirMes (String mesEscrito) {
		
		String mesNumero = "";
		
		switch(mesEscrito) {
		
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
