package borderwar.startui;




import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import borderwar.controllers.GameController;
import borderwar.ui.PlayerNameDialog;
import borderwar.ui.Window;

public class SelectiveMod extends JFrame {
	private Button classic;
	private Button defenderMod;
	private Button cancel;
	private boolean startClassic;
	private boolean startDefenderMod;
	public SelectiveMod(int x, int y){
		

		JPanel modPanel=new JPanel();
		modPanel.setBackground(new Color(0,200,0));
		classic= new Button("Classic");// neue Buttons werden erstellt
		defenderMod=new Button("Verteidigungsmodus");
		cancel=new Button("Abbrechen");
		
		cancel.setBackground(Color.GREEN);
		defenderMod.setBackground(Color.GREEN);
		classic.setBackground(Color.GREEN);
		
		cancel.setFont(new Font("Arial", Font.BOLD, 30));
		defenderMod.setFont(new Font("Arial", Font.BOLD, 30));
		classic.setFont(new Font("Arial", Font.BOLD, 30));
		
		classic.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				startClassic=true;
				handleMouseclicked();
			}
		});
		defenderMod.addMouseListener(new MouseAdapter()// MouseListeners für verschiedene Mods
		{
			public void mouseClicked(MouseEvent e)
			{
				startDefenderMod=true;
				handleMouseclicked();
			}
		});
		
		cancel.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				handleMouseclicked();
			}
		});
		
		modPanel.add(classic);// Buttons werden dem Panel geadded
		modPanel.add(defenderMod);
		modPanel.add(cancel);
		modPanel.setLayout(new GridLayout(3,1,50,50));
		add(modPanel);// Panel wird dem JFrame geadded
		
		setSize(500,500);
		setResizable(false);
		setLocation(250, 250);
		setVisible(true);
	}
	private void handleMouseclicked()
	{
		
		setVisible(false);
		if (startClassic)
		{
			Window window=new Window();
			GameController.instance().visibleinactive();
			String playerName1 = new PlayerNameDialog(1).RequestName(); // Namens Abfrage der 2Spieler
			String playerName2 = new PlayerNameDialog(2).RequestName();
		
		
			GameController.instance().initPlayers(playerName1, playerName2); //Namen werden dem GameController mit gegeben
			GameController.instance().initBoard();// Spielfeld wird erstellt
		}
		else if(startDefenderMod)
		{
			Window window=new Window();
			GameController.instance().visibleinactive();
			String playerName1 = new PlayerNameDialog(1).RequestName(); // Namens Abfrage der 2Spieler
			String playerName2 = new PlayerNameDialog(2).RequestName();
		
		
			GameController.instance().initPlayers(playerName1, playerName2); //Namen werden dem GameController mit gegeben
			GameController.instance().initBoardforDefenderMod();// Spielfeld für den DefenderMod wird erstellt
		}
	}
}
