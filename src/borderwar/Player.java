package borderwar;

import java.util.ArrayList;

import javax.swing.*;

import borderwar.actors.Actor;
import borderwar.actors.Berserk;
import borderwar.actors.Ranger;

public class Player
{
	private int money; // Variabeln werden deklariert
	private int moneyPerTurn;
	private String name;
	private int turnCount;
	private Team team;
	
	private ArrayList<Actor> troops = new ArrayList<>(); // neue Truppen Liste mit allen Einheiten die ihm gehören
	
	public Player(String name, Team team) // Konstruktor
	{
		this.name = name; 
		this.team = team; // Team Schwarz/Grau
		money = 130; // Geld für Einheiten
		moneyPerTurn = 20;// Geld das man pro neue Runde bekommt
		turnCount=1; // Rundenzähler
	}
	
	// get- und set-Methoden
	public int getMoney()
	{
		return money;
	}
	
	public void setMoney(int money)
	{
		this.money = money;
	}
	
	
	public void setMoneyPerTurn(int moneyPerTurn)
	{
		this.moneyPerTurn = moneyPerTurn;
	}
	
	
	public int getMoneyPerTurn()
	{
		return moneyPerTurn;
	}
	
	public String getName()
	{
		return name;
	}
	
	public ArrayList<Actor> getTroops()
	{
		return troops;
	}
	
	public int getTurnCount()
	{
		return turnCount;
	}
	
	public void incrementTurnCount()
	{
		turnCount += 1;
	}
	public void moneyup(){
		setMoney(getMoney()+getMoneyPerTurn());
	}
	
	public Team getTeam()
	{
		return team;
	}
}