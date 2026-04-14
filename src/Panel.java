
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class Panel extends JPanel implements ActionListener, MouseListener, KeyListener, MouseMotionListener{
	
	final int PANEL_WIDTH = 900; // SCREEN DIMENSIONS
	final int PANEL_HEIGHT = 900;
	
	Timer timer;
	
	final int delay = 1; // SIMULATION SPEEDS - LOWER = FASTER
	
	final float graviConstant = 9.81f;
	final int graviMod = 15;
	
	int x = 0;
	int y = 1;
	
	int maxBalls = 4500;
	final int ballDiameter = 15;
	final int ballMass =500; // WIP
	
	boolean addingForce = false;
	
	int mouseXPos = 0;
	int mouseYPos = 0;
	float mouseForce = 30;
	float mouseForceDiameter = 10;
	boolean dragging = false;
	int forceMode = 1; // 1 = ATTRACT || 0 = REPEL
	
	physicsBall[] physicsObjects = new physicsBall[maxBalls];
	
	
	private Color ballColor = new Color(120, 200, 255);
	
	// GUI
	
	boolean shouldRun = true;
	
	JButton resetButton;
	JTextField objectNumberField;
	JLabel objectNumberLabel;
	
	// GRID PARTITIONING DATA
	
	final int gridSize = 5; // IMPORTANT: MAKE SURE THE SIZE IS A MULTIPLE OF BOTH PANEL DIMENSIONS 
	gridCell[][] gridCells = new gridCell[PANEL_WIDTH/gridSize][PANEL_HEIGHT/gridSize];

	Panel(){
		this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.addMouseListener(this);
        this.setFocusable(true);
        this.addKeyListener(this);
        addMouseMotionListener(this);
        this.setBackground(Color.BLACK);
        this.setLayout(null);
        
		resetButton = new JButton();
		resetButton.setBounds(5, 5, 100, 20);
		resetButton.addActionListener(this);
		resetButton.setFocusable(false);
		resetButton.setText("RESET");
		
		objectNumberField = new JTextField(4);
		objectNumberField.setText("" + maxBalls);
		objectNumberLabel = new JLabel("Obj. Num: ");
		objectNumberLabel.setFocusable(false);
		
		objectNumberField.setBounds(PANEL_WIDTH - 40, 5, 35, 20);
		objectNumberLabel.setBounds(PANEL_WIDTH - 98, 5, 60, 20);
		
		objectNumberLabel.setForeground(Color.WHITE);
		
		this.add(resetButton);
		this.add(objectNumberField);
		this.add(objectNumberLabel);
		
		timer = new Timer(delay, this);
		timer.start();
		
		for(int i = 0; i < physicsObjects.length; i++) {
			physicsObjects[i] = new physicsBall(ballDiameter, ballMass);
			
			int randSign = (int) (Math.random() * 3);
			float randVel = (float) (Math.random() * 10);
			
			randVel = (randSign==1) ? randVel : -randVel;
			physicsObjects[i].velocity[x] = randVel;
			physicsObjects[i].velocity[y] = randVel;
		}
		
		for(int g = 0; g < gridCells.length; g++) {
			for(int g2 = 0; g2 < gridCells[0].length; g2++) {
				gridCells[g][g2] = new gridCell(); 
			}
		}
	}
	
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);
	    Graphics2D g2d = (Graphics2D) g;
	    
	    g2d.setColor(ballColor);
	    
	    for(int i =0; i < physicsObjects.length; i++) { 
	        g2d.fillOval((int)physicsObjects[i].position[x], (int)physicsObjects[i].position[y], ballDiameter, ballDiameter);
	    }
	}

	@Override
	public void actionPerformed(ActionEvent e) { // SIMULATION LOOP
		if(e.getSource()==resetButton) {
			resetSystem();
		}
		
		for(int t = 0; t < gridCells.length; t++) {
			for(int p = 0; p < gridCells[0].length; p++) {
				gridCells[t][p].containedObjects.clear();
			}
		}
		
		for(int i = 0; i < physicsObjects.length; i++) {
			
			if(!addingForce) {
				
				physicsObjects[i].velocity[y]+=(graviConstant/graviMod); //ACCELERATION
			}
			
			if(physicsObjects[i].velocity[x] > 100.0f) { physicsObjects[i].velocity[x] = 100.0f; }
			if(physicsObjects[i].velocity[y] > 100.0f) { physicsObjects[i].velocity[y] = 100.0f; }

			
			
			physicsObjects[i].position[y]+= physicsObjects[i].velocity[y];
			physicsObjects[i].position[x]+= physicsObjects[i].velocity[x];
			
			
			int gridX = Math.floorDiv((int)physicsObjects[i].position[x], gridSize);
			int gridY = Math.floorDiv((int)physicsObjects[i].position[y], gridSize);
			
			gridX = (gridX < 0) ? 0 : gridX;
			gridY = (gridY < 0) ? 0 : gridY;
			
			gridX = (gridX >= PANEL_WIDTH/gridSize) ? PANEL_WIDTH/gridSize-1 : gridX;
			gridY = (gridY >= PANEL_HEIGHT/gridSize) ? PANEL_HEIGHT/gridSize-1 : gridY;
			
			gridCells[gridX][gridY].containedObjects.add(physicsObjects[i]);
			
			
			if((physicsObjects[i].position[y]+(ballDiameter/2) > PANEL_HEIGHT || physicsObjects[i].position[y]+(ballDiameter/2) <0) && physicsObjects[i].velocity[y] != 0) {
				//System.out.println("Collided Y");
				//System.out.println("Y VEL: " + ballVelocity[i][y]);
				
				physicsObjects[i].velocity[y] *= -0.7f;
				physicsObjects[i].position[y] = (physicsObjects[i].position[y]+(ballDiameter/2) <0) ? 0 : PANEL_HEIGHT-ballDiameter;
			}
			
			if((physicsObjects[i].position[x]+(ballDiameter/2) > PANEL_WIDTH || physicsObjects[i].position[x]+(ballDiameter/2) <0) && physicsObjects[i].velocity[x] != 0) {
				//System.out.println("Collided X");
				
				physicsObjects[i].velocity[x] *= -0.7f;
				physicsObjects[i].position[x] = (physicsObjects[i].position[x]+(ballDiameter/2) < 0) ? 0 : PANEL_WIDTH-ballDiameter;

			}
			
			for(int j = 0; j < gridCells[gridX][gridY].containedObjects.size(); j++) {
				physicsBall objectReference = gridCells[gridX][gridY].containedObjects.get(j);
				if(physicsObjects[i] == objectReference) continue;
				
				float dx = physicsObjects[i].position[x] - objectReference.position[x];
				float dy = physicsObjects[i].position[y] - objectReference.position[y];
				
				if(dx == 0.0f) {dx = 1.0f;}
				if(dy == 0.0f) {dy = 1.0f;}
				
				float distance = (float) Math.sqrt(dx * dx + dy * dy);

				if(distance < ballDiameter) {

					
				    float nx = dx / distance;
				    float ny = dy / distance;

				    // minimum distance to avoid overlap
				    float overlap = ballDiameter - distance;

				    // pushing them apart (equal amount)
				    physicsObjects[i].position[x] += nx * (overlap / 2);
				    physicsObjects[i].position[y] += ny * (overlap / 2);
				    objectReference.position[x] -= nx * (overlap / 2);
				    objectReference.position[y] -= ny * (overlap / 2);
				}		
			}	
		}
		
		if(addingForce) {
			for (int q = 0; q < physicsObjects.length; q++) {
					
				physicsObjects[q].velocity[x] =0;
				physicsObjects[q].velocity[y] =0;

				
				float dx = mouseXPos - physicsObjects[q].position[x];
				float dy = mouseYPos - physicsObjects[q].position[y];
				
				float distance = (float)Math.sqrt(dx * dx + dy * dy);

				if (distance > 0.001f) {
				    float nx = dx / distance;
				    float ny = dy / distance;

				   if(forceMode == 0) { //REPULSION
					    physicsObjects[q].velocity[x] -= nx*(graviConstant/graviMod)*mouseForce;
					    physicsObjects[q].velocity[y] -= ny*(graviConstant/graviMod)*mouseForce;
					
				   }
				   else { //ATTRACTION
					    physicsObjects[q].velocity[x] += nx*(graviConstant/graviMod)*mouseForce;
						physicsObjects[q].velocity[y] += ny*(graviConstant/graviMod)*mouseForce;
				   }

				}
			} 
		}
		
		if(shouldRun)repaint(); // RE-DRAWING THE FRAME (CALLING PAINT COMPONENT)
		
	}
	
	// USER INPUT

	@Override
	public void mouseClicked(MouseEvent e) {


	}

	@Override
	public void mousePressed(MouseEvent e) {
		mouseXPos = e.getX();
		mouseYPos = e.getY();
		dragging = true;
		addingForce = true;
		System.out.println("ADDING");
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		dragging = true;
		addingForce = false;	
		System.out.println("NOT ADDING");
		


	}

	@Override
	public void mouseEntered(MouseEvent e) {
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
        if(e.getKeyChar() == 'g' || e.getKeyChar() == 'G') {
        	forceMode = (forceMode==0) ? 1:0;
        }
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		
	}

	@Override
	public void mouseDragged(MouseEvent e) {
        if (dragging) {
            mouseXPos = e.getX();
            mouseYPos = e.getY();
        }
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		
	}
	
	public void resetSystem() {
		shouldRun = false;
		int newMax = 1;
		try {
			newMax = Integer.parseInt(objectNumberField.getText());
			if(newMax > 7000) {newMax = 7000;}
			if(newMax <= 0) {newMax = 1;}
			
			objectNumberField.setText("" + newMax);
		} catch(NumberFormatException ex){
            System.out.println("Please enter a valid number!");
            objectNumberField.setText("" + newMax);
		}
		
		maxBalls = newMax;
		
		physicsObjects = new physicsBall[maxBalls];
		
		for(int i = 0; i < physicsObjects.length; i++) {
			physicsObjects[i] = new physicsBall(ballDiameter, ballMass);
			
			int randSign = (int) (Math.random() * 3);
			float randVel = (float) (Math.random() * 10);
			
			randVel = (randSign==1) ? randVel : -randVel;
			physicsObjects[i].velocity[x] = randVel;
			physicsObjects[i].velocity[y] = randVel;
		}
		
		this.requestFocusInWindow();
		
		shouldRun = true;
	}
	
	// hello :) 
}

