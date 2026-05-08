package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.AdministradorDAO;
import dao.ConsultaDAO;
import dao.TrabajadorDAO;
import model.Administrador;
import model.Consulta;
import model.Trabajador;

public class Controller {
	
	private AdministradorDAO daoAdmin = new AdministradorDAO();
	private TrabajadorDAO daoTrabajador = new TrabajadorDAO();
	private ConsultaDAO daoConsulta = new ConsultaDAO();
	
	public ArrayList<Administrador> getAdministradores() throws SQLException {
		
		return daoAdmin.getAdministradores();
		
	}
	
	public ArrayList<Trabajador> getTrabajadores() throws SQLException {
		
		return daoTrabajador.getTrabajadores();
		
	}
	
	public ArrayList<Consulta> getConsultas() throws SQLException {
		
		return daoConsulta.getConsultas();
		
	}

}
