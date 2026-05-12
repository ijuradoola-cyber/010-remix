package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Controller;

import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;

public class EditarTema extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textOld;
	private JTextField textNew;
	private JButton btnGorde;
	Controller controller = new Controller();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EditarTema frame = new EditarTema();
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
	public EditarTema() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblAtala = new JLabel("Atala");
		lblAtala.setHorizontalAlignment(SwingConstants.CENTER);
		lblAtala.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		lblAtala.setBounds(314, 53, 46, 14);
		contentPane.add(lblAtala);

		JLabel lblIzenBerria = new JLabel("Izen berria");
		lblIzenBerria.setHorizontalAlignment(SwingConstants.CENTER);
		lblIzenBerria.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		lblIzenBerria.setBounds(284, 124, 99, 14);
		contentPane.add(lblIzenBerria);

		textOld = new JTextField();
		textOld.setColumns(10);
		textOld.setBounds(265, 78, 147, 20);
		contentPane.add(textOld);

		textNew = new JTextField();
		textNew.setColumns(10);
		textNew.setBounds(265, 149, 147, 20);
		contentPane.add(textNew);

		btnGorde = new JButton("Gorde");
		btnGorde.addActionListener(this);
		btnGorde.setBounds(296, 191, 89, 23);
		contentPane.add(btnGorde);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnGorde == e.getSource()) {
			String[] datos = new String[2];
			datos[0] = textOld.getText();
			datos[1] = textNew.getText();
			controller.modificarTema(datos);

		}

	}

}
