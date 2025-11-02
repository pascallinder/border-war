package borderwar.actions;

import borderwar.actors.Actor;

public abstract class Action // Abstrakte Klasse für alle weitere Actions
{
	private String name; // Name der Action
	public abstract void preExecute(Actor actor); //
	public abstract void execute(Actor actor, int x, int y); //Ausführungs Methode
	
	// get- und set-Methoden
	
	public String getName()
	{
		return name;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
}
