package teses;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import dao.TemaDAO;
import model.Tema;

class TemaDAOTest {
	TemaDAO temDAO = new TemaDAO();

	@Test
	void testModificarTema() {
		// Creamos un tema y lo introducimos en la DB
		Tema t = new Tema("Z999999999", "Lizentziak", "Tramiteak");

		temDAO.crearTema(t);

		// Creamos dos booleanos para certificar que se encontró el temas dos veces
		boolean validacion = false, validacion2 = false;

		// Creamos dos Strings para guardar el nombre y compararlo cuando entremos a los
		// ArrayList
		String nom1 = "", nom2 = "";

		// Creamos un ArrayList que contiene todos los temas de la DB para recorrerlo en
		// busca del tema creado
		ArrayList<Tema> temas = temDAO.getTemasCompletos();

		for (int i = 0; i < temas.size(); i++) {
			if (t.getCodTema().equals(temas.get(i).getCodTema())) {
				validacion = true;
				nom1 = temas.get(i).getNombre();
				break;
			}
		}

		// Comprobamos que el tema se encontró y que el nombre es el mismo
		assertTrue(validacion);
		assertEquals(t.getNombre(), nom1);

		// Cambiamos su nombre
		String[] datos = new String[2];
		datos[0] = t.getNombre();
		datos[1] = "Dirulaguntzak";

		temDAO.modificarTema(datos);

		// Creamos de nuevo un ArrayList que contiene todos los temas de la DB para
		// recorrerlo en busca del tema creado
		ArrayList<Tema> temas2 = temDAO.getTemasCompletos();

		for (int i = 0; i < temas2.size(); i++) {
			if (t.getCodTema().equals(temas2.get(i).getCodTema())) {
				validacion2 = true;
				nom2 = temas2.get(i).getNombre();
				break;
			}
		}

		// Comprobamos que se encontró el tema, que el nuevo nombre es el asignado y que
		// el nombre antiguo no coincide con el nuevo
		assertTrue(validacion2);
		assertEquals(nom2, "Dirulaguntzak");
		assertNotEquals(t.getNombre(), nom2);

		// Eliminamos el tema para poder testear de nuevo
		temDAO.eliminarTema(nom2);
	}

	@Test
	void testGetTemasCompletos() {
		// Creamos un ArrayList con el contenido de la base de datos y comprobamos que
		// nos sea null
		ArrayList<Tema> temas = temDAO.getTemasCompletos();
		assertNotNull(temas);

		// Introducimos un tema en la DB para comprobar que cambia (a +1) la longitud
		// en un nuevo select
		Tema t = new Tema("Z999999999", "Lizentziak", "Tramiteak");

		temDAO.crearTema(t);

		ArrayList<Tema> temas2 = temDAO.getTemasCompletos();

		boolean validacion = temas2.size() == temas.size() + 1;

		assertTrue(validacion);

		// Eliminamos el tema para poder testear de nuevo
		temDAO.eliminarTema(t.getNombre());

	}

}
