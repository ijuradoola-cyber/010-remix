package controller;

import java.awt.Component;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExportarTabla {

	public static void exportar(JTable tabla, Component ventana) {

		if (tabla.getRowCount() == 0) {
			JOptionPane.showMessageDialog(ventana, "Ez dago daturik esportatzeko. Lehenengo sakatu Bilatu.");
			return;
		}
		if (tabla.isEditing()) {
			tabla.getCellEditor().stopCellEditing();
		}

		JFileChooser selector = new JFileChooser();
		selector.setSelectedFile(new File("kontzultak.xlsx"));
		if (selector.showSaveDialog(ventana) != JFileChooser.APPROVE_OPTION) {
			return;
		}

		File destino = selector.getSelectedFile();
		if (!destino.getName().toLowerCase().endsWith(".xlsx")) {
			destino = new File(destino.getParentFile(), destino.getName() + ".xlsx");
		}
		if (destino.exists() && JOptionPane.showConfirmDialog(ventana, "Fitxategia badago. Gainidatzi?", "Excel",
				JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
			return;
		}

		try (Workbook libro = new XSSFWorkbook(); OutputStream salida = new FileOutputStream(destino)) {
			escribirHoja(libro, tabla);
			libro.write(salida);
			JOptionPane.showMessageDialog(ventana, "Excel fitxategia zuzen sortuta");
		} catch (IOException e) {
			System.out.println("Error al generar el Excel: " + e.getMessage());
			JOptionPane.showMessageDialog(ventana, "Ezin izan da Excel fitxategia sortu");
		}
	}

	private static void escribirHoja(Workbook libro, JTable tabla) {

		Sheet hoja = libro.createSheet("Kontzultak");
		CellStyle estilo = libro.createCellStyle();
		Font negrita = libro.createFont();
		negrita.setBold(true);
		estilo.setFont(negrita);

		Row cabecera = hoja.createRow(0);
		int columnaExcel = 0;

		for (int col = 0; col < tabla.getColumnCount(); col++) {
			if ("ID".equals(tabla.getColumnName(col))) {
				continue;
			}
			cabecera.createCell(columnaExcel).setCellValue(tabla.getColumnName(col));
			cabecera.getCell(columnaExcel).setCellStyle(estilo);
			hoja.setColumnWidth(columnaExcel, 25 * 256);

			for (int fila = 0; fila < tabla.getRowCount(); fila++) {
				Row row = columnaExcel == 0 ? hoja.createRow(fila + 1) : hoja.getRow(fila + 1);
				Object valor = tabla.getValueAt(fila, col);
				row.createCell(columnaExcel).setCellValue(valor == null ? "" : valor.toString());
			}
			columnaExcel++;
		}
		hoja.createFreezePane(0, 1);
	}
}