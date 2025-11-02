package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.controllers.GameController;

public class CaptureAction extends Action
{
	private Actor actorToCapture;
	public CaptureAction(){
		setName("Einnehmen");
	}

	@Override
	public void preExecute(Actor actor) 
	{
		if(actor.getAttackNumerator()<1)
		{
		GameController.instance().enableActionMode(this, actor, actor.getAttackRange()); // wenn dieser wert True wird die Methode enableActionMode gestartet
		}
	}

	@Override
	public void execute(Actor actor, int x, int y) 
	{
		if(GameController.instance().isValidPosition(x, y)== false)// Wenn jemand auf Feld x,y steht wird fals zurück gegeben
		{
			if(GameController.instance().actorGetAttack(x, y)!=null)
			{
				actorToCapture=GameController.instance().actorGetAttack(x, y);// Einheit wird zurück gegeben welche auf den Felder x,y liegen
				if (actorToCapture.getName()=="Haus")// Wenn es ein Haus ist wird das Haus dem Spieler der Einheit gut geschrieben
				{
					if(actorToCapture.getControllingPlayer()!=actor.getControllingPlayer()){
						GameController.instance().spawnHouseForActivePlayer(actorToCapture ,actorToCapture.getPositionX(), 
								actorToCapture.getPositionY(), actor.getTeam(), actor);
						actor.setAttackNumerator(1);// Zähler wird auf 1 gesetzt
						if(GameController.instance().isDefenderModActive())// Wenn 2ter Modus aktiv ist wird diese Methode gestartet und es werden 2 Actors auf dem 
							// Spiel gespawnt
						{
							GameController.instance().spawnAfterCapture();
						}
					}
				}
			}
		}
	}
}
