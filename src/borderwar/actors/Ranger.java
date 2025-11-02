package borderwar.actors;

import borderwar.actions.AttackAction;
import borderwar.actions.MoveAction;

public class Ranger extends Actor //  erbt von Actor
{
	public Ranger(int positionX, int positionY)// übernimmmt Positionen
	{
		super(positionX, positionY);
		
		setStrength(10);
		setHealth(35);
		setMaxLife(35);
		setCost(22);
		setCostPerRound(2);
		setMoveRange(3);
		setAttackNumerator(0);
		setAttackRange(2);
		setName("Bogenschütze");
		setResourceName("ranger%s.png");// %s wird ersetzt 
		
		getActions().add(new AttackAction());// neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new MoveAction());
	}
}
