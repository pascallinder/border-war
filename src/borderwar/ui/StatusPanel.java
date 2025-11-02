package borderwar.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;


import javax.swing.JPanel;

/*
 * statusbar unten mit einem borderLayout das
 * noch andere Layouts beinhaltet
 */
public class StatusPanel extends JPanel 
{
	public StatusPanel()// Konstruktor
	{
		initialize();
	}
	
	void initialize()// setzt die höhe auf 126 gibt ein Border Layout und setzt das MoneyInfoPanel zentriert
	{
		setPreferredSize(new Dimension(100, 126));
		setLayout(new BorderLayout());
		add(new MoneyInfoPanel(), BorderLayout.CENTER);
	}
}
