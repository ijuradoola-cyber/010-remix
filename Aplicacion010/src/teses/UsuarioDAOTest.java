package teses;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import dao.UsuarioDAO;
import model.Usuario;

class UsuarioDAOTest {
	UsuarioDAO usuDAO = new UsuarioDAO();

	@Test
	void testCrearUsuario() {
		// Creamos un objeto Usuario y lo añadimos a la DB
		Usuario u = new Usuario("87654321X", "Gavrila", "Ardaliónovich Ívolguin", "Gavrila", "Dstyvski1869",
				"667774353", "San Miguel kalea 67", "g_ardaliivo@hotmail.eus", 1);

		usuDAO.crearUsuario(u);

		// Declararamos un booleano para certificar que se encontró el usuario en la DB
		boolean validacion = false;

		// Declaramos las variables que de encontrar al usuario en la DB tendrán por
		// contenido los atributos del usuario
		String dni = "", nom = "", aps = "", usrnom = "", contr = "", telf = "", dir = "", mail = "";
		int rol = 1;

		// Recorremos el ArrayList de la DB para buscar al usuario
		ArrayList<Usuario> usuarios = usuDAO.getUsuarios();

		for (int i = 0; i < usuarios.size(); i++) {
			if (u.getDni().equals(usuarios.get(i).getDni())) {
				validacion = true;

				dni = usuarios.get(i).getDni();
				nom = usuarios.get(i).getNombre();
				aps = usuarios.get(i).getApellidos();
				usrnom = usuarios.get(i).getUsername();
				contr = usuarios.get(i).getContrasena();
				telf = usuarios.get(i).getTelefono();
				dir = usuarios.get(i).getDireccion();
				mail = usuarios.get(i).getCorreo();
				rol = usuarios.get(i).getRol();

				break;
			}
		}

		// Creamos un objeto Usuario, si se encontró el usuario en la DB con su
		// información, sino con datos en blanco
		Usuario usr = new Usuario(dni, nom, aps, usrnom, contr, telf, dir, mail, rol);

		// Comprueba que se encontró el usuario
		assertTrue(validacion);

		// Compara los atributos de los dos objetos usuario
		assertEquals(u.getDni(), usr.getDni());
		assertEquals(u.getNombre(), usr.getNombre());
		assertEquals(u.getApellidos(), usr.getApellidos());
		assertEquals(u.getUsername(), usr.getUsername());
		assertEquals(u.getContrasena(), usr.getContrasena());
		assertEquals(u.getTelefono(), usr.getTelefono());
		assertEquals(u.getDireccion(), usr.getDireccion());
		assertEquals(u.getCorreo(), usr.getCorreo());
		assertEquals(u.getRol(), usr.getRol());

		// Eliminamos el usuario para poder testear de nuevo
		usuDAO.eliminarUsuario(u.getDni());

	}

	@Test
	void testEliminarUsuario() {
		// Creamos un objeto Usuario y lo añadimos a la DB
		Usuario u = new Usuario("87654321X", "Gavrila", "Ardaliónovich Ívolguin", "Gavrila", "Dstyvski1869",
				"667774353", "San Miguel kalea 67", "g_ardaliivo@hotmail.eus", 1);

		usuDAO.crearUsuario(u);

		// Declararamos un booleano para certificar que se encontró el usuario en la DB
		// y otro para certificar que no se encontró
		boolean validacion = false, validacion2 = false;

		// Recorremos el ArrayList de la DB para buscar al usuario
		ArrayList<Usuario> usuarios = usuDAO.getUsuarios();

		for (int i = 0; i < usuarios.size(); i++) {
			if (u.getDni().equals(usuarios.get(i).getDni())) {
				validacion = true;
				break;
			}
		}

		// Comprueba que se encontró el usuario
		assertTrue(validacion);

		// Eliminamos el usuario
		usuDAO.eliminarUsuario(u.getDni());

		// Recorremos el ArrayList de la DB para buscar al usuario
		ArrayList<Usuario> usuarios2 = usuDAO.getUsuarios();

		for (int i = 0; i < usuarios2.size(); i++) {
			if (u.getDni().equals(usuarios2.get(i).getDni())) {
				validacion2 = true;
				break;
			}
		}

		// Compureba que no se encontró el usuario
		assertFalse(validacion2);
	}

}
