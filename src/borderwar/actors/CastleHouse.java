package borderwar.actors;


public class CastleHouse extends Actor 
{

	public CastleHouse(int positionX, int positionY)
	{
		super(positionX, positionY);
		setName("Burghaus");
		setCost(30);
		setAttackNumerator(0);
		setCostPerRound(-5);
		setStrength(0);
		setHealth(120);
		setResourceName("castleExtension%s.png");//%s wir ersetzt
	}

}
