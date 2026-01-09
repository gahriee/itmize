package Component;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Frame;
import java.awt.SystemColor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ControlBtn extends JPanel {

	private static final long serialVersionUID = 1L;

	public ControlBtn(JFrame mainFrame) {
		setSize(80, 80);
		setLayout(null);
		JPanel exitPanel = new JPanel();
		exitPanel.setBounds(40, 0, 40, 40);
		exitPanel.setLayout(null);
		add(exitPanel);
		
		JLabel exitIcon = new JLabel("X");
		exitIcon.setBounds(0, 0, 40, 40);
		exitPanel.add(exitIcon);
		exitIcon.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		exitIcon.setFont(new Font("Lucida Sans Unicode", Font.BOLD, 18));
		exitIcon.setHorizontalTextPosition(SwingConstants.CENTER);
		exitIcon.setHorizontalAlignment(SwingConstants.CENTER);
		exitIcon.setForeground(SystemColor.text);
		exitIcon.setOpaque(true);
		exitIcon.setBackground(SystemColor.desktop);
		
		exitIcon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				exitIcon.setBackground(Color.RED);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				exitIcon.setBackground(Color.BLACK);
			}
		});
		
		JPanel minimizePanel = new JPanel();
		minimizePanel.setBounds(0, 0, 40, 40);
		minimizePanel.setLayout(null);
		add(minimizePanel);
		
		JLabel minimizeIcon = new JLabel("-");
		minimizeIcon.setBounds(0, 0, 40, 40);
		minimizePanel.add(minimizeIcon);
		minimizeIcon.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		minimizeIcon.setFont(new Font("Lucida Sans Unicode", Font.BOLD, 18));
		minimizeIcon.setHorizontalTextPosition(SwingConstants.CENTER);
		minimizeIcon.setHorizontalAlignment(SwingConstants.CENTER);
		minimizeIcon.setForeground(new Color(255, 255, 255));
		minimizeIcon.setOpaque(true);
		minimizeIcon.setBackground(SystemColor.desktop);
		
		minimizeIcon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				mainFrame.setState(Frame.ICONIFIED);
			}
		});
		
	}
	
	

}
