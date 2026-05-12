package gui;

import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;

public class AdminTemas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminTemas frame = new AdminTemas();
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
	public AdminTemas() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btnAdd = new JButton("Gehitu");
		btnAdd.setBounds(26, 66, 107, 32);
		contentPane.add(btnAdd);

		JButton btnEzbt = new JButton("Gehitu");
		btnEzbt.setBounds(26, 109, 107, 32);
		contentPane.add(btnEzbt);

		JButton btnAld = new JButton("Ezabatu");
		btnAld.setBounds(26, 152, 107, 32);
		contentPane.add(btnAld);

		setResizable(false);
		setLocationRelativeTo(null);
	}

}
