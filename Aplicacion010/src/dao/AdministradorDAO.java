package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Administrador;

/**
 * Clase para la gestión de los administradores de la base de datos. Permite
 * visualizar todos los administradores del sistema.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class AdministradorDAO {

	/**
	 * Método que realiza una consulta a la base de datos, recoge todos los
	 * administradores del sistema en forma de ArrayList y los devuelve.
	 * 
	 * @return ArrayList que contiene todos los administradores.
	 * @throws SQLException si no se consiguió ejecutar la consulta select.
	 */
	public ArrayList<Administrador> getAdministradores() {

		ArrayList<Administrador> lista = new ArrayList<>();

		String sql = "SELECT * FROM usuarios WHERE rol = 0";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Administrador a = new Administrador();

				a.setDni(rs.getString("dni"));
				a.setNombre(rs.getString("nombre"));
				a.setApellidos(rs.getString("apellidos"));
				a.setContrasena(rs.getString("contrasena"));
				a.setUsername(rs.getString("username"));
				a.setDireccion(rs.getString("direccion"));
				a.setTelefono(rs.getString("telefono"));
				a.setCorreo(rs.getString("correo"));
				a.setRol(rs.getInt("rol"));

				lista.add(a);

			}

		} catch (SQLException e) {

			System.out.println("Ha habido un problema en el metodo getAdministradores(): " + e.getMessage());

		}

		return lista;

	}

}
