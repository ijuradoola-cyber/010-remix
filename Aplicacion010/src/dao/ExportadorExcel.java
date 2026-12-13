package dao;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import model.Consulta;
import model.Tema;

public class ExportadorExcel {

	public boolean generarExcel(List<Consulta> consultas, List<Tema> temas, File destino) {

		try (Workbook libro = new XSSFWorkbook()) {

			CellStyle cabecera = libro.createCellStyle();
			Font negrita = libro.createFont();
			negrita.setBold(true);
			cabecera.setFont(negrita);

			CellStyle fecha = libro.createCellStyle();
			fecha.setDataFormat(libro.createDataFormat().getFormat("yyyy-mm-dd hh:mm"));

			Sheet hoja = crearHoja(libro, "Kontzultak", cabecera,
					new String[] { "Kodea", "Data", "Hizkuntza", "Gaia", "Saila / Tramitea" },
					new int[] { 14, 20, 14, 16, 30 });

			int i = 1;
			for (Consulta c : consultas) {
				Row fila = hoja.createRow(i++);
				fila.createCell(0).setCellValue(c.getCodConsulta());
				escribirFecha(fila.createCell(1), c.getFecha(), fecha);
				fila.createCell(2).setCellValue(Etiquetas.idioma(c.getIdioma()));
				fila.createCell(3).setCellValue(Etiquetas.gaia(c.getDepartamento()));
				fila.createCell(4).setCellValue(c.getNomTema());
			}
			hoja.setAutoFilter(new CellRangeAddress(0, Math.max(0, i - 1), 0, 4));

			Sheet hojaTemas = crearHoja(libro, "Gaiak", cabecera,
					new String[] { "Kodea", "Saila / Tramitea", "Gaia" }, new int[] { 14, 30, 16 });

			int j = 1;
			for (Tema t : temas) {
				Row fila = hojaTemas.createRow(j++);
				fila.createCell(0).setCellValue(t.getCodTema());
				fila.createCell(1).setCellValue(t.getNombre());
				fila.createCell(2).setCellValue(Etiquetas.gaia(t.getTipo()));
			}

			try (OutputStream salida = new FileOutputStream(destino)) {
				libro.write(salida);
			}
			return true;

		} catch (IOException e) {
			System.out.println("Error al generar el Excel: " + e.getMessage());
			return false;
		}
	}

	private Sheet crearHoja(Workbook libro, String nombre, CellStyle estilo, String[] titulos, int[] anchos) {
		Sheet hoja = libro.createSheet(nombre);
		Row fila = hoja.createRow(0);
		for (int i = 0; i < titulos.length; i++) {
			Cell celda = fila.createCell(i);
			celda.setCellValue(titulos[i]);
			celda.setCellStyle(estilo);
			hoja.setColumnWidth(i, anchos[i] * 256);
		}
		hoja.createFreezePane(0, 1);
		return hoja;
	}

	private void escribirFecha(Cell celda, String valor, CellStyle estilo) {
		if (valor == null) {
			return;
		}
		try {
			celda.setCellValue(LocalDateTime.parse(valor.replace(' ', 'T')));
			celda.setCellStyle(estilo);
		} catch (DateTimeParseException e) {
			celda.setCellValue(valor);
		}
	}
}