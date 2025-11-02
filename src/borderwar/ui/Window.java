package borderwar.ui;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import borderwar.ObjectUpdateListener;
import borderwar.controllers.GameController;

public class Window extends JFrame
{
	public Window()
	{

		// Name des Fensters 
		super("Borderwar");
		// Layout, grösse und nicht vergrösser-/verkleinerbar
		setLayout(new BorderLayout());
		setSize(1100,1000);
		setResizable(false);
		
		//erstellt ein neues Statuspanel(Geld) unten, rechs ein Gameoverviewpanel(Zug,Name, Truppen) und ein Boardpanel(Spielfeld)
		add(new StatusPanel(), BorderLayout.SOUTH);
		add(new GameOverviewPanel(), BorderLayout.EAST);		
		add(new BoardPanel(), BorderLayout.CENTER);
		revalidate();
		setDefaultCloseOperation(EXIT_ON_CLOSE);//Beendet den JavaProzess
		
		setVisible(true);// setzt das Fenster sichtbar
		GameController.instance().registerWindowvisible(new ObjectUpdateListener() {
			
			@Override
			public void objectUpdated(Object o) {
				setVisible(false);
				
			}
		});
	}
}
