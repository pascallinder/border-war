package borderwar.actors;

import borderwar.actions.AttackAction;
import borderwar.actions.MoveAction;

public class Hero extends Actor //erbt von Actor
{

	public Hero(int positionX, int positionY) // übernimmmt Positionen
	{
		super(positionX, positionY);
		setName("Held");
		setAttackRange(1);
		setAttackNumerator(0);
		setMoveRange(2);
		setStrength(20);
		setHealth(100);
		setMaxLife(100);
		setResourceName("hero%s.png"); // %s wird ersetzt
		
		getActions().add(new AttackAction()); // neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new MoveAction());
	}

}
