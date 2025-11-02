package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.actors.Cavalry;
import borderwar.controllers.GameController;

public class SpawnCavalryAction extends Action{
	// Variabeln werden deklariert
			SpawnAction_ spawnAction;
			public SpawnCavalryAction()
			{
				setName("Kavallerie");// Name der Action wird gesetzt
			}
			

			@Override
			public void preExecute(Actor actor)
			{
				Actor actorSpawn = new Cavalry(0,0);
				spawnAction= new SpawnAction_();
				if(spawnAction.actionForPreExecute(actor, actorSpawn)){
				GameController.instance().enableActionMode(this, actor, actor.getSpawnRange());// wenn dieser wert True wird die Methode enableActionMode gestartet
				}
			}
			
			@Override
			public void execute(Actor actor, int x, int y)
			{
					spawnAction.actionForExecute(actor, x, y);// startet die Methode actionForExecute()
			}
}
