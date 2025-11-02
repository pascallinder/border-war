package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.actors.CastleHouse;
import borderwar.controllers.GameController;

public class BuildCastleExtension extends Action
{
	SpawnAction_ spawnAction;
	public BuildCastleExtension()
	{
		setName("Burghaus"); // Name der Action wird gesetzt
	}
	@Override
	public void preExecute(Actor actor)
	{
		Actor actorSpawn = new CastleHouse(0,0);
		spawnAction= new SpawnAction_();
			if(spawnAction.actionForPreExecuteForBuildings(actor, actorSpawn))// wenn dieser wert True wird die Methode enableActionMode gestartet
			{
			GameController.instance().enableActionMode(this, actor, actor.getSpawnRange());
		}
	}


	@Override
	public void execute(Actor actor, int x, int y)
	{
		spawnAction.actionForBuildingExecute(actor, x, y);// startet die Methode actionForBuildingExecute()
	}
}
