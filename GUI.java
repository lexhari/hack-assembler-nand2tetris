package proj6;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import javax.swing.*;

// RUN THIS FILE

public class GUI extends JFrame implements ActionListener{
	
	JButton button;
	JLabel description;
	JPanel buttonDiv;
	ImageIcon icon;
	
	// GUI Constructor
	GUI() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close operation
		this.setTitle("Assembler");
		this.setLocationRelativeTo(null); // Window location
		this.setLayout(new BorderLayout());
		
		description = new JLabel("Upload .asm file to translate into machine code");
		description.setHorizontalAlignment(SwingConstants.CENTER);
		
		buttonDiv = new JPanel();
		buttonDiv.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		button = new JButton("Upload file");
		button.setFocusable(false);
		button.addActionListener(this);
		
		buttonDiv.add(button);
		
		this.add(buttonDiv, BorderLayout.SOUTH);
		this.add(description, BorderLayout.NORTH);
		
		this.pack();
		this.setSize(350,100);
		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==button) {
			JFileChooser fileUpload = new JFileChooser();
			
			int popUp = fileUpload.showOpenDialog(null); // Open file window
			
			if(popUp == JFileChooser.APPROVE_OPTION) { // If file is selected
				File filePath = new File(fileUpload.getSelectedFile().getAbsolutePath()); // Get selected file path
				
				// Initialize output file destination
				String fileName = fileUpload.getSelectedFile().getName().replace(".asm", ".hack");
				String parentPath = fileUpload.getSelectedFile().getParent();
				String outputPath = parentPath + "\\" + fileName;
				
				HackAssembler assembler = new HackAssembler();
				
				// Call assemble method from Assembler class
				assembler.assemble(filePath.toString(), outputPath);
				
				// Debugging
				System.out.println("INPUT FILE: " + filePath.toString());
				System.out.println("OUTPUT FILE: " + outputPath);
				
				// Pop-up upon completion of translation
				JPanel panel = new JPanel();
				panel.setLayout(new BorderLayout());

				JLabel popupMessage = new JLabel("Translation complete! File saved in " + outputPath);
				popupMessage.setHorizontalAlignment(SwingConstants.CENTER);

				JButton openLocationButton = new JButton("Open Location");
				openLocationButton.addActionListener(e1 -> {
					try {
						Desktop.getDesktop().open(new File(parentPath));
					} catch (IOException ex) {
						ex.printStackTrace(); // Handle the exception
					}
				});

				panel.add(popupMessage, BorderLayout.CENTER);
				panel.add(openLocationButton, BorderLayout.SOUTH);

				// Show the custom dialog
				JOptionPane.showMessageDialog(this, panel, "Translation Complete", JOptionPane.INFORMATION_MESSAGE);
			}
		}
	}
	
	public static void main(String[] args) {
		new GUI(); // GUI instance
	}
}
