package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.controllers.GameController;

public class DeforstAction extends Action
{
	public DeforstAction()
	{	
		setName("Abholzen");
	}
	@Override
	public void preExecute(Actor actor)
	{
		if (actor.getAttackNumerator()<1)
		{
			GameController.instance().enableActionMode(this, actor, actor.getAttackRange());// wenn dieser wert True wird die Methode enableActionMode gestartet
		}
	}

	@Override
	public void execute(Actor actor, int x, int y)
	{
		if (GameController.instance().isValidPosition(x, y)==false)// Wenn auf dem Feld eine Einheit ist wird diese zurück gegeben
		{
			if (GameController.instance().actorGetAttack(x, y)!=null)
			{
				Actor actorToDeforst=GameController.instance().actorGetAttack(x, y); // Einheit welche auf dem Spielfeld an Stelle x,y liegen wird zurück gegeben 
				if (actorToDeforst.getName()=="Tree")// Wenn es ein Baum ist wird dieser vom Spielfeld entfernt und dem Spieler 35 Gold zugeschrieben
				{
					deforest(actorToDeforst);
					actor.getControllingPlayer().setMoney(actor.getControllingPlayer().getMoney()+35);
					actor.setAttackNumerator(1);
					GameController.instance().updateGameOverviewPanel();
				}
			}
		}
		
	}
	public void deforest(Actor deforstActor)
	{
		GameController.instance().actorDie(deforstActor);
	}
}
