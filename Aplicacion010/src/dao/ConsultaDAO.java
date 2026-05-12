package dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Consulta;
import model.Usuario;

public class ConsultaDAO {

	public ArrayList<Consulta> getConsultas() {

		ArrayList<Consulta> lista = new ArrayList<>();

		String sql = "SELECT c.cod_consulta, c.idioma, c.fecha, c.dni_usuario, t.*" + "FROM consultas c "
				+ "INNER JOIN temas t ON t.cod_tema = c.cod_tema";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery(sql)) {

			while (rs.next()) {

				Consulta c = new Consulta();

				c.setCodConsulta(rs.getString("cod_consulta"));
				c.setIdioma(rs.getString("idioma"));
				c.setFecha(rs.getString("fecha"));
				c.setDniUsuario(rs.getString("dni_usuario"));
				c.setCodTema(rs.getString("cod_tema"));
				c.setNomTema(rs.getString("nombre"));
				c.setDepartamento(rs.getString("tipo"));

				lista.add(c);

			}

		} catch (SQLException e) {

			System.out.println("Error en el metodo getConsultas(): " + e.getMessage());

		}

		return lista;

	}

	public void crearConsulta(Consulta c) {
		boolean yets = true;

		String sql = "INSERT INTO consultas VALUES (?,?,?,?,?)";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, c.getCodConsulta());
			ps.setString(2, c.getIdioma());
			ps.setString(3, c.getFecha());
			ps.setString(4, c.getDniUsuario());
			ps.setString(5, c.getCodTema());

			ps.executeUpdate();

		} catch (SQLException e) {
			yets = false;
			System.out.println("Error en el metodo crearConsulta(consulta): " + e.getMessage());

		}

		if (yets) {
			String insert = "INSERT INTO consultas VALUES ('" + c.getCodConsulta() + "','" + c.getIdioma() + "','"
					+ c.getFecha() + "','" + c.getDniUsuario() + "','" + c.getCodTema() + "');";

			escribirInsert(insert);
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
