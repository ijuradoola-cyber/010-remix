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
	 * @return Retorna true si se ha podido crear la consulta y false si ha fallado
	 */
	public boolean crearConsulta(Consulta c) {

		String sql = "INSERT INTO consultas VALUES (?,?,?,?,?)";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, c.getCodConsulta());
			ps.setString(2, c.getIdioma());
			ps.setString(3, c.getFecha());
			ps.setString(4, c.getDniUsuario());
			ps.setString(5, c.getCodTema());

			ps.executeUpdate();

			String insert = "INSERT INTO consultas VALUES ('" + c.getCodConsulta() + "','" + c.getIdioma() + "','"
					+ c.getFecha() + "','" + c.getDniUsuario() + "','" + c.getCodTema() + "');";

			escribirInsert(insert);

			return true;
			
		} catch (SQLException e) {

			System.out.println("Error en el metodo crearConsulta(consulta): " + e.getMessage());
			
		}
		
		return false;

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

	/**
	 * Método para generar códigos de forma autoincremental en formato "1 letra + 9
	 * dígitos". Recorre la base de datos hasta encontrar el código más alto y sumar
	 * uno.
	 * 
	 * @return "A000000001" si no existen consultas. El código más alto posible en
	 *         caso contrario.
	 */
	public String generarSiguienteCodConsulta() {

		ArrayList<Consulta> lista = getConsultas();

		// Si la lista está vacía
		if (lista.isEmpty()) {
			return "A000000001";
		}

		// Buscamos el código más alto
		String codMax = "A000000000";
		for (Consulta c : lista) {
			if (c.getCodConsulta() != null && c.getCodConsulta().compareTo(codMax) > 0) {
				codMax = c.getCodConsulta();
			}
		}

		// Separamos la letra y el número
		char letra = codMax.charAt(0);
		int numero = Integer.parseInt(codMax.substring(1));

		// Sumamos 1 al número
		numero++;

		// Si el número se pasa de 999999999, subimos letra y reiniciamos
		if (numero > 999999999) {
			if (letra == 'Z') {
				// Ya no se puede generar más
				return null;
			}
			letra++;
			numero = 1;
		}

		// Formateamos: 1 letra + 9 dígitos rellenando con ceros a la izquierda
		return letra + String.format("%09d", numero);

	}
	
	/**
	 * Metodo para actualizar las consultas desde la tabla del menu del trabajador
	 * 
	 * @param codCons Codigo de consulta
	 * @param idioma Idioma de la llamada
	 * @param codTema Codigo del tema de la llamada
	 */
	public void actualizarConsulta(String codCons,String idioma, String codTema) {

		Connection con = Conexion.getConexion();

		String sql = "UPDATE consultas SET idioma = ?, cod_tema = ? WHERE cod_consulta = ?";
		
		try {
		
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, idioma);
			ps.setString(2, codTema);
			ps.setString(3, codCons);
			
			ps.executeUpdate();
			
			ps.close();
			con.close();
			
		} catch (Exception e) {
		
			e.printStackTrace();
		
		}
		
	}

}
