package Panel;

import java.awt.CardLayout;
import java.sql.Connection;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.Border;

import Component.ControlBtn;
import Component.Menu;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JTable;

public class DashboardPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	
	public DashboardPanel(Connection con, CardLayout cardLayout, JPanel cardPanel, JFrame mainFrame) {
		setSize(1000, 700);
		setLayout(null);
		
		Font font = new Font("Lucida Sans Unicode", Font.BOLD, 32);
		
		Menu menu = new Menu(cardLayout, cardPanel);
		menu.setBounds(0, 0, 200, 700);
		
		add(menu);
		
		JPanel dashboard = new JPanel();
		dashboard.setBounds(200, 0, 800, 700);
		add(dashboard);
		dashboard.setLayout(null);
		
		ControlBtn controlBtn = new ControlBtn(mainFrame);
		controlBtn.setBounds(720,0, 80,40);
		dashboard.add(controlBtn);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 0, 0, 50));
		panel.setBounds(27, 78, 230, 200);
		dashboard.add(panel);
		panel.setLayout(null);
		
		Border border = BorderFactory.createLineBorder(Color.RED, 5);
        panel.setBorder(border);
        
        JLabel productslbl = new JLabel("Products");
        productslbl.setFont(font);
        productslbl.setBounds(10, 25, 151, 25);
        panel.add(productslbl);
        
        JLabel products = new JLabel("0");
        products.setFont(font);
        products.setBounds(100, 92, 21, 25);
        panel.add(products);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(0, 255, 255, 50));
		panel_1.setLayout(null);
		panel_1.setBounds(280, 78, 230, 200);
		dashboard.add(panel_1);
		
		Border border2 = BorderFactory.createLineBorder(new Color(0, 255, 255), 5);
		panel_1.setBorder(border2);
		
		JLabel purchaseslbl = new JLabel("Purchases");
		purchaseslbl.setFont(font);
		purchaseslbl.setBounds(10, 26, 173, 24);
		panel_1.add(purchaseslbl);
		
		JLabel purchases = new JLabel("0");
		purchases.setFont(font);
		purchases.setBounds(104, 95, 21, 24);
		panel_1.add(purchases);
        
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(0, 255, 64, 50));
		panel_2.setLayout(null);
		panel_2.setBounds(530, 78, 230, 200);
		dashboard.add(panel_2);
		Border border3 = BorderFactory.createLineBorder(new Color(0, 255, 64), 5);
		panel_2.setBorder(border3);
		
		JLabel revenuelbl = new JLabel("Revenue");
		revenuelbl.setFont(font);
		revenuelbl.setBounds(10, 26, 145, 24);
		panel_2.add(revenuelbl);
		
		JLabel revenue = new JLabel("0");
		revenue.setFont(font);
		revenue.setBounds(109, 98, 21, 24);
		panel_2.add(revenue);
		
		table = new JTable();
		
		JScrollPane messagePane = new JScrollPane(table);
		messagePane.setBounds(27, 309, 731, 363);
		dashboard.add(messagePane);
	}
}
