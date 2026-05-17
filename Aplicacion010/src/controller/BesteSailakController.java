package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import dao.TemaDAO;
import gui.MenuTrabajador;
import gui.TrabajadorBesteSailak;
import gui.TrabajadorInformazioa;
import gui.TrabajadorKontzultak;
import gui.TrabajadorTramiteak;
import model.Usuario;
import view.VentanaLogin;

public class BesteSailakController implements ActionListener {
	
	private TrabajadorBesteSailak besteV;
	
	private TemaDAO daoTema;
	
	private Usuario usuarioLogeado;
	
	public BesteSailakController (TrabajadorBesteSailak ventana, Usuario usuarioLogeado) {
		
		this.besteV = ventana;
		this.daoTema = new TemaDAO();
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
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == besteV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();
			
			new TramiteakController(ventanaTramiteak, usuarioLogeado);
			
			besteV.dispose();

		}
		
		if (e.getSource() == besteV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();
			
			new InformazioaController (ventanaInfo, usuarioLogeado);
			
			besteV.dispose();

		}
		
		if (e.getSource() == besteV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();
			
			new BesteSailakController (ventanaBesteS, usuarioLogeado);
			
			besteV.dispose();

		}
		
		if (e.getSource() == besteV.btnKontzultak) {
			
			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();
			
			new KontzultakController (ventanaKontzultak, usuarioLogeado);
			
			besteV.dispose();
			
		}
		
		if (e.getSource() == besteV.btnGorde) {
			
			String seleccionado = besteV.getSeleccionado();
			
			if (seleccionado != null) {
				
				System.out.println(seleccionado);
				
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
	
    private void cargarSailak() {
    	
        ArrayList<String> tramiteak = daoTema.getSailakTramiteak(1);
        besteV.cargaSailak(tramiteak);
        
    }

}
