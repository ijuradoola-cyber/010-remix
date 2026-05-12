package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Controller;

import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;

public class AddTema extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtGaia;
	private JComboBox comboBox;
	private JButton btnGorde;
	private JLabel lblAtala;
	Controller controller = new Controller();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddTema frame = new AddTema();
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
	public AddTema() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		txtGaia = new JTextField();
		txtGaia.setBounds(253, 132, 147, 20);
		contentPane.add(txtGaia);
		txtGaia.setColumns(10);

		JLabel lblGaia = new JLabel("Gaia");
		lblGaia.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		lblGaia.setHorizontalAlignment(SwingConstants.CENTER);
		lblGaia.setBounds(304, 38, 46, 14);
		contentPane.add(lblGaia);

		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "" }));
		comboBox.addItem("Tramiteak");
		comboBox.addItem("Sailak");
		comboBox.setBounds(253, 63, 147, 22);
		contentPane.add(comboBox);

		btnGorde = new JButton("Gorde");
		btnGorde.addActionListener(this);
		btnGorde.setBounds(290, 173, 89, 23);
		contentPane.add(btnGorde);

		lblAtala = new JLabel("Atala");
		lblAtala.setHorizontalAlignment(SwingConstants.CENTER);
		lblAtala.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		lblAtala.setBounds(304, 107, 46, 14);
		contentPane.add(lblAtala);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnGorde == e.getSource()) {
			String[] datos = new String[3];
			datos[0] = "";
			datos[2] = comboBox.getSelectedItem().toString();
			datos[1] = txtGaia.getText();
			controller.crearTema(datos);
		}

	}
}
