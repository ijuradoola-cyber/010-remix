package view;

import javax.swing.JFrame;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

import javax.swing.JLayeredPane;
import javax.swing.JPasswordField;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;

public class VentanaLogin extends JFrame {

    private static final long serialVersionUID = 1L;
    public JLayeredPane contentPane;
    public JPasswordField jPasswd;
    public JTextField jErabiltzaile;
    
    public JButton btnOnartu;
    public JButton btnIrten;

    /**
     * Create the frame.
     */
    public VentanaLogin() {
        setTitle("010 Zerbitzua - Bermeoko Udala");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1300, 750);
        contentPane = new JLayeredPane();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel logoBermeo = new JLabel("");
        logoBermeo.setIcon(new ImageIcon(
                "images/logo_login.png"));
        logoBermeo.setBounds(147, 72, 358, 197);
        contentPane.add(logoBermeo);

        JLabel imagenFondo = new JLabel("");
        imagenFondo.setIcon(
                new ImageIcon("images/login.png"));
        imagenFondo.setBounds(-211, 10, 1497, 715);
        contentPane.add(imagenFondo);
        
        jPasswd = new JPasswordField();
        jPasswd.setBounds(233, 491, 200, 30);
        contentPane.add(jPasswd);
        
        JLabel lblPasahitza = new JLabel("Pasahitza");
        lblPasahitza.setForeground(Color.WHITE);
        lblPasahitza.setFont(new Font("Arial", Font.BOLD, 18));
        lblPasahitza.setBounds(290, 427, 98, 39);
        contentPane.add(lblPasahitza);
        
        JLabel lblErabiltzaile = new JLabel("Erabiltzailea");
        lblErabiltzaile.setFont(new Font("Arial", Font.BOLD, 18));
        lblErabiltzaile.setForeground(Color.WHITE);
        lblErabiltzaile.setBounds(290, 279, 118, 39);
        contentPane.add(lblErabiltzaile);
        
        jErabiltzaile = new JTextField();
        jErabiltzaile.setBounds(233, 328, 200, 30);
        contentPane.add(jErabiltzaile);
        jErabiltzaile.setColumns(10);
        
        // Boton "Onartu"
        
        btnOnartu = new JButton("Onartu");
        btnOnartu.setBounds(212, 580, 98, 30);
        contentPane.add(btnOnartu);
        
        // Boton "Irten"
        
        btnIrten = new JButton("Irten");
        btnIrten.setBounds(345, 580, 98, 30);
        contentPane.add(btnIrten);
        
        // Orden componentes
        
        contentPane.setComponentZOrder(imagenFondo, 7);
        contentPane.setComponentZOrder(logoBermeo, 6);
        contentPane.setComponentZOrder(jPasswd, 5);
        contentPane.setComponentZOrder(lblPasahitza, 4);
        contentPane.setComponentZOrder(lblErabiltzaile, 3);
        contentPane.setComponentZOrder(jErabiltzaile, 2);
        contentPane.setComponentZOrder(btnIrten, 1);
        contentPane.setComponentZOrder(btnOnartu, 0);
        
    }
}