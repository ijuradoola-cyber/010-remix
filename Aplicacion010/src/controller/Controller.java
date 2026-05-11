package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.AdministradorDAO;
import dao.ConsultaDAO;
import dao.TrabajadorDAO;
import dao.UsuarioDAO;
import model.Administrador;
import model.Consulta;
import model.Trabajador;
import model.Usuario;

public class Controller {

	private AdministradorDAO daoAdmin = new AdministradorDAO();
	private TrabajadorDAO daoTrabajador = new TrabajadorDAO();
	private ConsultaDAO daoConsulta = new ConsultaDAO();
	private UsuarioDAO daoUsu = new UsuarioDAO();

	public ArrayList<Administrador> getAdministradores() throws SQLException {

		return daoAdmin.getAdministradores();

	}

	public ArrayList<Trabajador> getTrabajadores() throws SQLException {

		return daoTrabajador.getTrabajadores();

	}

	public ArrayList<Consulta> getConsultas() throws SQLException {

		return daoConsulta.getConsultas();

	}

	public void crearUsuario(String[] datos) {

		Usuario usu = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
				Integer.parseInt(datos[8]));

		daoUsu.crearUsuario(usu);

	}

	public void eliminarUsuario(String dniEliminar) {

		daoUsu.eliminarUsuario(dniEliminar);

	}

	public void modificarUsuario(String[] datos) {

		Usuario usu = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
				Integer.parseInt(datos[8]));

		daoUsu.modificarUsuario(usu);

	}

}
