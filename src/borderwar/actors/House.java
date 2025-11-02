package borderwar.actors;

public class House extends Actor //  erbt von Actor
{

	public House(int positionX, int positionY)// übernimmmt Positionen
	{
		super(positionX, positionY);
		setName("Haus");
		setAttackNumerator(0);
		setCostPerRound(-10);
		setResourceName("house%s.png"); // %s wird ersetzt 
	}
	
}
