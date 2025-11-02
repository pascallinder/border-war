package borderwar.actors;

import borderwar.actions.AttackAction;
import borderwar.actions.MoveAction;

public class Cavalry extends Actor
{

	public Cavalry(int positionX, int positionY) 
	{
		super(positionX, positionY);
		setStrength(15);
		setHealth(55);
		setCost(32);
		setMaxLife(55);
		setAttackNumerator(0);
		setCostPerRound(3);
		setMoveRange(4);
		setAttackRange(1);
		setName("Kavalerie");
		setResourceName("cavalry%s.png");// %s wird ersetzt 
		
		getActions().add(new AttackAction());// neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new MoveAction());
	}

}
