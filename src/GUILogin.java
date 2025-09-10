import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class GUILogin implements ActionListener {
	
	private static JFrame frame;
	private static JPanel panel;
	private static JLabel username;
	private static JTextField userfield;
	private static JLabel password;
	private static JPasswordField passfield;
	private static JButton login;
	private static JLabel success;

	public static void main(String[] args) {
	    frame = new JFrame();
		frame.setSize(100, 100);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		panel = new JPanel();
		
		frame.add(panel);
		panel.setLayout(null);
		
	    username = new JLabel("Username: ");
		username.setBounds(10, 20, 80, 25);
		panel.add(username);
		
	    userfield = new JTextField();
		userfield.setBounds(100, 20, 165, 25);
		panel.add(userfield);
		
		
		
		
	    password = new JLabel("Password: ");
		password.setBounds(10, 50, 80, 25);
		panel.add(password);
		
	    passfield = new JPasswordField();
		passfield.setBounds(100, 50, 165, 25);
		panel.add(passfield);
		
		
	    login = new JButton("Login");
		login.setBounds(140, 80, 80, 25);
		panel.add(login);
		login.addActionListener(new GUILogin());
		
		
		
		success = new JLabel("");
		success.setBounds(10, 110, 300, 25);
		panel.add(success);
	
		

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String username = userfield.getText();
		String password = passfield.getText();
		System.out.println(username + " , " + password);
		
		if(username.equals("Abdullah") && password.equals("1798")) {
			
			success.setText("Login Successful!");
			
			
			}
				
		}
		
	}


