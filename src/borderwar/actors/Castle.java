package borderwar.actors;

import borderwar.actions.BuildCastleExtension;
import borderwar.actions.SpawnBerserkAction;
import borderwar.actions.SpawnRangerAction;
import borderwar.actions.SpawnWorkerAction;


public class Castle extends Actor// Berserker erbt von Actor
{
	public Castle(int positionX, int positionY) // übernimmt positionen
	{
		super(positionX, positionY);
		
		setName("Burg");
		setSpawnRange(1);
		setAttackNumerator(0);
		setAttackRange(1);
		setResourceName("castle%s.png");//%s wir ersetzt
		
		getActions().add(new SpawnBerserkAction());// neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new SpawnRangerAction());
		getActions().add(new SpawnWorkerAction());
		getActions().add(new BuildCastleExtension());
	}
}
