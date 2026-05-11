package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Administrador;

public class AdministradorDAO {

	public ArrayList<Administrador> getAdministradores() {

		ArrayList<Administrador> lista = new ArrayList<>();

		String sql = "SELECT * FROM usuarios WHERE rol = 0";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery(sql)) {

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
