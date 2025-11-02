package borderwar.actions;

import borderwar.actors.Actor;
import borderwar.controllers.GameController;

public class HealAction extends Action
{
	public HealAction()
	{
		setName("Heilen");
	}
	
	@Override
	public void preExecute(Actor actor)
	{
		if (actor.getAttackNumerator()<1)
		{
		GameController.instance().enableActionMode(this, actor, actor.getAttackRange()); // Im GameController wir  die Methode enableActionMode ausgeführt
		}
	}

	@Override
	public void execute(Actor actor, int x, int y) {
		if(GameController.instance().isValidPosition(x, y)== false){// Wenn jemand an der Position x und y ist wird false zurück gegeben
			if(GameController.instance().actorGetAttack(x, y)!=null)// Gibt den Actor zurück der an den Positionen x, y ist
			{
				Actor actorToHeal= GameController.instance().actorGetAttack(x, y);
				if(		actorToHeal.getName()!="Haus" && actorToHeal.getName()!="Tree"&&actorToHeal.getName()!="Kirche" // Überprüft ob es ein Haus/Baum/Burg/usw. ist
						&& actorToHeal.getName()!="Burg"&&actorToHeal.getName()!="Turm"&&actorToHeal.getName()!="Pferdestall"
						&&actorToHeal.getName()!="Burghaus")
				{
					if(actorToHeal.getHealth()!=actorToHeal.getMaxLife())//Überprüft das es nicht schon max Leben hat
					{
						if(actorToHeal.getControllingPlayer()==actor.getControllingPlayer())//Überprüft das die Einheit vom selben Spieler ist
						{
							actorToHeal.setHealth(actorToHeal.getHealth()+actor.getStrength());
							if(actorToHeal.getHealth()>actorToHeal.getMaxLife())// Wenn die Einheit mehr als die Maximalen Leben gehealt wird, wird der Einheit die maximalen Leben zugeschrieben
							{
								actorToHeal.setHealth(actorToHeal.getMaxLife());
							}
							actor.setAttackNumerator(1);// Zähler wird auf 1 gesetzt
						}
					}
				}
			}
		}
		GameController.instance().updateGameOverviewPanel();	
	}
}
