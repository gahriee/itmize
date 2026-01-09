package Component;

import javax.swing.JPanel;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Menu extends JPanel {

	private static final long serialVersionUID = 1L;
	
	String defaultColor = "#1B1C1E";
	String hoverColor = "#6240E6";
	
	public Menu(CardLayout cardLayout, JPanel cardPanel) {
        setBackground(Color.decode(defaultColor));
        setSize(200, 700);
        setLayout(null);
        
        Image profile = new ImageIcon(this.getClass().getResource("img/profile.png")).getImage();
        Image newProfile = profile.getScaledInstance(150, 150,  java.awt.Image.SCALE_SMOOTH);
        JLabel profileImage = new JLabel();
        profileImage.setIcon(new ImageIcon(newProfile));
        profileImage.setBounds(25, 29, 150, 150);
        add(profileImage);
        
        JLabel dashboardbtn = createOptionLabel("Dashboard", cardLayout, cardPanel);
        dashboardbtn.setBounds(0, 275, 200, 40);
        add(dashboardbtn);
        
        JLabel orderbtn = createOptionLabel("Order", cardLayout, cardPanel);
        orderbtn.setBounds(0, 314, 200, 40);
        add(orderbtn);
        
        JLabel inventorybtn = createOptionLabel("Inventory", cardLayout, cardPanel);
        inventorybtn.setBounds(0, 354, 200, 40);
        add(inventorybtn);
        
        JLabel adminbtn = createOptionLabel("Admin", cardLayout, cardPanel);
        adminbtn.setBounds(0, 394, 200, 40);
        add(adminbtn);
    }

    private JLabel createOptionLabel(String text, CardLayout cardLayout, JPanel cardPanel) {
        JLabel optionLabel = new JLabel(text);
        optionLabel.setBackground(Color.decode(defaultColor));
        optionLabel.setForeground(Color.WHITE);
        optionLabel.setOpaque(true);

        optionLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                    cardLayout.show(cardPanel, text);
                }
            @Override
            public void mouseEntered(MouseEvent e) {
                    optionLabel.setBackground(Color.decode(hoverColor));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                    optionLabel.setBackground(Color.decode(defaultColor));
            }
        });

        optionLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        optionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        optionLabel.setFont(new Font("Lucida Sans Unicode", Font.PLAIN, 18));
        
        return optionLabel;
    }
}
