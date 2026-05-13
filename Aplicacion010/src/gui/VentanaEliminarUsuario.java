package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.ControladorAddUsuario;
import controller.ControladorEliminarUsuario;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JComboBox;

public class VentanaEliminarUsuario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JButton btnAdd = new JButton("Gehitu");
	public JButton btnEzbt = new JButton("Ezabatu");
	public JButton btnAld = new JButton("Aldatu");
	public JButton btnLog = new JButton("Login");
	public JButton btnAtz = new JButton("Atzera");
	public JButton btnGorde = new JButton("Gorde");
	public JTextField textNan = new JTextField();
	public JTextField textTelefonoa = new JTextField();
	private JLabel lblNan;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaEliminarUsuario frame = new VentanaEliminarUsuario();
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
	public VentanaEliminarUsuario() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setResizable(false);
		setLocationRelativeTo(null);

		btnAdd.setBounds(10, 144, 185, 69);
		contentPane.add(btnAdd);

		btnEzbt.setBounds(10, 223, 185, 69);
		contentPane.add(btnEzbt);

		btnAld.setBounds(10, 302, 185, 69);
		contentPane.add(btnAld);

		btnLog.setBounds(10, 381, 185, 69);
		contentPane.add(btnLog);

		btnAtz.setBounds(10, 460, 185, 69);
		contentPane.add(btnAtz);

		btnGorde.setBounds(911, 381, 120, 41);
		contentPane.add(btnGorde);

		textNan.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textNan.setColumns(10);
		textNan.setBounds(871, 302, 195, 51);
		contentPane.add(textNan);

		lblNan = new JLabel("NAN");
		lblNan.setHorizontalAlignment(SwingConstants.CENTER);
		lblNan.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblNan.setBounds(772, 317, 89, 21);
		contentPane.add(lblNan);

		new ControladorEliminarUsuario(this);
	}

}
