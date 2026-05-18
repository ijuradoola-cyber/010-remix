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

public class TramiteakController implements ActionListener {
	
	private TrabajadorTramiteak trabV;
	
	private TemaDAO daoTema;
	
	private Usuario usuarioLogeado;
	
	public TramiteakController(TrabajadorTramiteak ventana, Usuario usuarioLogeado) {
		
		this.trabV = ventana;
		this.daoTema = new TemaDAO();
		this.usuarioLogeado = usuarioLogeado;
		
		this.trabV.btnTramiteak.addActionListener(this);
		this.trabV.btnInformazioa.addActionListener(this);
		this.trabV.btnBesteS.addActionListener(this);
		this.trabV.btnKontzultak.addActionListener(this);
		this.trabV.btnGorde.addActionListener(this);
		this.trabV.btnAtzera.addActionListener(this);
		this.trabV.btnIrten.addActionListener(this);
		
		this.trabV.setVisible(true);
		
		cargarTramiteak();
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == trabV.btnTramiteak) {

			TrabajadorTramiteak ventanaTramiteak = new TrabajadorTramiteak();
			
			new TramiteakController(ventanaTramiteak, usuarioLogeado);
			
			trabV.dispose();

		}
		
		if (e.getSource() == trabV.btnInformazioa) {

			TrabajadorInformazioa ventanaInfo = new TrabajadorInformazioa();
			
			new InformazioaController (ventanaInfo, usuarioLogeado);
			
			trabV.dispose();

		}
		
		if (e.getSource() == trabV.btnBesteS) {

			TrabajadorBesteSailak ventanaBesteS = new TrabajadorBesteSailak();
			
			new BesteSailakController (ventanaBesteS, usuarioLogeado);
			
			trabV.dispose();

		}
		
		if (e.getSource() == trabV.btnKontzultak) {
			
			TrabajadorKontzultak ventanaKontzultak = new TrabajadorKontzultak();
			
			new KontzultakController (ventanaKontzultak, usuarioLogeado);
			
			trabV.dispose();
			
		}
		
		if (e.getSource() == trabV.btnGorde) {
			
		    String tramSelecionado = trabV.getSeleccionado();
		    
		    if (tramSelecionado != null) {
		        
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
		
		if (e.getSource() == trabV.btnAtzera) {

			MenuTrabajador ventanaTrabajador = new MenuTrabajador();
			
			new MenuTrabajadorController(ventanaTrabajador, usuarioLogeado);
			
			trabV.dispose();

		}
		
		if (e.getSource() == trabV.btnIrten) {

			VentanaLogin ventanaLogin = new VentanaLogin();
			
			new LoginController(ventanaLogin);
			
			trabV.dispose();

		}
		
	}
	
    private void cargarTramiteak() {
    	
        ArrayList<String> tramiteak = daoTema.getSailakTramiteak(0);
        trabV.cargaTramiteak(tramiteak);
        
    }
	
}
