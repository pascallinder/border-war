package borderwar.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

import borderwar.ObjectUpdateListener;
import borderwar.Player;
import borderwar.actors.Actor;
import borderwar.controllers.GameController;

/*
 * Truppenanzeige, Zug, Wer ist
 * an der Reihe, auf der
 * Rechtenseite
 */
public class GameOverviewPanel extends JPanel
{
	
	private JTextField moveCountLabel;
	private JTextField playerNameLabel;
	private ArrayList<JTextField> actorInfoLabels = new ArrayList<>();
	
	private Player activePlayer;
	
	public GameOverviewPanel()
	{
		setPreferredSize(new Dimension(235, 200)); //JPanel mit einer breite von 32 einem GridLayout von 32*1 
		setLayout(new GridLayout(32, 1));
		
		moveCountLabel = new JTextField(); //nicht veränderbares Textfeld wird erstellt
		moveCountLabel.setFont(new Font("Arial", Font.BOLD, 18));
		moveCountLabel.setPreferredSize(new Dimension(50, 50));
		moveCountLabel.setBackground(Color.white);
		moveCountLabel.setEditable(false);
				
		JButton nextButton = new JButton("Zug beenden");// JButten wird erstellt
		nextButton.setBackground(Color.white);
		nextButton.addMouseListener(new MouseAdapter() // MouseAdapter wird hinzugefügt, damit man nur eine Mouse-Methode hat
		{
			@Override
			public void mouseClicked(MouseEvent e) 
			{
				GameController.instance().nextTurn(); // Bei Klick wird die Methode nextTurn aufgerufen
			}
		});
				
		JTextField troopsLabel = new JTextField("Truppen");	//nicht veränderbares Textfeld wird erstellt	
		troopsLabel.setFont(new Font("Arial", Font.BOLD, 18));
		troopsLabel.setEditable(false);
				
		playerNameLabel = new JTextField(); //nicht veränderbares Textfeld wird erstellt
		playerNameLabel.setForeground(Color.WHITE);
		playerNameLabel.setEditable(false);

		add(moveCountLabel);
		add(playerNameLabel);
		add(nextButton);
		add(troopsLabel);
		
		GameController.instance().registerActivePlayerListener(new ObjectUpdateListener()
		{
			@Override
			public void objectUpdated(Object o) // wird dem UpdateListener hinzugefügt 
			{
				activePlayer = (Player)o;
				updateActorInfo();
				updateMoveCout();
				updatePlayerName();
				revalidate();
				repaint();
			}
		});
			
	}
	
	
	
	private void updatePlayerName()
	{
		playerNameLabel.setText("Spieler " + getPlayerName()); // gibt den aktiven Spielername aus
		String farbe=activePlayer.getTeam().toString();
		if (farbe=="Black"){
			playerNameLabel.setBackground(new Color(0,0,0));
		}else{
			playerNameLabel.setBackground(new Color(122,122,122));
		}
	}
	
	private void updateMoveCout()
	{
		moveCountLabel.setText("Zug: " + getPlayeTurnCount());// gibt den aktuellen Zug des Spielers aus
	}
	private void updateActorInfo()
	{
		for (JTextField label : actorInfoLabels) //entfert zuerst jedes Label das vorher erstellt wurde
		{
			remove(label);
		}		
		for (Actor actor : getPlayerTroops()) // erstellt dann für alle Truppen in der Liste ein neues Textfeld
		{
			String labelText = actor.getName() + ", Leben:" + 
							   actor.getHealth() + ", " + "Stärke: " + 
							   actor.getStrength();
					
			JTextField actorInfoLabel = new JTextField(labelText);
			actorInfoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
			actorInfoLabel.setEditable(false);
			add(actorInfoLabel);
			actorInfoLabels.add(actorInfoLabel);
		}
	}
	//get und set-Methoden
	private String getPlayerName()
	{
		return activePlayer == null ? "" : activePlayer.getName();
	}
	
	private String getPlayeTurnCount()
	{
		return activePlayer == null ? "" : String.valueOf(activePlayer.getTurnCount());
	}
	
	private ArrayList<Actor> getPlayerTroops()
	{
		return activePlayer == null ? new ArrayList<Actor>() : activePlayer.getTroops(); // wenn der Aktive Spieler besteht wird seine Truppenliste zurück gegeben
	}
}
