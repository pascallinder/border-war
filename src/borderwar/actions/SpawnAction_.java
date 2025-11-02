package borderwar.actions;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import borderwar.Player;
import borderwar.actors.Actor;
import borderwar.controllers.GameController;

public class SpawnAction_ {
	private int moneyAfterSpawn; // Geld nach dem erstellen der Einheit 
	private Actor actorToSpawn;// Welche Einheit soll erstellt werden
	private int moneyPerTurnAfterSpawn;
	
	public boolean actionForPreExecute(Actor actor, Actor actorSpawn){
		
		Player activePlayer = actor.getControllingPlayer();// Wird abgefragt welcher Spieler die Einheit Kontrolliert , dieser wird zum aktiven Spieler
		int money = activePlayer.getMoney(); // von diesem wird dann das Momentane Geld abgefragt
		int moneyPerTurn = activePlayer.getMoneyPerTurn();
		
		actorToSpawn = actorSpawn;// Einheit wird definiert

		moneyAfterSpawn = money - actorToSpawn.getCost();// Momentanes Geld - die Kosten für die Einheit
		moneyPerTurnAfterSpawn= moneyPerTurn - actorToSpawn.getCostPerRound();
		
		if (moneyAfterSpawn < 0) // Wenn das Geld kleiner als 0 ist, verlässt es die Methode
		{
			JOptionPane toFewMoney=new JOptionPane("Kein Geld mehr!");
			JDialog diaglogForToFewMoney = toFewMoney.createDialog((JFrame)null, "Mitteilung");
			diaglogForToFewMoney.setLocation(400, 400);
			diaglogForToFewMoney.setVisible(true);
			return false;
		}
		
		if (activePlayer.getTroops().size() >= 25)// Maximale Anzahl von Einheiten --> 25
		{
			JOptionPane toManyTroops=new JOptionPane("Maximale Truppen Anzahl erreicht!");
			JDialog diaglogForToManyTroops = toManyTroops.createDialog((JFrame)null, "Mitteilung");
			diaglogForToManyTroops.setLocation(400, 400);
			diaglogForToManyTroops.setVisible(true);
			return false;
		}
		return true;
	}
	public boolean actionForPreExecuteForBuildings(Actor actor, Actor actorSpawn){
		Player activePlayer = actor.getControllingPlayer();// Wird abgefragt welcher Spieler die Einheit Kontrolliert , dieser wird zum aktiven Spieler
		int money = activePlayer.getMoney(); // von diesem wird dann das Momentane Geld abgefragt
		int moneyPerTurn = activePlayer.getMoneyPerTurn();
		
		actorToSpawn = actorSpawn;// Einheit wird definiert

		moneyAfterSpawn = money - actorToSpawn.getCost();// Momentanes Geld - die Kosten für die Einheit
		moneyPerTurnAfterSpawn= moneyPerTurn - actorToSpawn.getCostPerRound();
		
		if (moneyAfterSpawn < 0) // Wenn das Geld kleiner als 0 ist, verlässt es die Methode
		{
			JOptionPane toFewMoney=new JOptionPane("Kein Geld mehr!");
			JDialog diaglogForToFewMoney = toFewMoney.createDialog((JFrame)null, "Mitteilung");
			diaglogForToFewMoney.setLocation(400, 400);
			diaglogForToFewMoney.setVisible(true);
			return false;
		}
		return true;
		}
		public void actionForBuildingExecute(Actor actor, int x, int y){
		if (GameController.instance().isValidPosition(x, y))// Überprüfung der Position 
		{
			actor.getControllingPlayer().setMoney(moneyAfterSpawn); // Geld wird neu gesetzt
			actor.getControllingPlayer().setMoneyPerTurn(moneyPerTurnAfterSpawn);
			actorToSpawn.setPositionX(x); // Position der Einheit wird gesetzt
			actorToSpawn.setPositionY(y);
			actorToSpawn.setMoveNumerator(1);
			actorToSpawn.setAttackNumerator(1);
			actor.setAttackNumerator(1);
			GameController.instance().spawnForActivePlayer(actorToSpawn); // die Einheit wird der Methode spawnForActivePlayer im Gamecontroller mitgegeben
		}
	}
	
	public void actionForExecute(Actor actor, int x, int y){
		if (GameController.instance().isValidPosition(x, y))// Überprüfung der Position 
		{
			actor.getControllingPlayer().setMoney(moneyAfterSpawn); // Geld wird neu gesetzt
			actor.getControllingPlayer().setMoneyPerTurn(moneyPerTurnAfterSpawn);
			actorToSpawn.setPositionX(x); // Position der Einheit wird gesetzt
			actorToSpawn.setPositionY(y);
			actorToSpawn.setMoveNumerator(1);
			actorToSpawn.setAttackNumerator(1);
			GameController.instance().spawnForActivePlayer(actorToSpawn); // die Einheit wird der Methode spawnForActivePlayer im Gamecontroller mitgegeben
		}
	}
	
}
