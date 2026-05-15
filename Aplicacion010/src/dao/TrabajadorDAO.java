package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Trabajador;

/**
 * Clase para la gestión de los trabajadores de la base de datos. Permite
 * visualizar todos los trabajadores del sistema.
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class TrabajadorDAO {

	/**
	 * Método que realiza una consulta a la base de datos, recoge todos los
	 * trabajadores del sistema en forma de ArrayList y los devuelve.
	 * 
	 * @return ArrayList que contiene todos los trabajadores.
	 * @throws SQLException si no se consiguió ejecutar la consulta select.
	 */
	public ArrayList<Trabajador> getTrabajadores() {

		ArrayList<Trabajador> lista = new ArrayList<>();

		String sql = "SELECT * FROM usuarios WHERE rol = 1";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Trabajador t = new Trabajador();

				t.setDni(rs.getString("dni"));
				t.setNombre(rs.getString("nombre"));
				t.setApellidos(rs.getString("apellidos"));
				t.setContrasena(rs.getString("contrasena"));
				t.setUsername(rs.getString("username"));
				t.setDireccion(rs.getString("direccion"));
				t.setTelefono(rs.getString("telefono"));
				t.setCorreo(rs.getString("correo"));
				t.setRol(rs.getInt("rol"));

				lista.add(t);

			}

		} catch (SQLException e) {

			System.out.println("Ha habido un problema en el metodo getTrabajadores(): " + e.getMessage());

		}

		return lista;

	}

}
