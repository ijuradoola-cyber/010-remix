package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Consulta;

public class ConsultaDAO {
	
	public ArrayList<Consulta> getConsultas () {
		
		ArrayList<Consulta> lista = new ArrayList<>();
		
		String sql = "SELECT c.cod_consulta, c.idioma, c.fecha, c.dni_usuario, t.*"
					+ "FROM consultas c "
					+ "INNER JOIN temas t ON t.cod_tema = c.cod_tema";
		
		try (Connection con = Conexion.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery(sql)) {
			
			while(rs.next()) {
				
				Consulta c = new Consulta();
					
				c.setCodConsulta(rs.getString("cod_consulta"));
				c.setIdioma(rs.getString("idioma"));
				c.setFecha(rs.getString("fecha"));
				c.setDniUsuario(rs.getString("dni_usuario"));
				c.setCodTema(rs.getString("cod_tema"));
				c.setNomTema(rs.getString("nombre"));
				c.setDepartamento(rs.getString("tipo"));
				
				lista.add(c);
				
			}
			
		} catch (SQLException e) {
			
			System.out.println("Error en el metodo getConsultas(): " + e.getMessage());
			
		}
		
		return lista;
		
	}

}
