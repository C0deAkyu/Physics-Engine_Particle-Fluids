import java.awt.*;
import javax.swing.*;

public class Frame extends JFrame{
	
	Panel panel;
	Frame(String title){
		
		panel = new Panel();
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		this.add(panel);
		this.pack();
		this.setLocationRelativeTo(null);
		this.setVisible(true);
		this.getTitle();
		this.setTitle(title);
	}
	

	

}
