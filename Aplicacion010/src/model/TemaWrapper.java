package model;

import java.util.ArrayList;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

// Hace referencia a la etiqueta mas grande, en nuestro caso, opciones
@JacksonXmlRootElement(localName = "opciones")

public class TemaWrapper {

	@JacksonXmlElementWrapper(useWrapping = false)
	@JacksonXmlProperty(localName = "opcion")
    private ArrayList<Tema> listaTemas;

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
