package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase para establecer conexión del sistema con la base de datos.
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class Conexion {

	/**
	 * Ruta URL de la base de datos con la que se quiere establecer la conexión
	 */
	private static final String URL = "jdbc:mysql://localhost:3306/a010";

	/**
	 * Usuario con el que se accederá a la base de datos
	 */
	private static final String USER = "root";

	/**
	 * Contraseña del usuario para acceder a la base de datos
	 */
	private static final String PASS = "";

	/**
	 * Variable del tipo connection que se inicia como null, mas tarde recibirá la
	 * configuración de la conexión
	 */
	private static Connection conexion = null;

	/**
	 * Método que establece la configuración de la conexión y la devuelve.
	 * 
	 * @return la conexión con su configuración; null si no se pudo establecer.
	 * @throws SQLException si no se pudo establecer la conexión con la DB.
	 */
	public static Connection getConexion() {

		try {

			if (conexion == null || conexion.isClosed()) {

				conexion = DriverManager.getConnection(URL, USER, PASS);
				System.out.println("Conexión establecida con la base de datos.");

			}

		} catch (SQLException e) {

			System.out.println("Error al establecer conexión con la base de datos. " + e.getMessage());

		}

		return conexion;
	}

}