package borderwar.actors;

import borderwar.actions.AttackAction;
import borderwar.actions.CaptureAction;
import borderwar.actions.MoveAction;

public class Explorer extends Actor{

	public Explorer(int positionX, int positionY)
	{
		super(positionX, positionY);
		setStrength(5);
		setHealth(20);
		setMaxLife(20);
		setCost(12);
		setCostPerRound(1);
		setAttackNumerator(0);
		setMoveRange(4);
		setAttackRange(1);
		setName("Erkunder");
		setResourceName("explorer%s.png");// %s wird ersetzt 
		
		getActions().add(new AttackAction());// neue Actionen werden der Actionliste hinzugefügt
		getActions().add(new MoveAction());
		getActions().add(new CaptureAction());
	}

}
