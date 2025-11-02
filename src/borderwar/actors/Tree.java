package borderwar.actors;

public class Tree extends Actor
{

	public Tree(int positionX, int positionY) 
	{
		super(positionX, positionY);
		setName("Tree");
		setAttackNumerator(0);
		setControllingPlayer(null);
		setResourceName("treeWhite.png");// Imagename
	}
	
}
