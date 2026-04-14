
public class physicsBall {
	public physicsBall (int ballDiameter, int ballMass) {
		this.ballDiameter = ballDiameter;
		this.ballMass = ballMass;
		
		position[0] = 0.0f; // X
		position[1] = 0.0f; // Y
	}
	
	int ballDiameter;
	int ballMass;
	
	public float[] position = new float[2];
	public float[] velocity = new float[2];
}
