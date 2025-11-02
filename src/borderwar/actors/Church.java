package borderwar.actors;

import borderwar.actions.SpawnHealerAction;

public class Church extends Actor {

	public Church(int positionX, int positionY)
	{
		super(positionX, positionY);
		setName("Kirche");
		setHealth(90);
		setCost(50);
		setCostPerRound(1);
		setAttackNumerator(0);
		setSpawnRange(1);
		setResourceName("church%s.png");//%s wir ersetzt
		
		getActions().add(new SpawnHealerAction());// Actions werden der Liste hinzugefügt

	}

}
