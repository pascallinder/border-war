package borderwar.controllers;

import java.util.HashMap;



import borderwar.Board;
import borderwar.ObjectUpdateListener;
import borderwar.Player;
import borderwar.Team;
import borderwar.actions.Action;
import borderwar.actors.*;

public class GameController
{
	private GameController() {};
	// Variabeln werden deklariert 
	private final int LISTENER_ACTIVE_PLAYER = 0;
	private final int LISTENER_BOARD = 1;
	
	private static GameController instance;
	
	private boolean visible;
	private final int LISTENER_VISIBLE = 2;
	private final int LISTENER_VISIBLE_POPUP=3;
	private final int LISTENER_WINDOW_VISIBLE=4;
	
	private Player activePlayer;
	private Player idlePlayer;
	private Board board;
	
	private Action currentActionModeAction;
	private boolean isActionModeActive;
	private int actionModeRange;
	private Actor actionModeActor;
	
	private boolean isPlaceCorrect;
	private boolean isPlaceCorrect2;
	
	private boolean defenderModActive;
	private Ranger activeRanger1;
	private Berserk activeBerserk1;
	
	

	private HashMap<ObjectUpdateListener, Integer > listeners = new HashMap<>(); // neue Map wird erstellt mit dem Type UpdateListener
	
	public static GameController instance()// Erzeugt eine Instance, wenn instance==null ist sonst wird die bisherige verwendet
	{
		if (instance == null)
		{
			instance = new GameController();
		}
		
		return instance;
	}
	
