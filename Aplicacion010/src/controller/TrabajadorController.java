package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.TrabajadorDAO;
import model.Trabajador;

public class TrabajadorController {
	
	private TrabajadorDAO dao = new TrabajadorDAO();
	
	public ArrayList<Trabajador> getTrabajadores() throws SQLException {
		
		return dao.getTrabajadores();
		
	}

}
