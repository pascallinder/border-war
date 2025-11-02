package borderwar.startui;

import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import javax.swing.JFrame;
import javax.swing.JPanel;


import borderwar.Config;
import borderwar.ObjectUpdateListener;
import borderwar.controllers.GameController;


public class WindowMenu extends JFrame{// Startmenü
	private boolean visible;
	public void paint(Graphics g){
		super.paint(g);
        BufferedImage img = null;
		try {
			img = ImageIO.read(new File(Config.IMAGE_PATH + "menu2.jpg"));// Bild von Menü wird versucht geladen zu werden
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();//Fehler Meldung wird ausgegeben
		}
		g.drawImage(img, 0 ,0, null);// Bild wird gezeichnet
	}
	public WindowMenu(){
		super("Borderwar");
		
		// Layout, grösse und nicht vergrösser-/verkleinerbar
		setLayout(new BorderLayout(300,300));// Boarder Layout wird definiert
		setSize(1000,1000);// Grösse des Spielfeldes wird gesetzt
		setResizable(false);// Grösse kann nicht verändert werden
		JPanel empty1=new JPanel();// leere Elemente
		JPanel empty2=new JPanel();
		JPanel empty3=new JPanel();
		add(empty3, BorderLayout.NORTH);
		add(empty1, BorderLayout.EAST);
		add(empty2, BorderLayout.WEST);
		add(new MenuPanel(), BorderLayout.CENTER);// Menu mit Buttons wird geladen
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		revalidate();
		setVisible(true);// setzt das Fenster sichtbar
		GameController.instance().registerMenu(new ObjectUpdateListener() //erstellt einen neuen Update Listener
		{
			@Override
			public void objectUpdated(Object o) 
			{
				visible = (boolean) o; //updated die Visible
				setVisible(visible);
			}
		});
}
}