	public void nextTurn()
	{
		resetActionMode();//Alle Action werte werden zurückgesetzt
		
		Player tempPlayer = activePlayer; //der Aktive Spieler wird in eine Zischenablage gespeichert
		activePlayer = idlePlayer;// der inaktive Spieler wird dem aktiven Spieler zugewissen
		idlePlayer = tempPlayer;// und die Zwischenablage wird dem inaktiven Spieler zugewiesen (Aktiv wird Passiv, Passiv wird Aktiv)
		
		activePlayer.moneyup();
		activePlayer.incrementTurnCount();
		for(Actor actor : board.getActors()){
			actor.setMoveNumerator(0);
			actor.setAttackNumerator(0);
		}
		
		notifyObjectListeners(LISTENER_VISIBLE_POPUP,visible);
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer);// aktive Spieler wird geupdated
	}
	
	public void registerMenu(ObjectUpdateListener listener) 
	{// registriert das Menü um Visible true or false zu setzten 
		visible=true;
		listeners.put(listener, LISTENER_VISIBLE);
	}
	public void registerPopup(ObjectUpdateListener listener){
		visible=true;
		listeners.put(listener, LISTENER_VISIBLE_POPUP);
	}
	public void  visibleinactive()
	{
		visible=false;
		notifyObjectListeners(LISTENER_VISIBLE, visible); // setzt visible false
	}
	public void  visibleactive()
	{
		visible=true;
		notifyObjectListeners(LISTENER_VISIBLE, visible); // setzt visible true
		notifyObjectListeners(LISTENER_WINDOW_VISIBLE, visible);
	}
	public void enableActionMode(Action action, Actor actor, int range) // Variabeln für Graphics2d werden gesetzt
	{
		currentActionModeAction = action;
		actionModeActor = actor; 
		actionModeRange = range;
		isActionModeActive = true; 
		
		notifyObjectListeners(LISTENER_BOARD, board); // Listener_Board == value | board== key board wird geupdated
	}
	public void updateGameOverviewPanel(){
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer); // updated den aktuellen Spieler und das UI 
	}
	
	public void finishActionMode(int x, int y)
	{
	if (checkIsInActionModeRange(x, y))
	{
			currentActionModeAction.execute(actionModeActor, x, y); // Gibt der Methode von der Action currenActionModeAction Parameter mit und führt diese aus, wenn sie in der Range ist
	}
		
			resetActionMode();
	}
	
	public boolean checkIsInActionModeRange(int x, int y) // Überprüft die Range der Einheit
	{
		if (!isActionModeActive) // wenn der ActionMod nicht true ist wird false zurück gegeben
		{
			return false;
		}
		
		int actorX = actionModeActor.getPositionX();
		int actorY = actionModeActor.getPositionY();
		int range = actionModeRange;
		
		if (x <= actorX + range && x >= actorX - range && // position der Einheit + die range der Einheit 
			y <= actorY + range && y >= actorY - range) 
		{
			return true; // Wenn es innerhalb der Range ist wird true zurück gegeben sonst false
		}
		return false;
	}
	
	private void resetActionMode()// setzt Action-Variable zurück
	{
		currentActionModeAction = null;
		
		actionModeActor = null;
		actionModeRange = 0;
		isActionModeActive = false;
		
		notifyObjectListeners(LISTENER_BOARD, board); // Updated das Feld
	}
	
	public boolean belongsToActivePlayer(Actor actor)
	{
		return actor.getControllingPlayer() == activePlayer; // False die Einheit vom aktiven Spieler kontrolliert wird, wird sie zurück gegeben
	}
	
	public boolean isValidPosition(int x, int y) // Überprüft ob irgendjemand auf dem Feld ist, dass man angeklickt hat
	{
		for (Actor actorOnBoard : board.getActors())
		{
			if (actorOnBoard.getPositionX() == x &&// Wird false zurückgegeben wenn die position der Einheit auf dem Feld liegt
					actorOnBoard.getPositionY() == y)
			{	
				return false;
			}
		}//Sonst wird true zurückgegeben
		return true;
	}
	public Actor actorGetAttack(int x, int y)//return den Actor welcher an Position x und y ist
	{
		for(Actor actorOnBoard : board.getActors())
		{
			if(actorOnBoard.getPositionX() == x && actorOnBoard.getPositionY()==y){
				return actorOnBoard;
			}
		}
		return null;
	}
	
	public void actorDie(Actor actor)// entfernt einen Actor vom Spielfeld
	{
		Board boardTmp=new Board();
		for(Actor actorOnBoard : board.getActors())
		{
			boardTmp.getActors().add(actorOnBoard); // alle Actor werden in eine temporäre Liste von Actors geschoben(sonst gibt es eine FehlerMeldung)
			if (actorOnBoard.getPositionX()==actor.getPositionX()&&actorOnBoard.getPositionY()==actor.getPositionY())
			{
				boardTmp.getActors().remove(actorOnBoard);// Actor wird entfernt
			}
		}
		board= new Board();// neues Board wird erstellt
		for(Actor actorOnTmpBoard : boardTmp.getActors()){
			if (actor.getName()!="Tree")
			{
				actor.getControllingPlayer().getTroops().remove(actor);// Jeder Actor wird in dass neue Board eingefügt
			}
			board.getActors().add(actorOnTmpBoard);
		}
		notifyObjectListeners(LISTENER_BOARD, board);// Board und UI wird geupdated
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer);
	}
	public void spawnForActivePlayer(Actor actorToSpawn)
	{
		board.getActors().add(actorToSpawn); // Actor wird der liste mit allen Actors hinzugefügt
		
		actorToSpawn.setControllingPlayer(activePlayer);// Actor wird dem aktiven Spieler zugewiesen
		if(actorToSpawn.getName()!="Burghaus"&&actorToSpawn.getName()!="Pferdestall"
				&&actorToSpawn.getName()!="Turm"&&actorToSpawn.getName()!="Kirche")
		activePlayer.getTroops().add(actorToSpawn);// Actor wird in die Liste der Einheiten des aktiven Spieler aufgenommen
		
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer); //Spieler wird geupdated
		notifyObjectListeners(LISTENER_BOARD, board);//Feld wird geupdated
	}
	
	public void spawnHouseForActivePlayer(Actor houseToSpawn, int x, int y, Team team, Actor actor2){// Spawnt ein Haus für den Spieler welche es eingenommen hat
		for ( Actor actor :board.getActors()){
			if(houseToSpawn.equals(actor))
			{
				if(actor.getControllingPlayer()==idlePlayer)
				{
					actor.getControllingPlayer().setMoneyPerTurn(actor.getControllingPlayer().getMoneyPerTurn()+houseToSpawn.getCostPerRound());
				}
				if(team.toString()=="Grey")// Wenn es  Grau ist wird das Haus dem Spieler grau gutgeschrieben, sonst Spieler Schwarz
				{
				actor.setControllingPlayer(activePlayer);
				actor2.getControllingPlayer().setMoneyPerTurn(actor2.getControllingPlayer().getMoneyPerTurn()-houseToSpawn.getCostPerRound());
				}
				else
				{
				actor.setControllingPlayer(activePlayer);
				actor2.getControllingPlayer().setMoneyPerTurn(actor2.getControllingPlayer().getMoneyPerTurn()-houseToSpawn.getCostPerRound());
				}
			}
		}
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer);//Spieler wird geupdated
		notifyObjectListeners(LISTENER_BOARD, board);//Feld wird geupdated
	}
	
	public void initPlayers(String activePlayerName, String idlePlayerName) // initalisiert 2 Spieler mit Namen und Teamfarbe
	{
		activePlayer = new Player(activePlayerName, Team.Black); // 
		idlePlayer = new Player(idlePlayerName, Team.Grey);
		
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer); // Spieler wird geupdated
	}
	
	public void initBoard() // neues Spielefeld wird initalisiert
	{
		board = new Board();
		for( int j=0; j<20; j++)
		{
			int random1=(int)Math.round(Math.random()*15);
			int random2=(int)Math.round(Math.random()*15);
			for(int i=0; i <5; i++ ){// Spawn Bereich Schwarz
				for( int y= 0; y<5; y++)
				{
					if(random1!=i && random2!=y||random1==i && random2!=y||random1!=i && random2==y){
						isPlaceCorrect=true;
					}
					else
					{
						isPlaceCorrect=false;
						break;
					}
				}
				if (isPlaceCorrect==false){
					break;
				}
			}
			for(int i=12; i <16; i++ )// Spawn Bereich Grau
			{
				for( int y= 12; y<16; y++)
				{
					if(random1!=i && random2!=y||random1==i && random2!=y||random1!=i && random2==y)
					{
						isPlaceCorrect2=true;
					}
					else
					{
						isPlaceCorrect2=false;
						break;
					}
				}
				if (isPlaceCorrect2==false){
					break;
				}
			}
			if(isPlaceCorrect==true&& isPlaceCorrect2==true&&random1!=11&&random2!=4&&random1!=4&&random2!=11)
			{
				Tree tree=new Tree(random1, random2);
				board.getActors().add(tree);
			}
		}
		Castle activeCastle = new Castle(2, 2);// 2 Burgen 
		Castle idleCastle = new Castle(13, 13);
		
		activeCastle.setControllingPlayer(activePlayer); // Burgen werden den Spieler hinzugefügt
		idleCastle.setControllingPlayer(idlePlayer);
		
		Hero activeHero = new Hero(1, 1);// 2 Helden
		Hero idleHero = new Hero(14, 14);
		
		activeHero.setControllingPlayer(activePlayer); //Helden werden dem Spieler hinzugefügt
		idleHero.setControllingPlayer(idlePlayer);
		
		House house1 = new House(4, 11);
		House house2 = new House(11, 4);
		
		Tree treeForPlayer1= new Tree(0,0); // Bäume werden erzeugt 
		Tree treeForPlayer2= new Tree(0,1);
		Tree treeForPlayer3= new Tree(0,2);
		Tree treeForPlayer4= new Tree(1,0);
		Tree treeForPlayer5= new Tree(2,0);
		
		Tree treeForPlayer6= new Tree(15,15);
		Tree treeForPlayer7= new Tree(15,14);
		Tree treeForPlayer8= new Tree(15,13);
		Tree treeForPlayer9= new Tree(14,15);
		Tree treeForPlayer10= new Tree(13,15);
		
		activePlayer.getTroops().add(activeHero); // Einheiten werden in die Liste der Truppen der Spieler eingefügt 
		idlePlayer.getTroops().add(idleHero);
		
		board.getActors().add(activeCastle);// Einheiten werden in die Liste aller Truppen und Gebäuden hinzugefügt
		board.getActors().add(idleCastle);
		board.getActors().add(activeHero);
		board.getActors().add(idleHero);
		board.getActors().add(house1);
		board.getActors().add(house2);
		
		board.getActors().add(treeForPlayer1);
		board.getActors().add(treeForPlayer2);
		board.getActors().add(treeForPlayer3);
		board.getActors().add(treeForPlayer4);
		board.getActors().add(treeForPlayer5);
		
		board.getActors().add(treeForPlayer6);
		board.getActors().add(treeForPlayer7);
		board.getActors().add(treeForPlayer8);
		board.getActors().add(treeForPlayer9);
		board.getActors().add(treeForPlayer10);
		
		
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer);// Spieler wird geupdated
		notifyObjectListeners(LISTENER_BOARD, board);// Spielfeld wird geupdated
	}
	
	public void spawnAfterCapture() { // Erstellt je 2 neue Actors welche dem activen Spieler(schwarz) zugeschrieben(Methode für 2 Modus)
		if(isValidPosition(0, 0)||isValidPosition(0, 1))
		{
			activeRanger1=new Ranger(0,0);
			activeBerserk1=new Berserk(0,1);
		}else{
			activeRanger1=new Ranger(15,14);
			activeBerserk1=new Berserk(15,15);
		}
		
		activeRanger1.setControllingPlayer(activePlayer); 
		activeBerserk1.setControllingPlayer(activePlayer); 
		
		activePlayer.getTroops().add(activeRanger1);
		activePlayer.getTroops().add(activeBerserk1);
		
		board.getActors().add(activeRanger1);
		board.getActors().add(activeBerserk1);
		
	}
	
	public void initBoardforDefenderMod()// 2tes Feld für 2ter Modus
	{
		board = new Board();
		for( int j=0; j<15; j++)
		{
			int random1=(int)Math.round(Math.random()*15);
			int random2=(int)Math.round(Math.random()*15);
			if (random1!=0&&random1!=15&&random2!=0&&random2!=1&&random2!=14&&random2!=15)
			{
				Tree tree=new Tree(random1, random2);
				board.getActors().add(tree);
			}
		}
		Hero activeHero = new Hero(1, 14);
		Hero idleHero = new Hero(14, 1);
			
		Tower tower1=new Tower(12,1);
		Tower tower2=new Tower(14,3);
		Tower tower3=new Tower(13,2);
		Tower tower4=new Tower(9,0);
		Tower tower5=new Tower(10,1);
		Tower tower6=new Tower(11,2);
		Tower tower7=new Tower(12,3);
		Tower tower8=new Tower(13,4);
		Tower tower9=new Tower(14,5);
		Tower tower10=new Tower(15,6);
		Berserk idleBerserk1=new Berserk(13,0);
		Berserk idleBerserk2=new Berserk(15,2);
		Ranger idleRanger1=new Ranger(11,1);
		Ranger idleRanger2=new Ranger(12,2);
		Ranger idleRanger3=new Ranger(13,3);
		Ranger idleRanger4=new Ranger(14,4);
		
		Cavalry activeCavalry1=new Cavalry(0, 13);
		Cavalry activeCavalry2=new Cavalry(1, 13);
		Cavalry activeCavalry3=new Cavalry(0, 12);
		Cavalry activeCavalry4=new Cavalry(1, 12);
		Ranger activeRanger1=new Ranger(2,15);
		Ranger activeRanger2=new Ranger(2,14);
		Ranger activeRanger3=new Ranger(3,15);
		Ranger activeRanger4=new Ranger(3,14);
		Berserk activeBerserk1=new Berserk(2,12);
		Berserk activeBerserk2=new Berserk(3,12);
		Berserk activeBerserk3=new Berserk(2,13);
		Berserk activeBerserk4=new Berserk(3,13);
		Explorer activeExplorer1=new Explorer(2,11);
		Explorer activeExplorer2=new Explorer(4, 13);
		Healer activeHealer=new Healer(4, 11);
		
		House house1=new House(13,8);
		House house2=new House(7,2);
		
		board.getActors().add(tower1);
		board.getActors().add(tower2);
		board.getActors().add(tower3);
		board.getActors().add(tower4);
		board.getActors().add(tower5);
		board.getActors().add(tower6);
		board.getActors().add(tower7);
		board.getActors().add(tower8);
		board.getActors().add(tower9);
		board.getActors().add(tower10);
		board.getActors().add(idleBerserk1);
		board.getActors().add(idleBerserk2);
		board.getActors().add(idleRanger1);
		board.getActors().add(idleRanger2);
		board.getActors().add(idleRanger3);
		board.getActors().add(idleRanger4);
		board.getActors().add(idleHero);
		
		board.getActors().add(activeHero);
		board.getActors().add(activeCavalry1);
		board.getActors().add(activeCavalry2);
		board.getActors().add(activeCavalry3);
		board.getActors().add(activeCavalry4);
		board.getActors().add(activeRanger1);
		board.getActors().add(activeRanger2);
		board.getActors().add(activeRanger3);
		board.getActors().add(activeRanger4);
		board.getActors().add(activeBerserk1);
		board.getActors().add(activeBerserk2);
		board.getActors().add(activeBerserk3);
		board.getActors().add(activeBerserk4);
		board.getActors().add(activeExplorer1);
		board.getActors().add(activeExplorer2);
		board.getActors().add(activeHealer);
		
		board.getActors().add(house1);
		board.getActors().add(house2);
		
		idleHero.setControllingPlayer(idlePlayer);
		tower1.setControllingPlayer(idlePlayer);
		tower2.setControllingPlayer(idlePlayer);
		tower3.setControllingPlayer(idlePlayer);
		tower4.setControllingPlayer(idlePlayer);
		tower5.setControllingPlayer(idlePlayer);
		tower6.setControllingPlayer(idlePlayer);
		tower7.setControllingPlayer(idlePlayer);
		tower8.setControllingPlayer(idlePlayer);
		tower9.setControllingPlayer(idlePlayer);
		tower10.setControllingPlayer(idlePlayer);
		idleBerserk1.setControllingPlayer(idlePlayer);
		idleBerserk2.setControllingPlayer(idlePlayer);
		idleRanger1.setControllingPlayer(idlePlayer);
		idleRanger2.setControllingPlayer(idlePlayer);
		idleRanger3.setControllingPlayer(idlePlayer);
		idleRanger4.setControllingPlayer(idlePlayer);
		
		activeHero.setControllingPlayer(activePlayer);
		activeCavalry1.setControllingPlayer(activePlayer);
		activeCavalry2.setControllingPlayer(activePlayer);
		activeCavalry3.setControllingPlayer(activePlayer);
		activeCavalry4.setControllingPlayer(activePlayer);
		activeRanger1.setControllingPlayer(activePlayer);
		activeRanger2.setControllingPlayer(activePlayer);
		activeRanger3.setControllingPlayer(activePlayer);
		activeRanger4.setControllingPlayer(activePlayer);
		activeBerserk1.setControllingPlayer(activePlayer);
		activeBerserk2.setControllingPlayer(activePlayer);
		activeBerserk3.setControllingPlayer(activePlayer);
		activeBerserk4.setControllingPlayer(activePlayer);
		activeExplorer1.setControllingPlayer(activePlayer);
		activeExplorer2.setControllingPlayer(activePlayer);
		activeHealer.setControllingPlayer(activePlayer);
		
		idlePlayer.getTroops().add(tower1);
		idlePlayer.getTroops().add(tower2);
		idlePlayer.getTroops().add(tower3);
		idlePlayer.getTroops().add(tower4);
		idlePlayer.getTroops().add(tower5);
		idlePlayer.getTroops().add(tower6);
		idlePlayer.getTroops().add(tower7);
		idlePlayer.getTroops().add(tower8);
		idlePlayer.getTroops().add(tower9);
		idlePlayer.getTroops().add(tower10);
		idlePlayer.getTroops().add(idleBerserk1);
		idlePlayer.getTroops().add(idleBerserk2);
		idlePlayer.getTroops().add(idleRanger1);
		idlePlayer.getTroops().add(idleRanger2);
		idlePlayer.getTroops().add(idleRanger3);
		idlePlayer.getTroops().add(idleRanger4);
		idlePlayer.getTroops().add(idleHero);
		
		activePlayer.getTroops().add(activeHero);
		activePlayer.getTroops().add(activeCavalry1); 
		activePlayer.getTroops().add(activeCavalry2); 
		activePlayer.getTroops().add(activeCavalry3); 
		activePlayer.getTroops().add(activeCavalry4); 
		activePlayer.getTroops().add(activeRanger1); 
		activePlayer.getTroops().add(activeRanger2); 
		activePlayer.getTroops().add(activeRanger3); 
		activePlayer.getTroops().add(activeRanger4); 
		activePlayer.getTroops().add(activeBerserk1); 
		activePlayer.getTroops().add(activeBerserk2); 
		activePlayer.getTroops().add(activeBerserk3); 
		activePlayer.getTroops().add(activeBerserk4);
		activePlayer.getTroops().add(activeExplorer1); 
		activePlayer.getTroops().add(activeExplorer2); 
		activePlayer.getTroops().add(activeHealer);
		
		activePlayer.setMoney(0);
		activePlayer.setMoneyPerTurn(0);
		idlePlayer.setMoney(0);
		idlePlayer.setMoneyPerTurn(0);
		
		defenderModActive = true;// Variable für 2 Spielmodus wird true gesetzt
		
		notifyObjectListeners(LISTENER_ACTIVE_PLAYER, activePlayer);// Spieler wird geupdated
		notifyObjectListeners(LISTENER_BOARD, board);// Spielfeld wird geupdated
	}
	
	
	private void notifyObjectListeners(int type, Object o)
	{
		for (ObjectUpdateListener listener : listeners.keySet()) // geht jeden Key durch und überprüft ob der type(value) == type den man mit gibt ist.
		{
			if (listeners.get(listener) == type)	// Wenn true wird dieser geupdated(Methode dafür ausserhalb des Gamecontrollers)
			{
				listener.objectUpdated(o);
			}
		}
	}
	
	public void registerWindowvisible(ObjectUpdateListener listener)
	{
		listeners.put(listener, LISTENER_WINDOW_VISIBLE);
	}
	public void registerActivePlayerListener(ObjectUpdateListener listener) 
	{
		listeners.put(listener,LISTENER_ACTIVE_PLAYER); //Registriert aktiver Spieler
	}
	
	
	// get- und set-Methoden
	public void registerBoardListener(ObjectUpdateListener listener)
	{
		listeners.put(listener,LISTENER_BOARD);
	}
	
	public boolean isActionModeActive()
	{
		return isActionModeActive;
	}

	public void setActionModeActive(boolean isActionModeActive)
	{
		this.isActionModeActive = isActionModeActive;
	}

	public int getActionModeRange()
	{
		return actionModeRange;
	}

	public void setActionModeRange(int actionModeRange)
	{
		this.actionModeRange = actionModeRange;
	}

	public Actor getActionModeActor()
	{
		return actionModeActor;
	}

	public void setActionModeActor(Actor actionModeActor)
	{
		this.actionModeActor = actionModeActor;
	}
	
	public boolean isDefenderModActive() 
	{
		return defenderModActive;
	}

	public void setDefenderModActive(boolean defenderModActive) 
	{
		this.defenderModActive = defenderModActive;
	}

}
