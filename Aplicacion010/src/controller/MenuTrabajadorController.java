package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import dao.ConsultaDAO;
import dao.TemaDAO;
import gui.MenuTrabajador;
import model.Usuario;
import view.VentanaLogin;

public class MenuTrabajadorController implements ActionListener {
	
	private MenuTrabajador vt;
	private ConsultaDAO daoCons;
	private TemaDAO daoTema;
	
	public MenuTrabajadorController(MenuTrabajador ventana, Usuario usuarioLogeado) {
		
		this.vt = new MenuTrabajador();
		this.daoCons = new ConsultaDAO();
		this.daoTema = new TemaDAO();
		
		// Asociacion botones a ActionListener
		
		this.vt.btnTramiteak.addActionListener(this);
		this.vt.btnInformazioa.addActionListener(this);
		this.vt.btnBesteS.addActionListener(this);
		this.vt.btnKontzultak.addActionListener(this);
		this.vt.btnAtzera.addActionListener(this);
		this.vt.btnIrten.addActionListener(this);
		
		this.vt.setVisible(true);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		// Boton tramiteak
		
		if (e.getSource() == vt.btnTramiteak) {
			
			
			
		}
		
		// Boton informazioa
		
		if (e.getSource() == vt.btnInformazioa) {
			
			
			
		}
		
		// Boton beste sailak
		
		if (e.getSource() == vt.btnBesteS) {
			
			
			
		}
		
		// Boton kontzultak
		
		if (e.getSource() == vt.btnKontzultak) {
			
			
			
		}
		
		// Boton atzera
		
		if (e.getSource() == vt.btnAtzera) {
			
			VentanaLogin ventanaLogin = new VentanaLogin();
			
			new LoginController(ventanaLogin);
			
			vt.dispose();
			
		}
		
		// Boton irten
		
		if (e.getSource() == vt.btnIrten) {
			
			System.exit(0);
			
		}
		
	}

}
