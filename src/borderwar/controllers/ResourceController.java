package borderwar.controllers;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import javax.imageio.ImageIO;

import borderwar.Config;

public class ResourceController
{
	private ResourceController() {};// Konstruktor
	
	private static ResourceController instance; // ResourceController Variable wird deklariert
	
	private HashMap<String, BufferedImage> imageBuffers = new HashMap<>(); // Map  für Bilder wird erstellt
	
	public static ResourceController instance() // Wenn es noch keine solche Instance gibt wird sie neu erstellt sonst wird die bisherige zurück gegeben
	{
		if (instance == null)
		{
			instance = new ResourceController();
		}
		
		return instance;
	}
	
	public BufferedImage loadImage(String name) 
	{
		if (imageBuffers.containsKey(name))// Wenn der Name der Datei schon in der Map enthalten ist wird das File zum Namen Returnt 
		{
			return imageBuffers.get(name);
		}
		
		BufferedImage img = null; // Wenn nicht wird der Wert auf null gesetzt
		try
		{
			img = ImageIO.read(new File(Config.IMAGE_PATH + name)); // es probiert dem img eine neues File mitzugeben
		}
		catch (IOException e)// Wenn es zu einem Error kommt wird dieser Fehler angezeigt
		{
			System.out.println("An error occured while loading the image: " + name);
			System.out.println(e.toString());
		}
		
		if (img != null)// Wenn das img nicht mehr null ist wird das File mit dem Namen der Map hinzugefügt
		{
			imageBuffers.put(name, img);
		}
		
		return img; // img wird returnt
	}
}
