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

/**
 * Clase para administrar las consultas de la base de datos.
 * 
 * Permite:
 * <ul>
 * <li>Recibir las consultas.</li>
 * <li>Crear consultas.</li>
 * </ul>
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class ConsultaDAO {

	/**
	 * Método permite obtener todas las consultas. Realiza una consulta a la base de
	 * datos, recoge todas las consultas con el nombre del tema y su departamento en
	 * forma de ArrayList y los devuelve.
	 * 
	 * @return ArrayList que contiene todas las consultas.
	 * @throws SQLException si no se consiguió ejecutar la consulta select.
	 */
	public ArrayList<Consulta> getConsultas() {

		ArrayList<Consulta> lista = new ArrayList<>();

		String sql = "SELECT c.cod_consulta, c.idioma, c.fecha, c.dni_usuario, t.* FROM consultas c "
				+ "INNER JOIN temas t ON t.cod_tema = c.cod_tema";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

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

	/**
	 * Metodo que permite insertar una consulta (de una llamada) en la tabla
	 * consulta de la base de datos. Prepara una consulta (a la base de datos),
	 * introduce la información de la consulta (de llamada) a insertar y ejecuta la
	 * consulta (a la base de datos). Imprime la consulta en un fichero.
	 * 
	 * @param c Objeto consulta (de llamada) del que se obtendrá la información
	 *          requerida para realizar la consulta a la base de datos.
	 * @throws SQLException si no se consiguió ejecutar la consulta insert.
	 */
	public void crearConsulta(Consulta c) {
		boolean yes = true;

		String sql = "INSERT INTO consultas VALUES (?,?,?,?,?)";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, c.getCodConsulta());
			ps.setString(2, c.getIdioma());
			ps.setString(3, c.getFecha());
			ps.setString(4, c.getDniUsuario());
			ps.setString(5, c.getCodTema());

			ps.executeUpdate();

		} catch (SQLException e) {
			yes = false;
			System.out.println("Error en el metodo crearConsulta(consulta): " + e.getMessage());

		}

		if (yes) {
			String insert = "INSERT INTO consultas VALUES ('" + c.getCodConsulta() + "','" + c.getIdioma() + "','"
					+ c.getFecha() + "','" + c.getDniUsuario() + "','" + c.getCodTema() + "');";

			escribirInsert(insert);
		}

	}

	/**
	 * Método que permite escribir las consultas realizadas a la base de datos en un
	 * fichero (historial_Inserts.txt sin sobreescribirlo (solo se utiliza para
	 * inserts).
	 * 
	 * @param insert String que contiene la consulta insert que se realizó a la base
	 *               de datos.
	 * @throws IOException si no se pudo escribir el fichero.
	 */
	public void escribirInsert(String insert) {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("inserts/historial_Inserts.txt", true));
			bw.write(insert + "\n");
			bw.flush();
			bw.close();
		} catch (IOException e) {
			System.out.println("Error al escribir el Insert en el fichero");
			e.printStackTrace();
		}
	}

}
