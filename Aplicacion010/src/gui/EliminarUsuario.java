package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Controller;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;

public class EliminarUsuario extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnAdd, btnEzbt, btnAld, btnLog, btnAtz, btnGorde;
	private JTextField textNan;
	Controller controller = new Controller();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EliminarUsuario frame = new EliminarUsuario();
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
	public EliminarUsuario() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setResizable(false);
		setLocationRelativeTo(null);

		btnAdd = new JButton("Gehitu");
		btnAdd.addActionListener(this);
		btnAdd.setBounds(10, 25, 85, 32);
		contentPane.add(btnAdd);

		btnEzbt = new JButton("Ezabatu");
		btnEzbt.addActionListener(this);
		btnEzbt.setBounds(10, 68, 85, 32);
		contentPane.add(btnEzbt);

		btnAld = new JButton("Aldatu");
		btnAld.addActionListener(this);
		btnAld.setBounds(10, 110, 85, 32);
		contentPane.add(btnAld);

		btnLog = new JButton("Login");
		btnLog.addActionListener(this);
		btnLog.setBounds(10, 152, 85, 32);
		contentPane.add(btnLog);

		btnAtz = new JButton("Atzera");
		btnAtz.addActionListener(this);
		btnAtz.setBounds(10, 195, 85, 32);
		contentPane.add(btnAtz);

		JLabel lblAtala = new JLabel("NAN");
		lblAtala.setHorizontalAlignment(SwingConstants.CENTER);
		lblAtala.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		lblAtala.setBounds(318, 68, 83, 21);
		contentPane.add(lblAtala);

		textNan = new JTextField();
		textNan.setColumns(10);
		textNan.setBounds(279, 99, 147, 20);
		contentPane.add(textNan);

		btnGorde = new JButton("Gorde");
		btnGorde.addActionListener(this);
		btnGorde.setBounds(312, 134, 89, 23);
		contentPane.add(btnGorde);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnAdd == e.getSource()) {
			AddUsuario crear = new AddUsuario();
			crear.setVisible(true);
			this.dispose();
		}
		if (btnAld == e.getSource()) {
			EditarUsuario editar = new EditarUsuario();
			editar.setVisible(true);
			this.dispose();
		}
		if (btnEzbt == e.getSource()) {
			EliminarUsuario eliminar = new EliminarUsuario();
			eliminar.setVisible(true);
			this.dispose();
		}
		if (btnLog == e.getSource()) {
			VentanaLogin log = new VentanaLogin();
			log.setVisible(true);
			this.dispose();
		}
		if (btnAtz == e.getSource()) {
			Admin admin = new Admin();
			admin.setVisible(true);
			this.dispose();
		}
		if (btnGorde == e.getSource()) {
			controller.eliminarUsuario(textNan.getText());
		}

	}
}
