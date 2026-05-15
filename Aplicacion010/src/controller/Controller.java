package controller;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.*;
import model.*;

/**
 * Controller para probar las conexiones antes de hacer los controladores
 * individuales de cada ventana.
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class Controller {

	/**
	 * DAO del administrador
	 */
	private AdministradorDAO daoAdmin = new AdministradorDAO();
	/**
	 * DAO del trabajador
	 */
	private TrabajadorDAO daoTrabajador = new TrabajadorDAO();
	/**
	 * DAO de la consulta
	 */
	private ConsultaDAO daoConsulta = new ConsultaDAO();
	/**
	 * DAO del usuario
	 */
	private UsuarioDAO daoUsu = new UsuarioDAO();
	/**
	 * DAO del tema
	 */
	private TemaDAO daoTema = new TemaDAO();

	/**
	 * Se comunica con el DAO para devolver una lista con todos los administradores.
	 * 
	 * @return ArrayList de Administrador con todos los administradores.
	 * @throws SQLException Si no funcionó el método getAdministradores() del DAO.
	 */
	public ArrayList<Administrador> getAdministradores() throws SQLException {

		return daoAdmin.getAdministradores();

	}

	/**
	 * Se comunica con el DAO para devolver una lista con todos los trabajadores.
	 * 
	 * @return ArrayList de Trabajador con todos los trabajadores.
	 * @throws SQLException Si no funcionó el método getTrabajadores() del DAO.
	 */
	public ArrayList<Trabajador> getTrabajadores() throws SQLException {

		return daoTrabajador.getTrabajadores();

	}

	/**
	 * Se comunica con el DAO para devolver una lista con todas las consultas.
	 * 
	 * @return ArrayList de Consulta con todas las consultas.
	 * @throws SQLException Si no funciono el método getConsultas() del DAO.
	 */
	public ArrayList<Consulta> getConsultas() throws SQLException {

		return daoConsulta.getConsultas();

	}

	/**
	 * Se comunica con el DAO para devolver una lista con todos los temas.
	 * 
	 * @return ArrayList de Temas con todos los temas.
	 * @throws SQLException Si no funciono el método getTemas() del DAO.
	 */
	public ArrayList<Tema> getTemas() throws SQLException {

		return daoTema.getTemas();

	}

	/**
	 * Se comunica con el DAO para crear un usuario. Convierte el Array de Strings
	 * en los atributos para el constructor del usuario.
	 * 
	 * @param datos Array de Strings que contiene los datos que usará el
	 *              constructor.
	 */
	public void crearUsuario(String[] datos) {

		Usuario usu = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
				Integer.parseInt(datos[8]));

		daoUsu.crearUsuario(usu);

	}

	/**
	 * Se comunica con el DAO para crear un tema. Convierte el Array de Strings en
	 * los atributos para el constructor del tema.
	 * 
	 * @param datos Array de Strings que contiene los datos que usará el
	 *              constructor.
	 */
	public void crearTema(String[] datos) {

		Tema tem = new Tema(datos[0], datos[1], datos[2]);

		daoTema.crearTema(tem);

	}

	/**
	 * Se comunica con el DAO para crear una consulta. Convierte el Array de Strings
	 * en los atributos para el constructor de la consulta.
	 * 
	 * @param datos Array de Strings que contiene los datos que usará el
	 *              constructor.
	 */
	public void crearConsulta(String[] datos) {

		Consulta con = new Consulta();

		con.setCodConsulta(datos[0]);
		con.setIdioma(datos[1]);
		con.setFecha(datos[2]);
		con.setDniUsuario(datos[3]);
		con.setCodTema(datos[4]);

		daoConsulta.crearConsulta(con);
	}

	/**
	 * Compara si exísten DNIs iguales en las listas de los distintos tipos de
	 * usuarios y se comunica con el DAO par eliminar un usuario según su DNI.
	 * Devuelve el resultado de búsqueda.
	 * 
	 * @param dni DNI a comparar entre los usuarios.
	 * @return True si se encontró el dni. False en caso contrario.
	 */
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

	/**
	 * Recibe el nombre de un tema y se comunica con el DAO para eliminarlo.
	 * 
	 * @param name Nombre del tema que se quiere eliminar.
	 */
	public void eliminarTema(String name) {

		daoTema.eliminarTema(name);

	}

	/**
	 * Método que se comunica con DAO para modificar un usuario. Recibe unos datos,
	 * crea un objeto Usuario con ellos y lo envía para ser modificado.
	 * 
	 * @param datos Array de Strings que servirá para el constructor.
	 */
	public void modificarUsuario(String[] datos) {

		Usuario usu = new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6], datos[7],
				Integer.parseInt(datos[8]));

		daoUsu.modificarUsuario(usu);

	}

	/**
	 * Método que se comunica con DAO para modificar un tema. Recibe unos datos y lo
	 * envía para modificar un tema concreto.
	 * 
	 * @param datos Array de Strings que se enviarán al DAO.
	 */
	public void modificarTema(String[] datos) {
		daoTema.modificarTema(datos);
	}

}
