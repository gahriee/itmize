package MainFrame;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Panel.DashboardPanel;
import Panel.InventoryPanel;
import Panel.LoginPanel;
import Panel.OrderPanel;

import java.sql.*;
import java.awt.CardLayout;

public class Main {
	private JFrame mainFrame;
	private JPanel contentPane;
	private JPanel cardPanel;
	private CardLayout cardLayout;
	private Connection con = null;	

	public Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/itemize";
        String username = "root";
        String password = "";
        try {
        	con = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return con;
    }
	
	public static void main(String[] args) {
		Main main = new Main();
		main.getConnection();
	}

	public Main() {
	    mainFrame = new JFrame();
	    mainFrame.setUndecorated(true);
	    mainFrame.setResizable(false);
	    mainFrame.setSize(1000, 700);
	    mainFrame.setLocationRelativeTo(null);
	    mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    contentPane = new JPanel();
	    contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	    con = getConnection();

	    mainFrame.setContentPane(contentPane);
	    contentPane.setLayout(null);

	    cardPanel = new JPanel();
	    cardPanel.setBounds(0, 0, 1000, 700);
	    contentPane.add(cardPanel);
	    cardLayout = new CardLayout();
	    cardPanel.setLayout(cardLayout);

	    // Create instances of your panels
	    LoginPanel loginPanel = new LoginPanel(con, cardLayout, cardPanel, mainFrame);
	    DashboardPanel dashboardPanel = new DashboardPanel(con, cardLayout, cardPanel, mainFrame);
	    OrderPanel orderPanel = new OrderPanel(con, cardLayout, cardPanel, mainFrame);
	    InventoryPanel inventoryPanel = new InventoryPanel(con, cardLayout, cardPanel, mainFrame);

	    // Add panels to cardPanel
	    cardPanel.add(loginPanel, "Login");
	    cardPanel.add(dashboardPanel, "Dashboard");
	    cardPanel.add(orderPanel, "Order");
	    cardPanel.add(inventoryPanel, "Inventory");

	    // Show the login panel initially
	    cardLayout.show(cardPanel, "Login");

	    mainFrame.setVisible(true);
	}

	
}
