package client_server;

import java.net.InetAddress;
import java.net.Socket;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JToggleButton;

public class ClientGUI2 implements ActionListener {

	JFrame window = new JFrame("Event listener");

	JPanel panel = new JPanel();
	JButton buttonAverage = new JButton("Get Average");
	JButton buttonMax = new JButton("Get Maximum");
	JButton buttonMin = new JButton("Get Minimum");
	JLabel label = new JLabel("No Button Pressed");
    //New for ToggleButton
    JToggleButton toggleButton = new JToggleButton("Temperature/Humidity");
    String menu = "1";
     //Add the layout when creating your content pan

	public ClientGUI2() {
		
		
		buttonAverage.setPreferredSize(new Dimension(300, 100));
		buttonMin.setPreferredSize(new Dimension(300, 100));
		buttonMax.setPreferredSize(new Dimension(300, 100));
		label.setPreferredSize(new Dimension(200,100));
		
		buttonAverage.addActionListener(this);
		buttonMin.addActionListener(this);
		buttonMax.addActionListener(this);
		
		
	    //New for ToggleButton
		toggleButton.setText("Temperature/Humidity");
        toggleButton.addItemListener(itemListener);
        //end New

		panel.add(buttonAverage);
		panel.add(buttonMin);
		panel.add(buttonMax);
		panel.add(label);

		window.add(toggleButton, BorderLayout.NORTH);	
		window.getContentPane().add(panel);
		window.setSize(500, 700);
		window.pack();
		window.setVisible(true);	
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	

	
	public static void main(String[] args) throws Exception, InterruptedException {

		ClientGUI2 client = new ClientGUI2();

	}
    //New for ToggleButton
	ItemListener itemListener = new ItemListener() {
		 

        public void itemStateChanged(ItemEvent itemEvent)
        {

            // event is generated in button
            int state = itemEvent.getStateChange();

            // if selected set value for temperature
            if (state == ItemEvent.SELECTED) {
                menu = "1";
                toggleButton.setBackground(Color.red);
                toggleButton.setText("Temperature");
                System.out.println("Temperature");
                
            } // else set value for humidity
            else {
            	toggleButton.setBackground(Color.blue);
            	toggleButton.setText("Humidity");
                menu = "2";
                //Optional print to console
                System.out.println("Humidity");
            }
        }
    };
    // end New
	
	@Override
	public void actionPerformed(ActionEvent e ) {

		// When button pressed, get value from server according to button pressed
		// "1" means getAverage
		// "2" means getMaximum
		// "3" means getMinimum ... not coded yet
		

		if (e.getSource().equals(buttonAverage)) {

			try {
				label.setText("Average button was pressed");
				System.out.println("In Try");
				
				
				Socket s = connectToServer();

				String[] data = correspondWithServer(s, menu);
				double average = getAvg(data);
				if (average < 5) {
					panel.setBackground(Color.blue);
				} else if (average > 30) {
					panel.setBackground(Color.red);
				} else if ((average > 5) & (average < 30)) {
					panel.setBackground(Color.green);
				}
				System.out.println("Average of the 10 values is: " + average);

			} catch (IOException | InterruptedException e1) {
				e1.printStackTrace();
			}

		} else if (e.getSource().equals(buttonMax)) {
			label.setText("Maximum button was pressed");

			try {
				Socket s = connectToServer();
				String[] data = correspondWithServer(s, menu);
				double maximum = getmax(data);
				if (maximum < 5) {
					panel.setBackground(Color.blue);
				} else if (maximum > 30) {
					panel.setBackground(Color.red);
				} else if ((maximum > 5) & (maximum < 30)) {
					panel.setBackground(Color.green);
				}
				System.out.println("Maximum is "+maximum );
				
			} catch (IOException | InterruptedException e1) {
				e1.printStackTrace();
			}
		
		} else if (e.getSource().equals(buttonMin)) {
			

			try {
				Socket s = connectToServer();
				String[] data = correspondWithServer(s, menu);
				double minimum = getmin(data);
				if (minimum < 5) {
					panel.setBackground(Color.blue);
				} else if (minimum > 30) {
					panel.setBackground(Color.red);
				} else if ((minimum > 5) & (minimum < 30)) {
					panel.setBackground(Color.green);
				}
				System.out.println("Minimum is: " + minimum);
				
			} catch (IOException | InterruptedException e1) {
				e1.printStackTrace();
			}
		} 

	}
	
	


	public static Socket connectToServer() throws IOException, InterruptedException {
		// Use ipconfig (Windows) or ifconfig(Linux) to find the IP address
		// Change the IP address to that of your computer.
		InetAddress inet = InetAddress.getByName("192.168.8.150");// set up address of server
		// create socket using server ip address and port....
		Socket s = new Socket(inet, 2003);
		// wait patiently....
		Thread.sleep(200);
		// input from the socket (s)
		return s;

	}

	public static String[] correspondWithServer(Socket s, String menu) throws IOException {
		// String menu = "1";
		DataOutputStream writeToServer = new DataOutputStream(s.getOutputStream());
		writeToServer.writeBytes(menu);
		// input from the socket (s)
		InputStream in = s.getInputStream();
		// scanner object to access the input
		Scanner scanner = new Scanner(in);
		// inputLine is the next (only) line in our "document"
		String inputLine = scanner.nextLine();

		System.out.println(inputLine);// print entire line

		String[] data = inputLine.split(" ");// create array that splits on the space

		disconnectFromServer(scanner,s);  // disconnect Socket and Scanner
		return data;

	}

	public static double getAvg(String[] data) {
		double total = 0.0;
		for (String item : data) {
			total += Double.valueOf(item);
		}
		return total / data.length;

	}
public static double getmin(String[] data) {
		
		double mincheck = 1000;

		for (String item : data) {
			
			if (Double.valueOf(mincheck)< mincheck) {
			mincheck = Double.valueOf(mincheck);
		}
		}
		return mincheck;
		
	}
public static double getmax(String[] data) {
	
	double maxcheck = 0.0;

	for (String item : data) {
		if (Double.valueOf(maxcheck)> maxcheck) {
		maxcheck = Double.valueOf(maxcheck);
	}
	}
	return maxcheck;
	
}

	public static void disconnectFromServer(Scanner scanner, Socket s) throws IOException {
		scanner.close();
		s.close();
	}
}
