package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import model.Usuario;
import view.VentanaLogin;

public class InformazioaController implements ActionListener {
	
	private TrabajadorInformazioa infoV;
	
	private Usuario usuarioLogeado;
	
	public InformazioaController (TrabajadorInformazioa ventana, Usuario usuarioLogeado) {
		
		this.infoV = ventana;
		this.usuarioLogeado = usuarioLogeado;
		
		this.infoV.btnTramiteak.addActionListener(this);
		this.infoV.btnInformazioa.addActionListener(this);
		this.infoV.btnBesteS.addActionListener(this);
		this.infoV.btnKontzultak.addActionListener(this);
		this.infoV.btnAtzera.addActionListener(this);
		this.infoV.btnIrten.addActionListener(this);
		
		this.infoV.setVisible(true);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == infoV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();
			
			new TramiteakController(ventanaTramiteak, usuarioLogeado);
			
			infoV.dispose();

		}
		
		if (e.getSource() == infoV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();
			
			new InformazioaController (ventanaInfo, usuarioLogeado);
			
			infoV.dispose();

		}
		
		if (e.getSource() == infoV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();
			
			new BesteSailakController (ventanaBesteS, usuarioLogeado);
			
			infoV.dispose();

		}
		
		if (e.getSource() == infoV.btnKontzultak) {
			
			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();
			
			new KontzultakController (ventanaKontzultak, usuarioLogeado);
			
			infoV.dispose();
			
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

}
