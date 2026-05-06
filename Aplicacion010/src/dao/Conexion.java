package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

	private static final String URL = "jdbc:mysql://localhost:3306/a010";
	private static final String USER = "root";
	private static final String PASS = "";

	private static Connection conexion = null;

	public static Connection getConexion() {

		try {

			if (conexion == null || conexion.isClosed()) {

				conexion = DriverManager.getConnection(URL, USER, PASS);
				System.out.println("Conexión establecida con la base de datos.");

			}

		} catch (SQLException e) {

			System.out.println("Error al establecer conexión con la base de datos.: " + e.getMessage());

		}

		return conexion;
	}

}