package borderwar.actors;

import borderwar.actions.SpawnCavalryAction;
import borderwar.actions.SpawnExplorerAction;

public class Stable extends Actor 
{
	public Stable(int positionX, int positionY) // übernimmt positionen
	{
		super(positionX, positionY);
		
		setName("Pferdestall");
		setSpawnRange(1);
		setCost(50);
		setAttackNumerator(0);
		setStrength(0);
		setHealth(70);
		setResourceName("stable%s.png");//%s wir ersetzt
		
		getActions().add(new SpawnExplorerAction());
		getActions().add(new SpawnCavalryAction());// neue Actionen werden der Actionliste hinzugefügt
	}
}
