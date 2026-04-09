package miniproject;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
public class PasswordVault {

	public static void main(String[] args) {


		        JFrame f = new JFrame("Password Vault");

		        JTextField site = new JTextField();
		        site.setBounds(100, 50, 150, 25);

		        JTextField user = new JTextField();
		        user.setBounds(100, 100, 150, 25);

		        JTextField pass = new JTextField();
		        pass.setBounds(100, 150, 150, 25);

		        JButton save = new JButton("Save");
		        save.setBounds(120, 200, 100, 30);

		        JTextArea area = new JTextArea();
		        area.setBounds(50, 250, 250, 100);

		        f.add(new JLabel("Website:"));
		        f.getContentPane().getComponent(0).setBounds(30, 50, 100, 25);

		        f.add(site);

		        f.add(new JLabel("Username:"));
		        f.getContentPane().getComponent(2).setBounds(30, 100, 100, 25);

		        f.add(user);

		        f.add(new JLabel("Password:"));
		        f.getContentPane().getComponent(4).setBounds(30, 150, 100, 25);

		        f.add(pass);

		        f.add(save);
		        f.add(area);

		        save.addActionListener(new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		                try {
		                    FileWriter fw = new FileWriter("vault.txt", true);

		                    fw.write(site.getText() + ", " + user.getText() + ", " + pass.getText() + "\n");

		                    area.append(site.getText() + ", " + user.getText() + ", " + pass.getText() + "\n");

		                    fw.close();

		                } catch (Exception ex) {
		                    System.out.println("Error");
		                }
		            }
		        });

		        f.setSize(350, 420);
		        f.setLayout(null);
		        f.setVisible(true);
		    }
		}