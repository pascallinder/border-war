package borderwar.actions;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import borderwar.actors.Actor;
import borderwar.controllers.GameController;

public class AttackAction extends Action //Erbt von Action
{
	public AttackAction()
	{
		setName("Angreifen"); // Name der Action wird gesetzt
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
	public void execute(Actor actor, int x, int y)
	{
		if(GameController.instance().isValidPosition(x, y)== false)// Wenn jemand an der Position x und y ist wird false zurück gegeben
		{
			if(GameController.instance().actorGetAttack(x, y)!=null)// Gibt den Actor zurück der an den Positionen x, y ist
			{
				Actor actorToAttack= GameController.instance().actorGetAttack(x, y);
				if( actorToAttack.getControllingPlayer() != actor.getControllingPlayer() // Überprüft ob es ein Haus/Baum/Burg ist
						&& actorToAttack.getName()!="Haus" 
						&& actorToAttack.getName()!="Tree" 
						&& actorToAttack.getName()!="Burg")
				{
					if (actorToAttack.getPositionX()+1<actor.getPositionX()||actorToAttack.getPositionX()-1>actor.getPositionX()||	// Überprüft ob der Abstand zwischen den Einheiten mehr als 1 ist
							actorToAttack.getPositionY()+1<actor.getPositionY()||actorToAttack.getPositionY()-1>actor.getPositionY() )
					{
						int dmgToActorOnBoard=actorToAttack.getHealth()-actor.getStrength();// Schaden an Verteidiger
						actorToAttack.setHealth(dmgToActorOnBoard);
						if (actorToAttack.getHealth()<=0)
						{
							dead(actorToAttack);// entfernt die Einheit von der Spielfläche
							if(actorToAttack.getName()=="Held")// Wenn der Held stirbt kommt  der  Gewinner in form von einer Message eine Gratulation
							{
								String nameOfTheWinner=actor.getControllingPlayer().getName();
								JOptionPane winnerLabel=new JOptionPane("Herzlichen Glückwunsch "+nameOfTheWinner+", du hast gewonnen!");
								JDialog diaglogForwinnerLabel = winnerLabel.createDialog((JFrame)null, "BorderWar");
								diaglogForwinnerLabel.setLocation(400, 400);
								diaglogForwinnerLabel.setVisible(true);
								GameController.instance().visibleactive();// Beendet das Programm
							}
						}
					}
					else
					{
						int dmgToActorOnBoard=actorToAttack.getHealth()-actor.getStrength();// Schaden an Verteidiger
						actorToAttack.setHealth(dmgToActorOnBoard);
						if(actorToAttack.getHealth()>0)
						{
							int dmgToAttacker=actor.getHealth()-actorToAttack.getStrength()/2;// Wenn der Verteidiger nicht tot ist greift er mit der Hälfte seiner Stärke an
							actor.setHealth(dmgToAttacker);
						}
						if (actor.getHealth()<=0)
						{
							dead(actor);// Wenn er weniger als 0 leben hat wird er vom Spielfeld entfernt
							if(actor.getName()=="Held")// Wenn der Held stirbt kommt  der  Gewinner in form von einer Message eine Gratulation
							{
								String nameOfTheWinner=actorToAttack.getControllingPlayer().getName();
								JOptionPane winnerLabel=new JOptionPane("Herzlichen Glückwunsch "+nameOfTheWinner+", du hast gewonnen!");
								JDialog diaglogForwinnerLabel = winnerLabel.createDialog((JFrame)null, "BorderWar");
								diaglogForwinnerLabel.setLocation(400, 400);
								diaglogForwinnerLabel.setVisible(true);
								GameController.instance().visibleactive();
							}
							return;
						}
						if (actorToAttack.getHealth()<=0)
						{
							dead(actorToAttack);
							if(actorToAttack.getName()=="Held")// Wenn der Held(Angreifer) stirbt kommt  der  Gewinner in form von einer Message eine Gratulation
							{
								String nameOfTheWinner=actor.getControllingPlayer().getName();
								JOptionPane winnerLabel=new JOptionPane("Herzlichen Glückwunsch "+nameOfTheWinner+", du hast gewonnen!");
								JDialog diaglogForwinnerLabel = winnerLabel.createDialog((JFrame)null, "BorderWar");
								diaglogForwinnerLabel.setLocation(400, 400);
								diaglogForwinnerLabel.setVisible(true);
								GameController.instance().visibleactive();
							}
						}
					}
					actor.setAttackNumerator(1);// Zähler der Angriffe wird auf eins gesetzt
					GameController.instance().updateGameOverviewPanel();// GameOverview wirdgeupdated
				}
			}
		}
	}
	public void dead(Actor deadActor){
		GameController.instance().actorDie(deadActor);// Methode zum entfernen der Einheit
	}
}
