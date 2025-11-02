package borderwar.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

import borderwar.ObjectUpdateListener;
import borderwar.Player;
import borderwar.actors.*;
import borderwar.controllers.GameController;

public class MoneyInfoPanel extends JPanel
{
	//variabeln werden deklariert
	private JTextField moneyInfoLabel;
	private JTextField troopsInfoLabel;
	private JTextField buildingInfoLabel;
	
	private Healer healer=new Healer(0,0);
	private Ranger ranger=new Ranger(0,0);
	private Berserk berserk=new Berserk(0,0);
	private Worker worker=new Worker(0,0);
	private Explorer explorer=new Explorer(0,0);
	private Cavalry cavalry=new Cavalry(0,0);
	private Tower tower=new Tower(0,0);
	private Stable stable= new Stable(0,0);
	private Church church=new Church(0,0);
	private CastleHouse castlehouse= new CastleHouse(0,0);
	
	private Player activePlayer;
	
	public MoneyInfoPanel() 
	{
		setLayout(new GridLayout(4, 1));
		moneyInfoLabel = new JTextField();
		moneyInfoLabel.setEditable(false);// Kann nicht verändert werden
		
		GameController.instance().registerActivePlayerListener(new ObjectUpdateListener() //erstellt einen neuen Update Listener
		{
			@Override
			public void objectUpdated(Object o) 
			{
				activePlayer = (Player) o; //updated den aktuellen Spieler 
				updateMoneyInfo();
			}
		});
		add(moneyInfoLabel); // fügt das Geld für Truppen dem JPanel an
		
		troopsInfoLabel = new JTextField();
		troopsInfoLabel.setEditable(false);
		troopsInfoLabel.setText("Truppenkosten: "+"||| "+berserk.getName()+" = "+berserk.getCost()+" ||| "
				+ranger.getName()+" = "+ranger.getCost()+ " ||| "
				+worker.getName()+" = "+worker.getCost()+ " ||| "
				+cavalry.getName()+" = "+cavalry.getCost()+" ||| "
				+explorer.getName()+" = "+explorer.getCost()+" ||| "
				+healer.getName()+" = "+healer.getCost());
		troopsInfoLabel.setFont(new Font("Arial",Font.PLAIN,15));
		add(troopsInfoLabel);
		
		buildingInfoLabel = new JTextField();// fügt das Geld für Gebäude dem JPanel an
		buildingInfoLabel.setEditable(false);
		buildingInfoLabel.setText("Gebäudekosten: "
				+tower.getName()+" = "+tower.getCost()+ " ||| "
				+stable.getName()+ " = "+stable.getCost()+ " ||| "
				+castlehouse.getName()+ " = "+ castlehouse.getCost()+" ||| "
				+church.getName()+" = "+church.getCost());
		buildingInfoLabel.setFont(new Font("Arial",Font.PLAIN,15));
		add(buildingInfoLabel);
		
		JButton backToMenu=new JButton("Zurück zum Menü");// Button um zurück zum Menü zu kommen
		backToMenu.setBackground(Color.WHITE);
		backToMenu.addMouseListener(new MouseAdapter() {
			@Override
			
			public void mouseClicked(MouseEvent e){
				GameController.instance().visibleactive();// setzt die visible auf false und öffnet das Menü
			}
		});
		add(backToMenu);
	}

	public void setActivePlayer(Player player) //aktiver Spieler setzten 
	{
		activePlayer = player;
		updateMoneyInfo();
	}

	
	private void updateMoneyInfo()
	{
		String labelText = "Geld :" + getPlayerMoney() + // Gibt das Geld, das Geld pro Runde und die Truppenanzahl zurück
				   " Geld pro Runde:" + getPlayerMoneyPerTurn()+
				   "  Truppen:"+playerTroops()+"/25";
		moneyInfoLabel.setFont(new Font("Arial", Font.BOLD, 15));
		moneyInfoLabel.setText(labelText);
	}
	
	private String playerTroops()
	{
		int zaehlerForeachActor=0;
		for(Actor actor:activePlayer.getTroops())
		{
			zaehlerForeachActor+=1;// Truppen Zähler
		}
		String zaehler=String.valueOf(zaehlerForeachActor);
		return zaehler;
	}
	private String getPlayerMoney() // Gibt das Geld des Spieler zürück wenn es nicht null ist, sonst gibt nichts("") zurück
	{
		return activePlayer == null ? "" : String.valueOf(activePlayer.getMoney());
	}
	
	private String getPlayerMoneyPerTurn() // Gibt das Geld pro Runde des Spieler zurück wenn es nicht null ist, sonst gibt nichts("") zurück
	{
		return activePlayer == null ? "" : String.valueOf(activePlayer.getMoneyPerTurn());
	}
}
