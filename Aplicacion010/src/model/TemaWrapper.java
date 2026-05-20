package model;

import java.util.ArrayList;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

// Hace referencia a la etiqueta mas grande, en nuestro caso, opciones
@JacksonXmlRootElement(localName = "opciones")

/**
 * Esta clase se utiliza para poder exportar al XML los Temas
 */
public class TemaWrapper {

	@JacksonXmlElementWrapper(useWrapping = false)
	@JacksonXmlProperty(localName = "opcion")
    /**
     * Lista de temas que se van a exportar
     */
	private ArrayList<Tema> listaTemas;

	/**
	 * Constructor del modelo
	 * 
	 * @param listaTemas Lista que se va a exportar a XML
	 */
	public TemaWrapper(ArrayList<Tema> listaTemas) {
		
		this.listaTemas = listaTemas;
		
	}

	public ArrayList<Tema> getListaTemas() {
		return listaTemas;
	}

	public void setListaTemas(ArrayList<Tema> listaTemas) {
		this.listaTemas = listaTemas;
	}
    
}
