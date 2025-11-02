package borderwar.actors;

import borderwar.actions.AttackAction;
import borderwar.actions.BuildChurchAction;
import borderwar.actions.BuildStableAction;
import borderwar.actions.BuildTowerAction;
import borderwar.actions.DeforstAction;
import borderwar.actions.MoveAction;

public class Worker extends Actor
{
	public Worker(int positionX, int positionY)// übernimmmt Positionen
	{
		super(positionX, positionY);
		
		setStrength(5);
		setHealth(20);
		setMaxLife(20);
		setMoveRange(3);
		setAttackNumerator(0);
		setAttackRange(1);
		setCost(20);
		setCostPerRound(1);
		setName("Arbeiter");
		setResourceName("worker%s.png");// %s wird ersetzt 
		
		getActions().add(new MoveAction());// neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new AttackAction());
		getActions().add(new DeforstAction());
		getActions().add(new BuildStableAction());
		getActions().add(new BuildChurchAction());
		getActions().add(new BuildTowerAction());
	}
}
