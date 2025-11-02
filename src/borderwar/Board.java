package borderwar;

import java.util.ArrayList;

import borderwar.actors.Actor;

public class Board
{
	private ArrayList<Actor> actors = new ArrayList<>(); // Liste mit allen Eineheiten
	
	public ArrayList<Actor> getActors()
	{
		return actors; // gibt Liste aller Einheiten zurück
	}
}
