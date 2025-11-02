package borderwar.actors;

import borderwar.actions.HealAction;
import borderwar.actions.MoveAction;

public class Healer extends Actor {

	public Healer(int positionX, int positionY) {
		super(positionX, positionY);
		setStrength(10);
		setHealth(25);
		setMaxLife(25);
		setCost(25);
		setCostPerRound(2);
		setAttackNumerator(0);
		setCostPerRound(2);
		setMoveRange(3);
		setAttackRange(1);
		setName("Heiler");
		setResourceName("healer%s.png");// %s wird ersetzt 
		
		getActions().add(new MoveAction());// Actions werden der Liste hinzugefügt
		getActions().add(new HealAction());
	}

}
