package borderwar.ui;

import javax.swing.*;

import borderwar.Board;
import borderwar.ObjectUpdateListener;
import borderwar.actors.Actor;
import borderwar.controllers.GameController;

import java.awt.*;

public class BoardPanel extends JPanel
{	// Variabeln werden deklariert
	private Board board; 
	private int size = 16;  // grösse des Feldes wird definiert
	
	private BoardCellPanel[][] cells;

	public BoardPanel()// Konstruktor
	{
		cells = new BoardCellPanel[size][size]; // 16*16 Array für BoardCellPanel

		setLayout(new GridLayout(size, size)); // GridLayout 16*16
		for (int y = 0; y < size; y++)
		{
			for (int x = 0; x < size; x++)
			{
				BoardCellPanel cell = new BoardCellPanel(x, y);// erstellt einen neuen BoardCellPanel mit Bild 
				cells[y][x] = cell;
				add(cell); // das erstellte Panel mit Bild wird diesem Panel hinzugefügt
			}
		}
		
		setBackground(Color.GREEN); // Background wird Grün
		
		GameController.instance().registerBoardListener(new ObjectUpdateListener()
		{
			@Override
			public void objectUpdated(Object o)// Wird der Update funktion mitgegeben 
			{
				board = (Board)o;
				updateBoard();
			}
		});
	}

	private void updateBoard() //Methode zum Updaten
	{
		for (int y = 0; y < size; y++)
		{
			for (int x = 0; x < size; x++)
			{
				cells[y][x].setCurrenActor(null);// Werte für BoardCellPanel werden gesetzt
				cells[y][x].setIsActionModeTarget(false);
				
				if (GameController.instance().checkIsInActionModeRange(x, y)) 
				{
					cells[y][x].setIsActionModeTarget(true); // setzt den Wert auf true wenn er in der Range ist
				}
			}
		}
		
		for (Actor actor : board.getActors()) //  für jeden actor in der Actor Liste gibt er den x und y an den Array und gibt den actor mit
		{
			int x = actor.getPositionX(); 
			int y = actor.getPositionY();
			
			cells[y][x].setCurrenActor(actor);
		}
		
		repaint(); // Feld wird neu geladen/gezeichnet
	}
	
	// get-Methode
	public Board getBoard()
	{
		return board; 
	}

}
