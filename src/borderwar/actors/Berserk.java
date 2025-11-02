package borderwar.actors;

import borderwar.actions.AttackAction;
import borderwar.actions.MoveAction;

public class Berserk extends Actor //  erbt von Actor
{
	public Berserk(int positionX, int positionY)
	{
		super(positionX, positionY); // übernimmt position
		
		setStrength(9);
		setHealth(50);
		setCost(23);
		setMaxLife(50);
		setMoveRange(3);
		setCostPerRound(2);
		setAttackNumerator(0);
		setName("Berserker");
		setResourceName("berserk%s.png");// %s wird ersetzt 
		setAttackRange(1);
		getActions().add(new AttackAction()); // neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new MoveAction());
	}
}
