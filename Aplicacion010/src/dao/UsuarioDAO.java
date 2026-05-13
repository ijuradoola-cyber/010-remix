package dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Usuario;

public class UsuarioDAO {

	public void crearUsuario(Usuario u) {
		boolean yets = true;
		int num = u.getRol();
		String sql = "INSERT INTO usuarios VALUES (?,?,?,?,?,?,?,?,?)";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, u.getDni());
			ps.setString(2, u.getNombre());
			ps.setString(3, u.getApellidos());
			ps.setString(4, u.getUsername());
			ps.setString(5, u.getContrasena());
			ps.setString(6, u.getTelefono());
			ps.setString(7, u.getDireccion());
			ps.setString(8, u.getCorreo());
			if (num == 1) {
				ps.setString(9, "Trabajador");
			} else {
				ps.setString(9, "Administrador");
			}

			ps.executeUpdate();

		} catch (SQLException e) {
			yets = false;
			System.out.println("Error en el metodo crearUsuario(usuario): " + e.getMessage());

		}

		if (yets) {
			String insert = "INSERT INTO usuarios VALUES ('" + u.getDni() + "','" + u.getNombre() + "','"
					+ u.getApellidos() + "','" + u.getUsername() + "','" + u.getContrasena() + "','" + u.getTelefono()
					+ "','" + u.getDireccion() + "','" + u.getCorreo() + "'," + u.getRol() + ")";

			escribirInsert(insert);
		}

	}

	public void eliminarUsuario(String dniEliminar) {

		String sql = "DELETE FROM usuarios WHERE dni = ?";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, dniEliminar);

			ps.executeUpdate();

		} catch (SQLException e) {

			System.out.println("Error en el metodo eliminarUsuario(usuario): " + e.getMessage());

		}

	}

	public void modificarUsuario(Usuario u) {
		int num = 0;
		num = u.getRol();
		String sql = "UPDATE usuarios SET nombre = ?, apellidos = ?, username = ?, contrasena = ?, telefono = ?,"
				+ "direccion = ?, correo = ?, rol = ? WHERE dni = ?";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, u.getNombre());
			ps.setString(2, u.getApellidos());
			ps.setString(3, u.getUsername());
			ps.setString(4, u.getContrasena());
			ps.setString(5, u.getTelefono());
			ps.setString(6, u.getDireccion());
			ps.setString(7, u.getCorreo());

			if (num == 1) {
				ps.setString(8, "Trabajador");
			} else {
				ps.setString(8, "Administrador");
			}
			ps.setString(9, u.getDni());

			ps.executeUpdate();

		} catch (SQLException e) {

			System.out.println("Error en el metodo modificarUsuario(usuario): " + e.getMessage());

		}

	}

	public void escribirInsert(String insert) {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("historial_Inserts.txt", true));
			bw.write(insert + "\n");
			bw.flush();
			bw.close();
		} catch (IOException e) {
			System.out.println("Error al escribir el Insert en el fichero");
			e.printStackTrace();
		}
	}
	
	public Usuario comprobarLogin (String usu, String passwd) {
		
		String sql = "SELECT * FROM usuarios WHERE username = ? AND contrasena = ?";
		
		try (Connection con = Conexion.getConexion();
			PreparedStatement ps = con.prepareStatement(sql)) {
			
			ps.setString(1, usu);
			ps.setString(2, passwd);
			
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				
				Usuario usuLogin = new Usuario();
				
				usuLogin.setDni(rs.getString("dni"));
				usuLogin.setNombre(rs.getString("nombre"));
				usuLogin.setApellidos(rs.getString("apellidos"));
				usuLogin.setUsername(rs.getString("username"));
				usuLogin.setContrasena(rs.getString("contrasena"));
				usuLogin.setTelefono(rs.getString("telefono"));
				usuLogin.setDireccion(rs.getString("direccion"));
				usuLogin.setCorreo(rs.getString("correo"));
				usuLogin.setRol(rs.getInt("rol"));
				
				return usuLogin;
				
			}
			
		} catch (SQLException e) {
			
			System.out.println("Error en el metodo comprobarLogin(usu,passwd): " + e.getMessage());
			
		}
		
		return null;
		
	}

}
