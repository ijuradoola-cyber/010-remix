package dao;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import model.Tema;
import model.TemaWrapper;

/**
 * Clase para administrar los temas de la base de datos.
 * 
 * Permite:
 * <ul>
 * <li>Recibir todos los temas.</li>
 * <li>Crear temas.</li>
 * <li>Eliminar temas.</li>
 * <li>Modificar temas.</li>
 * <li>Recopilar los inserts</li>
 * </ul>
 * 
 * @author Unax
 * @version 1.0
 * @since 15-05-2026
 */
public class TemaDAO {

	/**
	 * Método que permite obtener todos los temas con absolutamente toda su
	 * información. Realiza una consulta a la base de datos, recoge todos los temas
	 * con toda su información en forma de ArrayList y los devuelve.
	 * 
	 * @return ArrayList que contiene todos los temas.
	 * @throws SQLException si no se consiguió ejecutar la consulta select.
	 */
	public ArrayList<Tema> getTemasCompletos() {

		ArrayList<Tema> lista = new ArrayList<>();

		String sql = "SELECT * FROM temas;";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Tema t = new Tema();

				t.setCodTema(rs.getString("cod_tema"));
				t.setNombre(rs.getString("nombre"));
				t.setTipo(rs.getString("tipo"));

				lista.add(t);

			}

		} catch (SQLException e) {

			System.out.println("Error en el metodo getTemasCompletos(): " + e.getMessage());

		}

		return lista;

	}

	/**
	 * Método que permite obtener todos los temas pero solo con sus nombres y tipos.
	 * Realiza una consulta a la base de datos, recoge todos los temas con sus
	 * nombres y tipos en forma de ArrayList y los devuelve.
	 * 
	 * @return ArrayList que contiene todos los temas.
	 * @throws SQLException si no se consiguió ejecutar la consulta select.
	 */
	public ArrayList<Tema> getTemas() {

		ArrayList<Tema> lista = new ArrayList<>();

		String sql = "SELECT NOMBRE, TIPO FROM temas;";

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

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

	/**
	 * Metodo que permite insertar un tema en la base de datos. Prepara una
	 * consulta, introduce la información del tema a insertar y ejecuta la consulta.
	 * Imprime la consulta en un fichero. Devuelve si salió bien o no.
	 * 
	 * @param t Objeto tema del que se obtendrá la información requerida para
	 *          realizar la consulta.
	 * @throws SQLException si no se consiguió ejecutar la consulta insert.
	 * @return True si el método se ejecutó correctamente. False en caso contrario.
	 */
	public boolean crearTema(Tema t) {

		String sql = "INSERT INTO temas VALUES (?,?,?)";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, t.getCodTema());
			ps.setString(2, t.getNombre());
			ps.setString(3, t.getTipo());

			ps.executeUpdate();

			String insert = "INSERT INTO temas VALUES ('" + t.getCodTema() + "','" + t.getNombre() + "','" + t.getTipo()
					+ "')";

			escribirInsert(insert);

			return true;
		} catch (SQLException e) {
			System.out.println("Error en el metodo crearTema(tema): " + e.getMessage());

			return false;
		}

	}

	/**
	 * Método que permite eliminar un tema en la base de datos. Prepara una
	 * consulta, introduce el nombre del tema a eliminar y ejecuta la consulta.
	 * Devuelve si salió bien, no afectó a ninguna línea o hubo un error.
	 * 
	 * @param name Nombre del tema a eliminar.
	 * @throws SQLException si no se consiguió ejecutar la consulta delete.
	 * @return 0 si todo va bien. 1 si se jecutó pero no afectó. 2 hubo un error.
	 */
	public int eliminarTema(String name) {

		String sql = "DELETE FROM temas WHERE nombre = ?";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);

			int num = ps.executeUpdate();

			if (num == 0) {
				return 1;
			} else {
				return 0;
			}

		} catch (SQLIntegrityConstraintViolationException e) {
			System.out.println("Error por intentar eliminar FK: " + e.getMessage());
			return 1;
		} catch (SQLException e) {

			System.out.println("Error en el metodo eliminarTema(tema): " + e.getMessage());

			return 2;
		}

	}

	/**
	 * Método que permite actualizar el nombre de un tema. Prepara una consulta, la
	 * introduce el nombre nuevo y el actual y ejecuta la consulta. Devuelve si
	 * salió bien o no.
	 * 
	 * @param datos Array de Strings que contiene el nuevo nombre y el nombre por el
	 *              que se buscará el tema.
	 * @throws SQLException si no se consiguió ejecutar la consulta update.
	 * @return True si el método se ejecutó correctamente. False en caso contrario.
	 */
	public boolean modificarTema(String[] datos) {

		String sql = "UPDATE temas SET nombre =? WHERE nombre=?;";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, datos[1]);
			ps.setString(2, datos[0]);

			ps.executeUpdate();

			return true;

		} catch (SQLException e) {
			System.out.println("Error en el metodo modificarTema(tema): " + e.getMessage());

			return false;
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
	 * Devuelve una lista con los nombres de los tramites o otros departamentos
	 * dependiendo del numero introducido por parametro.
	 * 
	 * @param opcion Se introduce un 0 para que la funcion devuelva los tramites,
	 *               un 1 para que devuelva los otros departamentos y un 2 para devolver todos
	 * @return Retorna un ArrayList de tipo String con los nombres
	 */
	public ArrayList<String> getSailakTramiteak(int opcion) {

		ArrayList<String> lista = new ArrayList<>();

		String sql = "";

		switch (opcion) {

		case 0 -> sql = "SELECT nombre FROM temas WHERE tipo = 'Tramiteak'";
		case 1 -> sql = "SELECT nombre FROM temas WHERE tipo = 'Sailak'";
		case 2 -> sql = "SELECT nombre FROM temas";

		}

		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				String dato = rs.getString("nombre");

				lista.add(dato);

			}

		} catch (SQLException e) {

			System.out.println("Error en el metodo getSailakTramiteak(): " + e.getMessage());

		}

		return lista;

	}

	/**
	 * Método para generar códigos de forma autoincremental en formato "1 letra + 9
	 * dígitos". Recorre la base de datos hasta encontrar el código más alto y sumar
	 * uno.
	 * 
	 * @return "A000000001" si no existen consultas. El código más alto posible en
	 *         caso contrario.
	 */
	public String generarCodTema() {

		ArrayList<Tema> lista = getTemasCompletos();

		// Si la lista está vacía
		if (lista.isEmpty()) {
			return "A000000001";
		}

		// Buscamos el código más alto
		String codMax = "A000000000";
		for (Tema t : lista) {
			if (t.getCodTema() != null && t.getCodTema().compareTo(codMax) > 0) {
				codMax = t.getCodTema();
			}
		}

		// Separamos la letra y el número
		char letra = codMax.charAt(0);
		int numero = Integer.parseInt(codMax.substring(1));

		// Sumamos 1 al número
		numero++;

		// Si el número se pasa de 999999999, subimos letra y reiniciamos
		if (numero > 999999999) {
			letra++;
			numero = 1;
		}

		// Formateamos: 1 letra + 9 dígitos rellenando con ceros a la izquierda
		return letra + String.format("%09d", numero);

	}

	/**
	 * Devuelve un objeto de tipo Tema introduciendo por paramentro el nombre del
	 * tema que quieres obtener.
	 * 
	 * @param nomTema Nombre del tema en formato String
	 * @return Objeto de tipo Tema del nombre introducido y la informacion
	 *         pertinente.
	 */
	public Tema devolverTema(String nomTema) {

		Tema t = new Tema();

		String sql = "SELECT * FROM temas WHERE nombre = ?";

		try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, nomTema);

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					t.setCodTema(rs.getString("cod_tema"));
					t.setNombre(rs.getString("nombre"));
					t.setTipo(rs.getString("tipo"));

				}

			}

		} catch (SQLException e) {

			System.out.println("Error en el metodo devolverTema(nomTema): " + e.getMessage());


		}

		return t;

	}

	/**
	 * Funcion encargada de generar un XML pasandole un ArrayList de tipo Tema
	 * 
	 * @param ArrayList<Tema> Lista de temas
	 */
	public boolean generarXML(ArrayList<Tema> listaTemas) {// 1. Instanciar el mapper, clase para leer y escribir un XML
		XmlMapper xmlMapper = new XmlMapper();

		// 2. indentacion para darle formato al xml, tabulado etc.
		xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);

		// 3. Declaro el objeto wrapper y a este le paso la lista de
		// sesiones.
		TemaWrapper xml = new TemaWrapper(listaTemas);

		// 4. Exportar a archivo
		try {

			xmlMapper.writeValue(new File("tabla.xml"), xml);
			
			return true;

		} catch (StreamWriteException e) { // Error al escribir los datos

			System.out.println("Error en generar XML" + e);
			// logger.severe("Error en generar el XML.");

		} catch (DatabindException e) { // Error durante el mapeo de los objetos

			System.out.println("Error en generar XML" + e);
			// logger.severe("Error en generar el XML.");

		} catch (IOException e) {

			System.out.println("Error en generar XML" + e);
			// logger.severe("Error en generar el XML.");

		}
		
		return false;
		
	}
	
	/**
     * Carga el XML del formulario web y guarda los campos en la DB
     * 
     * @param fichero XML con los campos
     */
    public boolean importarXml(File fichero) {
        
    	try {
    		
            XmlMapper xmlMapper = new XmlMapper();
            Tema temaXml = xmlMapper.readValue(fichero, Tema.class);

            // Creamos el objeto y llamamos a crearReserva
            Tema t = new Tema(
            	generarCodTema(),
                temaXml.getNombre(),
                temaXml.getTipo()
            );

            crearTema(t);
            
            return true;

        } catch (IOException e) {
            System.err.println("Error al importar XML: " + e.getMessage());
            //logger.severe("Error al importar el XML de reservas."  + e.getMessage());
        }
    	
    	return false;
    	
    }
    
   /**
    * Clase para obtener la relacion de cod_tema y nombre de tema
    * 
    * @return Retorna HashMap<String, String> con la relacion entre el codigo de tema y nombre de tema
    */
	public HashMap<String, String> getMapaTemas() {

		HashMap<String, String> mapa = new HashMap<>();

		Connection con = Conexion.getConexion();

		String sql = "SELECT cod_tema, nombre FROM temas";

		try {

			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				mapa.put(
					rs.getString("nombre"),
					rs.getString("cod_tema")
				);

			}

		} catch (Exception e) {
			
			System.out.println("Error en el metodo getMapaTemas(): " + e.getMessage());
			
		}

		return mapa;
	}
}

