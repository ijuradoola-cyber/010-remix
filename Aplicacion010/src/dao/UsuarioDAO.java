package dao;

import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Usuario;

/**
 * Clase para la gestión de los usuarios de la base de datos.
 * 
 * Permite:
 * <ul>
 * <li>Obtener todos los usuarios.</li>
 * <li>Crear usuarios.</li>
 * <li>Eliminar usuarios.</li>
 * <li>Modificar usuarios.</li>
 * <li>Recopilar los inserts a la base de datos.</li>
 * <li>Comprobar que tipo de usuario se loguea.</li>
 * <li>Crear y cargar copias de seguridad.</li>
 * </ul>
 * 
 * @author Iker
 * @version 1.0
 * @since 15-05-2026
 */
public class UsuarioDAO {

	/**
	 * Método que permite obtener todos los usuarios. Realiza una consulta a la base
	 * de datos, recoge todos los usuarios en forma de ArrayList y los devuelve.
	 * 
	 * @return ArrayList que contiene todos los usuarios.
	 * @throws SQLException si no se consiguió ejecutar la consulta select.
	 */
	public ArrayList<Usuario> getUsuarios() {

		ArrayList<Usuario> listaUsu = new ArrayList<>();

		String sql = "SELECT * FROM usuarios";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Usuario u = new Usuario();

				u.setDni(rs.getString("dni"));
				u.setNombre(rs.getString("nombre"));
				u.setApellidos(rs.getString("apellidos"));
				u.setContrasena(rs.getString("contrasena"));
				u.setUsername(rs.getString("username"));
				u.setDireccion(rs.getString("direccion"));
				u.setTelefono(rs.getString("telefono"));
				u.setCorreo(rs.getString("correo"));
				u.setRol(rs.getInt("rol"));

				listaUsu.add(u);

			}

		} catch (SQLException e) {

			System.out.println("Ha habido un problema en el metodo getUsuarios(): " + e.getMessage());

		}

		return listaUsu;

	}

	/**
	 * Metodo que permite insertar un usuario en la base de datos. Prepara una
	 * consulta, introduce la información del usuario a insertar y ejecuta la
	 * consulta. Imprime la consulta en un fichero.
	 * 
	 * @param u Objeto Usuario del que se obtendrá la información requerida para
	 *          realizar la consulta.
	 * @throws SQLException si no se consiguió ejecutar la consulta insert.
	 */
	public void crearUsuario(Usuario u) {
		boolean yes = true;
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
			ps.setInt(9, u.getRol());

			ps.executeUpdate();

		} catch (SQLException e) {
			yes = false;
			System.out.println("Error en el metodo crearUsuario(usuario): " + e.getMessage());

		}

		if (yes) {
			String insert = "INSERT INTO usuarios VALUES ('" + u.getDni() + "','" + u.getNombre() + "','"
					+ u.getApellidos() + "','" + u.getUsername() + "','" + u.getContrasena() + "','" + u.getTelefono()
					+ "','" + u.getDireccion() + "','" + u.getCorreo() + "'," + u.getRol() + ")";

			escribirInsert(insert);
		}

	}

	/**
	 * Método que permite eliminar un usuario en la base de datos. Prepara una
	 * consulta, introduce el dni del usuario a eliminar y ejecuta la consulta.
	 * 
	 * @param dniEliminar DNI del usuario a eliminar.
	 * @throws SQLException si no se consiguió ejecutar la consulta delete.
	 */
	public void eliminarUsuario(String dniEliminar) {

		String sql = "DELETE FROM usuarios WHERE dni = ?";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, dniEliminar.toUpperCase());

			ps.executeUpdate();

		} catch (SQLException e) {

			System.out.println("Error en el metodo eliminarUsuario(usuario): " + e.getMessage());

		}

	}

	/**
	 * Método que permite actualizar un usuario concreto. Prepara una consulta, le
	 * introduce los valores nuevos y ejecuta la consulta.
	 * 
	 * @param u Objeto Usuario con los parámetros nuevos parámetros del usuario.
	 * @throws SQLException si no se consiguió ejecutar la consulta update.
	 */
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
			ps.setInt(8, u.getRol());
			ps.setString(9, u.getDni());

			ps.executeUpdate();

		} catch (SQLException e) {

			System.out.println("Error en el metodo modificarUsuario(usuario): " + e.getMessage());

		}

	}

	/**
	 * Método que permite escribir las consultas realizadas a la base de datos en un
	 * fichero (historial_Inserts.txt) sin sobreescribirlo (solo se utiliza para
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
	 * Método para comprobar login. Primero lo intenta conectandose a la DB, si lo
	 * consigue y el usuario se loguea sustituye el antiguo fichero binario
	 * (uridadUsuarios.dat) por uno con información nueva; si no pudo conectarse,
	 * utiliza el fichero binario para que el usuario pueda loguearse.
	 * 
	 * @param usu    Nombre del usuario.
	 * @param passwd Contraseña del usuario.
	 * @return Usuario con los datos del usuario logueado, o null si no se pudo
	 *         loguear
	 * @throws SQLException Si no se pudo loguear con la DB.
	 */
	public Usuario comprobarLogin(String usu, String passwd) {

		Usuario usuLogin = new Usuario();

		boolean conexion = false;

		File file = new File("backup/copiaSeguridadUsuarios.dat");

		String sql = "SELECT * FROM usuarios WHERE username = ? AND contrasena = ?";

		try (Connection con = Conexion.getConexion()) {

			if (con != null) {

				PreparedStatement ps = con.prepareStatement(sql);
				{

					ps.setString(1, usu);
					ps.setString(2, passwd);

					ResultSet rs = ps.executeQuery();

					if (rs.next()) {

						usuLogin.setDni(rs.getString("dni"));
						usuLogin.setNombre(rs.getString("nombre"));
						usuLogin.setApellidos(rs.getString("apellidos"));
						usuLogin.setUsername(rs.getString("username"));
						usuLogin.setContrasena(rs.getString("contrasena"));
						usuLogin.setTelefono(rs.getString("telefono"));
						usuLogin.setDireccion(rs.getString("direccion"));
						usuLogin.setCorreo(rs.getString("correo"));
						usuLogin.setRol(rs.getInt("rol"));

						file.delete();
						System.out.println("Archivo eliminado con éxito.");

						ArrayList<Usuario> listaUsu = getUsuarios();

						crearCopia(listaUsu);

						return usuLogin;

					}

				}

			}

		} catch (SQLException e) {

			System.out.println("Error al establecer conexion con la base de datos: " + e.getMessage());

		}

		if (!conexion) {

			System.out.println("Se iniciará sesion con la copia de seguridad...");

			ArrayList<Usuario> listaUsu = cargarCopia();

			for (Usuario u : listaUsu) {

				if (usu.equals(u.getUsername()) && passwd.equals(u.getContrasena())) {

					return usuLogin;

				}

			}

		}

		return null;

	}

	// Metodos de ficheros binarios

	/**
	 * Método para crear copia de seguridad en un fichero binario
	 * (copiaSeguridadUsuarios.dat). Recorre el ArrayList lleno de usuarios y guarda
	 * todos sus datos.
	 * 
	 * @param listaUsu ArrayList de usuarios que se guardarán en el fichero binario.
	 * @throws IOException si hubo un error al crear la copia.
	 */
	public void crearCopia(ArrayList<Usuario> listaUsu) {

		File file = new File("backup/copiaSeguridadUsuarios.dat");

		try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {

			for (Usuario u : listaUsu) {

				dos.writeUTF(u.getDni());
				dos.writeUTF(u.getNombre());
				dos.writeUTF(u.getApellidos());
				dos.writeUTF(u.getUsername());
				dos.writeUTF(u.getContrasena());
				dos.writeUTF(u.getTelefono());
				dos.writeUTF(u.getDireccion());
				dos.writeUTF(u.getCorreo());
				dos.writeInt(u.getRol());

			}

			System.out.println("Backup de usuarios creado");

		} catch (IOException e) {

			System.out.println("Error en el metodo crearCopia(): " + e.getMessage());

		}

	}

	/**
	 * Método para restaurar la copia de seguridad que se guardó con formato binario
	 * en el fichero "copiaSeguridadUsuarios.dat" y devolver los usuarios con sus
	 * datos.
	 * 
	 * @return Si el fichero existe devuelve un ArrayList de Usuario con los
	 *         usuarios que se guardaron en el fichero binario. En caso contrario se
	 *         devuelve un ArrayList vacío.
	 * @throws IOException si no se pudo cargar la información del fichero
	 *                     existente.
	 */
	public ArrayList<Usuario> cargarCopia() {

		ArrayList<Usuario> listaUsu = new ArrayList<>();

		File file = new File("backup/copiaSeguridadUsuarios.dat");

		if (!file.exists()) {

			System.out.println("No existe el fichero de backup.");
			return listaUsu; // Se envia el ArrayList vacio para que no de error al poner null

		}

		try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {

			// Dis.available comprueba que sigue habiendo lineas para leer
			while (dis.available() > 0) {

				String dni = dis.readUTF();
				String nombre = dis.readUTF();
				String apellidos = dis.readUTF();
				String username = dis.readUTF();
				String contrasena = dis.readUTF();
				String telefono = dis.readUTF();
				String direccion = dis.readUTF();
				String correo = dis.readUTF();
				int rol = dis.readInt();

				Usuario usu = new Usuario(dni, nombre, apellidos, username, contrasena, telefono, direccion, correo,
						rol);

				listaUsu.add(usu);

			}

		} catch (IOException e) {

			System.out.println("Finalizada la lectura del backup o error: " + e.getMessage());

		}

		return listaUsu;

	}

}
