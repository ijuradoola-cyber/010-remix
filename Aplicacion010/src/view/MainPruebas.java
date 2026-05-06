package view;

import java.sql.SQLException;

import controller.AdministradorController;
import controller.TrabajadorController;

public class MainPruebas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AdministradorController ac = new AdministradorController();
		TrabajadorController tc = new TrabajadorController();
		
		try {
			
			ac.getAdministradores().forEach(admin -> System.out.println(admin));
			
		} catch (SQLException e) {
			
			System.out.println("Error en main de pruebas");
			
		}
		
		System.out.println("\n -------------------------- SEPARACION -------------------------- \n");
		
		try {
			
			tc.getTrabajadores().forEach(admin -> System.out.println(admin));
			
		} catch (SQLException e) {
			
			System.out.println("Error en main de pruebas");
			
		}

	}

}
