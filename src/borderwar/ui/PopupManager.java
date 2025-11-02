package borderwar.ui;

import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JPopupMenu;

import borderwar.ObjectUpdateListener;
import borderwar.controllers.GameController;

public class PopupManager
{//variable wird deklariert
	private static PopupManager instance;
	JPopupMenu menu;
	
	public static PopupManager instance()//erstellt eine neue Instance wenn nicht schon eine vorhanden ist
	{
		if (instance == null)
		{
			instance = new PopupManager();
		}
		
		return instance;
	}
	
	
	public void showPopup(int posX, int posY, ArrayList<JButton> buttons)
	{
		if (menu != null) // Wenn Popup besteht soll es nicht angezeigt werden
		{
			menu.setVisible(false);
		}
		
		menu = new JPopupMenu();// neues Popup wird erstellt		
		menu.setLocation(posX, posY);// Location bei Mousklick
		menu.setLayout(new GridLayout(buttons.size() + 1, 1)); // +1 wegen dem Button = Abbrechen
		
		for (JButton btn : buttons)// jeder button wird einem MouseListener hinzugefügt
		{
			btn.addMouseListener(new MouseAdapter() // Mouse Adapter für eine einzige Mouse-Methode
			{
				@Override
				public void mouseClicked(MouseEvent e)
				{
					handleMenuCancel(e); 
				}
			});
			
			menu.add(btn);// Button wird dem Popupmenü hinzugefügt
		}
		
		JButton cancelButton = new JButton("Abbrechen");
		cancelButton.addMouseListener(new MouseAdapter()//neuer Mouse Addapter für nur eine Mouse-Methode
		{
			@Override
			public void mouseClicked(MouseEvent e)
			{
				handleMenuCancel(e); 
			}
		});
		
		menu.add(cancelButton); // fügt abbrech button hinzu
		menu.setVisible(true);// setzt es visible
		GameController.instance().registerPopup(new ObjectUpdateListener()
		{
			@Override
			public void objectUpdated(Object o)// Wird der Update funktion mitgegeben 
			{
				if(menu!=null)
				{
					menu.setVisible(false);
				}
			}
		});
	}
	
	private void handleMenuCancel(MouseEvent e)// Wenn Button betätigt wird das Popup geschlossen und das Popup erhält den Wert null 
	{
		menu.setVisible(false);		
		menu = null;
	}
}
