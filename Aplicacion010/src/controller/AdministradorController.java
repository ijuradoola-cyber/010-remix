package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.AdministradorDAO;
import model.Administrador;

public class AdministradorController {
	
	private AdministradorDAO dao = new AdministradorDAO();
	
	public ArrayList<Administrador> getAdministradores() throws SQLException {
		
		return dao.getAdministradores();
		
	}

}
