package borderwar.ui;

import javax.swing.JOptionPane;

public class PlayerNameDialog
{
	int playerIndex;
	
	public PlayerNameDialog(int playerIndex)
	{
		this.playerIndex = playerIndex; //welcher Spieler(1,2)
	}
	
	public String RequestName() //Abfrage des name, wird returned
	{
		return JOptionPane.showInputDialog(null, "Spieler " + playerIndex + " gib deinen Namen ein", "Eingabe");
	}
}
