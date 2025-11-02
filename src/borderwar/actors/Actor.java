package borderwar.actors;

import java.util.ArrayList;

import borderwar.Player;
import borderwar.Team;
import borderwar.actions.Action;

public abstract class Actor //Abstrakte Klasse für jede Eiheit usw.
{
	//Variabeln werden deklariert
	private int positionX;
	private int positionY;
	private int strength;
	private int health;
	private int cost;
	private int costPerRound;
	private String name;
	private String resourceName;// 	Bildnamen
	private Player controllingPlayer;
	private int moveRange;
	private int spawnRange;
	private int attackRange;
	private int moveNumerator;
	private int attackNumerator;
	private int maxLife;
	
	private ArrayList<Action> actions = new ArrayList<>();// Liste mit den Actions 
	
	public Actor(int positionX, int positionY)//Konstruktor
	{
		// Variableln werden definiert
		this.positionX = positionX;
		this.positionY = positionY;
	}
	
	// get- und set-Methode
	public String buildFullResourceName()
	{
		return String.format(resourceName, getTeam().toString()); // %s wird mit der Farbe des Teams ersetzt
	}
	
	public int getMoveRange()
	{
		return moveRange;
	}
	
	public void setMoveRange(int moveRange)
	{
		this.moveRange = moveRange;
	}
	
	public int getPositionX()
	{
		return positionX;
	}

	public void setPositionX(int positionX)
	{
		this.positionX = positionX;
	}

	public int getPositionY()
	{
		return positionY;
	}

	public void setPositionY(int positionY)
	{
		this.positionY = positionY;
	}

	public int getStrength()
	{
		return strength;
	}

	public void setStrength(int strength)
	{
		this.strength = strength;
	}

	public int getHealth()
	{
		return health;
	}

	public void setHealth(int health)
	{
		this.health = health;
	}
	
	public int getCost()
	{
		return cost;
	}

	public void setCost(int cost)
	{
		this.cost = cost;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getResourceName()
	{
		return resourceName;
	}

	public void setResourceName(String resourceName)
	{
		this.resourceName = resourceName;
	}

	public ArrayList<Action> getActions()
	{
		return actions;
	}

	public void setActions(ArrayList<Action> actions)
	{
		this.actions = actions;
	}
	
	public Player getControllingPlayer()
	{
		return controllingPlayer;
	}
	
	public void setControllingPlayer(Player controllingPlayer)
	{
		this.controllingPlayer = controllingPlayer;
	}
	
	public Team getTeam()
	{
		return controllingPlayer == null ? Team.White : controllingPlayer.getTeam(); // Wenn der Spieler noch nicht gesetzt wird Weiss zurück gegeben sonst die Farbe des Teams des Spielers 
	}

	public int getSpawnRange()
	{
		return spawnRange;
	}

	public void setSpawnRange(int spawnRange)
	{
		this.spawnRange = spawnRange;
	}

	public int getAttackRange() {
		return attackRange;
	}

	public void setAttackRange(int attackRange) {
		this.attackRange = attackRange;
	}
	public int getCostPerRound() {
		return costPerRound;
	}

	public void setCostPerRound(int costPerRound) {
		this.costPerRound = costPerRound;
	}

	public int getAttackNumerator() {
		return attackNumerator;
	}

	public void setAttackNumerator(int attackNumerator) {
		this.attackNumerator = attackNumerator;
	}

	public int getMoveNumerator() {
		return moveNumerator;
	}

	public void setMoveNumerator(int moveNumerator) {
		this.moveNumerator = moveNumerator;
	}

	public int getMaxLife() {
		return maxLife;
	}

	public void setMaxLife(int maxLife) {
		this.maxLife = maxLife;
	}
}
