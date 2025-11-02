package borderwar.startui;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;

import java.awt.GridLayout;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;



import javax.swing.*;


public class MenuPanel extends JPanel
{
	private boolean avaible=true;
	private SelectiveMod selecitveMod;
	
	public MenuPanel()
	{
		setLayout(new GridLayout(5,1,100,50));
		// Buttons 
		Button twoPlayerMod=new Button("2 Spielermodus");
		
		Button multiplayerMod=new Button("Multiplayer");
		
		Button singlePlayerMod= new Button("Einzelspieler");
		// Farbe der Buttons
		singlePlayerMod.setBackground(Color.GREEN);
		multiplayerMod.setBackground(Color.GREEN);
		twoPlayerMod.setBackground(Color.GREEN);
		// Schriftart/Schriftdekoration/Grösse
		singlePlayerMod.setFont(new Font("Arial", Font.BOLD, 30));
		multiplayerMod.setFont(new Font("Arial", Font.BOLD, 30));
		twoPlayerMod.setFont(new Font("Arial", Font.BOLD, 30));
		
		// MouseListener für Buttons
		singlePlayerMod.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent e)
			{
				avaible=false;
				handleMouseClick(avaible,0,0);
			}
		});
		multiplayerMod.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent e)
			{
				avaible=false;
				handleMouseClick(avaible,0,0);
			}
		});
		twoPlayerMod.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent e)
			{
				avaible=true;
				int xPos=e.getXOnScreen();// Korrdinaten für Popup
				int yPos=e.getYOnScreen();
				handleMouseClick(avaible,xPos,yPos);
			}
		});
		add(singlePlayerMod);//Buttons werden am JPanel geaddet
		add(twoPlayerMod);
		add(multiplayerMod);
	}
	public void handleMouseClick(boolean avaible,int x, int y)
	{
		if (avaible)
		{
			instance(x,y).setVisible(true);//Popup wird geöffnet
		}else
		{
			JOptionPane infoLabel=new JOptionPane("Meldung");
			infoLabel.showMessageDialog(null,"Nicht Verfügbar");
		}
	}
	public SelectiveMod instance(int x, int y){// Wenn instance schon besteht wird dieser zurück gegeben
		if (selecitveMod==null)
		{
			selecitveMod=new SelectiveMod(x, y);
		}
		return selecitveMod;
	}

}
