package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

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
			
			String besteSeleccionado = besteV.getSeleccionado();
			
		    if (besteSeleccionado != null) {
		        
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
		    		
		    	    System.out.println("Elegido: " + selecIdioma);
		    	    
		    	}
		    	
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
    	
        ArrayList<String> sailak = daoTema.getSailakTramiteak(1);
        besteV.cargaSailak(sailak);
        
    }

}
