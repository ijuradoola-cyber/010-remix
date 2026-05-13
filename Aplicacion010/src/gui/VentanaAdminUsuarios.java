package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.ControladorAdmin;
import controller.ControladorAdminUsuarios;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaAdminUsuarios extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JButton btnAdd = new JButton("Gehitu");
	public JButton btnEzbt = new JButton("Ezabatu");
	public JButton btnAld = new JButton("Aldatu");
	public JButton btnLog = new JButton("Login");
	public JButton btnAtz = new JButton("Atzera");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaAdminUsuarios frame = new VentanaAdminUsuarios();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaAdminUsuarios() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setResizable(false);
		setLocationRelativeTo(null);

		btnAdd.setBounds(10, 138, 185, 69);
		contentPane.add(btnAdd);

		btnEzbt.setBounds(10, 217, 185, 69);
		contentPane.add(btnEzbt);

		btnAld.setBounds(10, 296, 185, 69);
		contentPane.add(btnAld);

		btnLog.setBounds(10, 375, 185, 69);
		contentPane.add(btnLog);

		btnAtz.setBounds(10, 454, 185, 69);
		contentPane.add(btnAtz);

		new ControladorAdminUsuarios(this);

	}

}
