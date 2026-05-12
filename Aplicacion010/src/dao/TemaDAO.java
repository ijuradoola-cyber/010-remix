package dao;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;

import model.Tema;

public class TemaDAO {

	public ArrayList<Tema> getTemas() {

		ArrayList<Tema> lista = new ArrayList<>();

		String sql = "SELECT NOMBRE, TIPO FROM temas;";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery(sql)) {

			while (rs.next()) {

				Tema t = new Tema();

				t.setNombre(rs.getString("nombre"));
				t.setTipo(rs.getString("tipo"));

				lista.add(t);

			}

		} catch (SQLException e) {

			System.out.println("Error en el metodo getTemas(): " + e.getMessage());

		}

		return lista;

	}

	public void crearTema(Tema t) {
		boolean yets = true;

		String sql = "INSERT INTO temas VALUES (?,?,?)";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, t.getCodTema());
			ps.setString(2, t.getNombre());
			ps.setString(3, t.getTipo());

			ps.executeUpdate();

		} catch (SQLException e) {
			yets = false;
			System.out.println("Error en el metodo crearTema(tema): " + e.getMessage());

		}

		if (yets) {
			String insert = "INSERT INTO temas VALUES ('" + t.getCodTema() + "','" + t.getNombre() + "','" + t.getTipo()
					+ "')";

			escribirInsert(insert);
		}
	}

	public void eliminarTema(String name) {

		String sql = "DELETE FROM temas WHERE nombre = ?";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);

			ps.executeUpdate();

		} catch (SQLException e) {

			System.out.println("Error en el metodo eliminarTema(tema): " + e.getMessage());

		}

	}

	public void modificarTema(String[] datos) {

		String sql = "UPDATE temas SET nombre =? WHERE nombre=?;";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, datos[1]);
			ps.setString(2, datos[0]);

			ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("Error en el metodo modificarTema(tema): " + e.getMessage());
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
}
