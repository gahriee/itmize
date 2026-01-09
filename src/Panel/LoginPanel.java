package Panel;

import javax.swing.JPanel;

import java.awt.Image;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.SwingConstants;

import Component.ControlBtn;

import java.awt.Cursor;

public class LoginPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField usernametxt;
	private JPasswordField passwordtxt;
	private Connection con;

	String purple = "#6240E6";
	
	public boolean validateLogin(String username, String password) {
		try {
            String query = "SELECT * FROM users WHERE email = ? AND password = ?";
			PreparedStatement stmt = con.prepareStatement(query);
			stmt.setString(1, username);
			stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
	}
	
	public LoginPanel(Connection con, CardLayout cardLayout, JPanel cardPanel, JFrame mainFrame) {
		this.con = con;
		
		setLayout(null);
		setSize(1000, 700);
		
		JPanel leftPanel = new JPanel();
		leftPanel.setBounds(0, 0, 600, 700);
		add(leftPanel);
		leftPanel.setLayout(null);
		
		Image imageArt = new ImageIcon(this.getClass().getResource("img/LoginImage.png")).getImage();
		Image newimgArt = imageArt.getScaledInstance(900, 700,  java.awt.Image.SCALE_SMOOTH); 
		
		JLabel image = new JLabel();
		image.setIcon(new ImageIcon(newimgArt));
		image.setBounds(-144, 0, 744, 700);
		leftPanel.add(image);
		
		JPanel rightPanel = new JPanel();
		rightPanel.setBounds(600, 0, 400, 700);
		add(rightPanel);
		rightPanel.setLayout(null);
		
		ControlBtn controlBtn = new ControlBtn(mainFrame);
		controlBtn.setBounds(320,0, 80,40);
		rightPanel.add(controlBtn);
		
		Image companyicon = new ImageIcon(this.getClass().getResource("img/company_name.png")).getImage();
		Image newcompanyicon = companyicon.getScaledInstance(300, 300,  java.awt.Image.SCALE_SMOOTH); 
		
		JLabel companyName = new JLabel();
		companyName.setIcon(new ImageIcon(newcompanyicon));;
		companyName.setBounds(51, 151, 292, 84);
		rightPanel.add(companyName);
		
		usernametxt = new JTextField();
		usernametxt.setBounds(51, 293, 300, 31);
		usernametxt.setFont(new Font("Lucida Sans Unicode", Font.PLAIN, 14));
		usernametxt.setMargin(new Insets(2, 10, 2, 10));
		rightPanel.add(usernametxt);
		usernametxt.setColumns(10);
		
		JLabel usernamelbl = new JLabel("Username:");
		usernamelbl.setFont(new Font("Lucida Sans Unicode", Font.BOLD, 18));
		usernamelbl.setBounds(51, 268, 106, 14);
		rightPanel.add(usernamelbl);
		
		JLabel passwordlbl = new JLabel("Password:");
		passwordlbl.setFont(new Font("Lucida Sans Unicode", Font.BOLD, 18));
		passwordlbl.setBounds(51, 345, 106, 20);
		rightPanel.add(passwordlbl);
		
		passwordtxt = new JPasswordField();
		passwordtxt.setBounds(51, 376, 300, 31);
		passwordtxt.setMargin(new Insets(2, 10, 2, 10));
		rightPanel.add(passwordtxt);
		
		JLabel submitbtn = new JLabel("Submit");
		submitbtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		submitbtn.setFont(new Font("Lucida Sans Unicode", Font.BOLD, 12));
		submitbtn.setHorizontalTextPosition(SwingConstants.CENTER);
		submitbtn.setHorizontalAlignment(SwingConstants.CENTER);
		submitbtn.setOpaque(true);
		submitbtn.setForeground(Color.WHITE);
		submitbtn.setBackground(Color.BLACK);
		submitbtn.setBounds(281, 435, 70, 31);
		rightPanel.add(submitbtn);
		
		submitbtn.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
            	String textFieldValue = usernametxt.getText();
                String passwordFieldValue = String.valueOf(passwordtxt.getPassword());
                
            	if(validateLogin(textFieldValue, passwordFieldValue)) {
            		JOptionPane.showMessageDialog(null, "Login Successful");
            		cardLayout.show(cardPanel, "Dashboard");
            	} else {
            		JOptionPane.showMessageDialog(null, "Incorrect login or password","Error",JOptionPane.ERROR_MESSAGE);
            		usernametxt.setText("");
            		passwordtxt.setText("");
            		usernametxt.requestFocus(true);
            	}
            }
            @Override
            public void mouseEntered(MouseEvent e) {
				submitbtn.setBackground(Color.decode(purple));
			}
            
            @Override
            public void mouseExited(MouseEvent e) {
				submitbtn.setBackground(Color.BLACK);
			}
			@Override
			public void mousePressed(MouseEvent e) {
				submitbtn.setBackground(Color.decode(purple));
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				submitbtn.setBackground(Color.BLACK);
			}
        });
	}
}
