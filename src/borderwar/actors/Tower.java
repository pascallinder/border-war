package borderwar.actors;

import borderwar.actions.AttackAction;

public class Tower extends Actor //  erbt von Actor
{
	public Tower(int positionX, int positionY)// übernimmmt Positionen
	{
		super(positionX, positionY);
		
		setStrength(10);
		setHealth(35);
		setAttackRange(2);
		setAttackNumerator(0);
		setCost(18);
		setCostPerRound(2);
		setName("Turm");
		setResourceName("tower%s.png");// %s wird ersetzt 
		
		getActions().add(new AttackAction());// neue Actionen werden der Actionliste hinzugefügt
	}
}
