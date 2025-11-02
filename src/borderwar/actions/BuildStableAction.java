package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.actors.Stable;
import borderwar.controllers.GameController;

public class BuildStableAction extends Action 
{
	
	SpawnAction_ spawnAction;
	public BuildStableAction()
	{
		setName("Pferdestall"); // Name der Action wird gesetzt
	}
	@Override
	public void preExecute(Actor actor)
	{
		if (actor.getAttackNumerator()<1)
		{
		Actor actorSpawn = new Stable(0,0);
		spawnAction= new SpawnAction_();
			if(spawnAction.actionForPreExecuteForBuildings(actor, actorSpawn))//wenn dieser wert True wird die Methode enableActionMode gestartet
			{
			GameController.instance().enableActionMode(this, actor, actor.getAttackRange());
			}
		}
	}


	@Override
	public void execute(Actor actor, int x, int y)
	{
		spawnAction.actionForBuildingExecute(actor, x, y);// startet die Methode actionForBuildingExecute()
	}
}
