package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.actors.Tower;
import borderwar.controllers.GameController;

public class BuildTowerAction extends Action
{
	SpawnAction_ spawnAction;
	public BuildTowerAction()
	{
		setName("Turm"); // Name der Action wird gesetzt
	}
	
	@Override
	public void preExecute(Actor actor)
	{
		if (actor.getAttackNumerator()<1)
		{
		Actor actorSpawn = new Tower(0,0);
		spawnAction= new SpawnAction_();
			if(spawnAction.actionForPreExecuteForBuildings(actor, actorSpawn))
			{
			GameController.instance().enableActionMode(this, actor, actor.getAttackRange());// wenn dieser wert True wird die Methode enableActionMode gestartet
			}
		}
	}

	@Override
	public void execute(Actor actor, int x, int y)
	{
		spawnAction.actionForBuildingExecute(actor, x, y);// startet die Methode actionForBuildingExecute()
	}
	
}
