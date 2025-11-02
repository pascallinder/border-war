package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.actors.Healer;
import borderwar.controllers.GameController;

public class SpawnHealerAction extends Action{
	SpawnAction_ spawnAction;
	public SpawnHealerAction(){
		setName("Heiler");
	}
	@Override
	public void preExecute(Actor actor) {
		Actor actorSpawn = new Healer(0,0);
		spawnAction= new SpawnAction_();
		if(spawnAction.actionForPreExecute(actor, actorSpawn)){
		GameController.instance().enableActionMode(this, actor, actor.getSpawnRange());// wenn dieser wert True wird die Methode enableActionMode gestartet
		}
		
	}

	@Override
	public void execute(Actor actor, int x, int y) {
		// TODO Auto-generated method stub
		spawnAction.actionForExecute(actor, x, y);
	}

}
