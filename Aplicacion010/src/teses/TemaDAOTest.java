package teses;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import dao.TemaDAO;
import model.Tema;
import model.Usuario;

/**
 * @author Iker
 */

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

		// Creamos un ArrayList de Tema vacío y comprobamos que esté vacío
		ArrayList<Tema> temas = new ArrayList<>();
		assertTrue(temas.isEmpty());

		// Rellenamos el ArrayList con el contenido de la base de datos y comprobamos
		// que nos sea null
		temas = temDAO.getTemasCompletos();
		assertNotNull(temas);

	}

	@Test
	void testEliminarTema() {
		// Creamos un tema y lo introducimos en la DB
		Tema t = new Tema("Z999999999", "Lizentziak", "Tramiteak");

		temDAO.crearTema(t);

		// Declararamos un booleano para certificar que se encontró el tema en la DB
		// y otro para certificar que no se encontró
		boolean validacion = false, validacion2 = false;

		// Recorremos el ArrayList de la DB para buscar al tema
		ArrayList<Tema> temas = temDAO.getTemasCompletos();

		for (int i = 0; i < temas.size(); i++) {
			if (t.getCodTema().equalsIgnoreCase(temas.get(i).getCodTema())) {
				validacion = true;
				break;
			}
		}

		// Comprueba que se encontró el tema
		assertTrue(validacion);

		// Eliminamos el tema
		temDAO.eliminarTema(t.getNombre());

		// Recorremos el ArrayList de la DB para buscar al tema
		ArrayList<Tema> temas2 = temDAO.getTemasCompletos();

		for (int i = 0; i < temas2.size(); i++) {
			if (t.getCodTema().equalsIgnoreCase(temas2.get(i).getCodTema())) {
				validacion2 = true;
				break;
			}
		}

		// Comprueba que ya se encuentra el tema
		assertFalse(validacion2);

	}

	@Test
	void testCrearTema() {
		// Creamos un tema y lo introducimos en la DB
		Tema t = new Tema("Z999999999", "Lizentziak", "Tramiteak");

		temDAO.crearTema(t);

		// Declaramos boolean para comprobar que se ha creado
		boolean validacion = false;

		// Declaramos atributos de tema
		String cod = "", nom = "", tipo = "";

		// Recorremos el ArrayList de la DB para buscar al tema
		ArrayList<Tema> temas = temDAO.getTemasCompletos();

		for (int i = 0; i < temas.size(); i++) {
			if (t.getCodTema().equalsIgnoreCase(temas.get(i).getCodTema())) {
				validacion = true;
				cod = temas.get(i).getCodTema();
				nom = temas.get(i).getNombre();
				tipo = temas.get(i).getTipo();

				break;
			}
		}

		// Comprueba que está dentro de la lista;
		assertTrue(validacion);

		// Crea un tema a partir de los datos recibidos y comprueba si coinciden con
		// los que se introdujeron
		Tema tem = new Tema(cod, nom, tipo);

		assertEquals(t.getCodTema(), tem.getCodTema());
		assertEquals(t.getNombre(), tem.getNombre());
		assertEquals(t.getTipo(), tem.getTipo());

		// Eliminanmos el tema para poder repetir
		temDAO.eliminarTema(t.getNombre());
	}

}
