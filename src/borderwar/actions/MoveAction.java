package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.controllers.GameController;

public class MoveAction extends Action 
{
	public MoveAction()
	{
		setName("Bewegen");// Name der Action wird gesetzt
	}
	
	@Override
	public void preExecute(Actor actor)
	{
		if (actor.getMoveNumerator()<1)
		{
			GameController.instance().enableActionMode(this, actor, actor.getMoveRange()); // wenn dieser wert True wird die Methode enableActionMode gestartet
		}else{
			GameController.instance().enableActionMode(this, actor, 0); // Im GameController wir  die Methode enableActionMode ausgeführt
		}
	
	}
	
	@Override
	public void execute(Actor actor, int x, int y)
	{
		if (GameController.instance().isValidPosition(x, y)) // Wenn die Position auf dem Spiel nicht schon von etwas Anderem benutzt wird,
		{													// wird die Position der Einheit angepasst. 
			actor.setPositionX(x);
			actor.setPositionY(y);
			actor.setMoveNumerator(1);
		}
	}
}
