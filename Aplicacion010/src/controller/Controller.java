package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.*;
import model.*;

public class Controller {

	private AdministradorDAO daoAdmin = new AdministradorDAO();
	private TrabajadorDAO daoTrabajador = new TrabajadorDAO();
	private ConsultaDAO daoConsulta = new ConsultaDAO();
	private UsuarioDAO daoUsu = new UsuarioDAO();
	private TemaDAO daoTema = new TemaDAO();

	public ArrayList<Administrador> getAdministradores() throws SQLException {

		return daoAdmin.getAdministradores();

	}

	public ArrayList<Trabajador> getTrabajadores() throws SQLException {

		return daoTrabajador.getTrabajadores();

	}

	public ArrayList<Consulta> getConsultas() throws SQLException {

		return daoConsulta.getConsultas();

	}

	public ArrayList<Tema> getTemas() throws SQLException {

		return daoTema.getTemas();

	}

	public void crearUsuario(String[] datos) {

		Usuario usu = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
				Integer.parseInt(datos[8]));

		daoUsu.crearUsuario(usu);

	}

	public void crearTema(String[] datos) {

		Tema tem = new Tema(datos[0], datos[1], datos[2]);

		daoTema.crearTema(tem);

	}

	public void crearConsulta(String[] datos) {

		Consulta con = new Consulta();

		con.setCodConsulta(datos[0]);
		con.setIdioma(datos[1]);
		con.setFecha(datos[2]);
		con.setDniUsuario(datos[3]);
		con.setCodTema(datos[4]);

		daoConsulta.crearConsulta(con);
	}

	public boolean eliminarUsuario(String dni) {
		boolean yets = false;

		for (int i = 0; i < daoAdmin.getAdministradores().size(); i++) {
			if (dni.equalsIgnoreCase(daoAdmin.getAdministradores().get(i).getDni())) {
				yets = true;
			}
		}

		for (int i = 0; i < daoTrabajador.getTrabajadores().size(); i++) {
			if (dni.equalsIgnoreCase(daoTrabajador.getTrabajadores().get(i).getDni())) {
				yets = true;
			}
		}

		daoUsu.eliminarUsuario(dni);
		return yets;

	}

	public void eliminarTema(String name) {

		daoTema.eliminarTema(name);

	}

	public void modificarUsuario(String[] datos) {

		Usuario usu = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
				Integer.parseInt(datos[8]));

		daoUsu.modificarUsuario(usu);

	}

	public void modificarTema(String[] datos) {
		daoTema.modificarTema(datos);
	}

}
