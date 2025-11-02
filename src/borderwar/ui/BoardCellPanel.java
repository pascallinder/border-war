package borderwar.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;

import borderwar.actions.Action;
import borderwar.actors.Actor;
import borderwar.controllers.GameController;
import borderwar.controllers.ResourceController;

public class BoardCellPanel extends JPanel
{
	// Variableln werden deklariert
	private int positionX;
	private int positionY;
	private Actor currentActor;
	private boolean isActionModeTarget;
	private JPopupMenu infoActorPop;
	private int posX;
	private int posY;
	private JTextField actorName;
	private JTextField actorHealth;
	private JTextField actorStrength;
//	private JPopupMenu infoActorPop;
	
	
	public BoardCellPanel(int positionX, int positionY)// x und y für Korrdinaten ( wird in BoarderPanel aufgerufen)
	{
		this.positionX = positionX;
		this.positionY = positionY;
		addMouseListener(new MouseAdapter() // MouseAdapter für nur eine einzelne Mouse-Methode
		{			
			@Override
			public void mouseClicked(MouseEvent e)
			{
				handleMouseClick(e);
			}
			@Override
			public void mouseEntered(MouseEvent k)
			{
				handleMouseEntered(k);
			}
			public void mouseExited(MouseEvent q){
				handleMouseExited();
			}
		});
	}
	@Override
	public void paint(Graphics g)
	{
		BufferedImage groundImg = ResourceController.instance().loadImage("ground.jpg"); // ruft den Ressourcecontroller auf und gibt ein ImageFile 
		g.drawImage(groundImg, 0, 0, null);
		if (currentActor != null) // Wenn die Variable currentActor nicht null ist , gibt er den Pfad zum Bild der Einheit an  und erzeugt ein neues Bild, dass dann angezeigt wird
		{
			BufferedImage actorImg = ResourceController.instance().loadImage(currentActor.buildFullResourceName()); 
			g.drawImage(actorImg, 0, 0, null);
			if(isActionModeTarget==false)
			{
				if (currentActor.getAttackNumerator()>0&&currentActor.getName()!="Burg"&&currentActor.getName()!="Burghaus"
					&&currentActor.getName()!="Haus"&&currentActor.getName()!="Pferdestall"&&currentActor.getName()!="Kirche")
				{
					g.setColor(new Color(255,0,0, 100));
					g.fillRect(0, 0, 50, 50);
				}
			}
		}
		
		if (isActionModeTarget) // Wenn man eine Einheit ausgewählt hat wird dieser Wert true, in diesem Fall zeichnet es ein(mehrere) rotes Rechteck, das ein bisschen transparent ist
		{
			g.setColor(new Color(255,0,0, 100));
			g.fillRect(0, 0, 50, 50);
		}
	}
	
	private void handleMouseClick(MouseEvent e)
	{
		if (GameController.instance().isActionModeActive()) // Wenn die Methode true zurück gibt wird die Einheit dort gesetzt
		{
			GameController.instance().finishActionMode(positionX, positionY);
		}
		else if (currentActor != null && 
				GameController.instance().belongsToActivePlayer(currentActor)) // wenn die Einheit nicht null ist und der, der sie kontrolliert der aktive Spieler ist
		{
			posX = e.getXOnScreen();										// X und y von dem den man angeklickt hat werden zurückgegeben
			posY = e.getYOnScreen();
			ArrayList<JButton> buttons = new ArrayList<>();					// Liste für Buttons werden erstellt
			
			for (Action action : currentActor.getActions())
			{
				final Action act = action;										// für jede Action die die Einheit besitzt wird ein Button mit dem Namen der Action angelegt
				
				JButton actionButton = new JButton(action.getName());
				actionButton.addMouseListener(new MouseAdapter() // MouseAdapter für eine einzige Mouse-Methode
				{
					@Override
					public void mouseClicked(MouseEvent e)
					{
						act.preExecute(currentActor); // preExecute der Action wird ausgeführt
					}
				});
				
				buttons.add(actionButton); // buttons werden in die Liste eingeführt
			}
			
			if (buttons.size() > 0)
			{
				PopupManager.instance().showPopup(posX, posY, buttons); // Liste wird am Popupmanager weiter gegeben mit x und y position des Mausklickes
			}
		}
	}
	private void handleMouseEntered(MouseEvent k)// Wenn die Maus über ein Actor geht der kein Baum usw. ist kommt ein Popup mit Einheitname, dessen aktuellen Leben und Stärke
	{
		int xPos=k.getXOnScreen();
		int yPos=k.getYOnScreen();
		if (currentActor!=null&& currentActor.getName()!="Haus" && currentActor.getName()!="Burg" && currentActor.getName()!="Tree")
		{
			popForInfos(xPos,yPos);
		}
	}
	
	public void popForInfos(int x ,int y){
		infoActorPop=new JPopupMenu();// neues PopupMenü wird erstellt
		actorName=new JTextField("Einheit: "+currentActor.getName());
		actorHealth=new JTextField("Leben: "+currentActor.getHealth());
		actorStrength=new JTextField("Stärke: "+currentActor.getStrength());
		actorHealth.setFont(new Font("Arial", Font.BOLD, 12));
		actorStrength.setFont(new Font("Arial", Font.BOLD, 12));
		actorName.setFont(new Font("Arial", Font.BOLD, 12));
		infoActorPop.add(actorName);
		infoActorPop.add(actorHealth);
		infoActorPop.add(actorStrength);
		infoActorPop.setLocation(x, y);//Location von Mouseclick
		infoActorPop.setVisible(true);
	}
	
	private void handleMouseExited(){
		if (infoActorPop!=null)
		{
			infoActorPop.setVisible(false);
		}
	}
	//get und set-Methoden
	public void setCurrenActor(Actor currentActor)
	{
		this.currentActor = currentActor;
	}
	
	public Actor getCurrentActor()
	{
		return currentActor;
	}

	public boolean isActionModeTarget()
	{
		return isActionModeTarget;
	}

	public void setIsActionModeTarget(boolean isActionModeTarget)
	{
		this.isActionModeTarget = isActionModeTarget;
	}
}
