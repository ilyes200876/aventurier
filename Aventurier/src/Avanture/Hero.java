package Avanture;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Hero {
	private int x;
	private int y;
	private char[][] chart;
	
	public Hero(final char[][] chart) {
		this.chart = chart;
	}
	
	// Utilisation d'une méthode statique qui me permettra de transformer mon fichier chart.txt en un tableau 2D.
	public static char[][] transformFileToTable(File file) {
		List<String> lines= new ArrayList<>();
	
		// Lire le fichier chart.txt en utilisant le BufferedReader.
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))){
			String line;
			// Tant qu'une ligne n'est pas vide, il va la lire.
			while((line = reader.readLine()) != null) {
				lines.add(line);
			}
		} catch (FileNotFoundException e) {
			System.out.println("Le fichier est introuvable");
			e.printStackTrace();
		} catch (IOException e1) {
			System.out.println("Erreur lors de la lecture du fichier");
			e1.printStackTrace();
		}
		
		// Détermination du nombre de colonnes et de lignes.
		int row = lines.size();
		int col = lines.get(0).length();
		
		char[][] myChart= new char [row][col];
		
		// Ajout des caractères dans mon tableau.
		for(int i=0; i<row; i++) {
			String line = lines.get(i);
			for(int j=0;j<col;j++) {
				myChart[i][j] = line.charAt(j);
			}
		}
		
		return myChart;
	}
	
	
	
	
	public void heroMovement(File movementFile){
		
		// Utilisation du BufferReader pour lire le fichier movement.txt.
		try (BufferedReader reader= new BufferedReader(new InputStreamReader(new FileInputStream(movementFile), StandardCharsets.UTF_8))){
			
			// Lecture de la première ligne.
			String line = reader.readLine();
			
			// Si la ligne n'est pas nulle, on transforme la ligne en un tableau à 2 cases de caractères, puis en transforme chaque caractère en entier.
			if(line != null) {
				String[] chars = line.split(",");
				x = Integer.parseInt(chars[0].trim());
				y = Integer.parseInt(chars[1].trim());
				System.out.println("La position initiale du personnage est (" + x + "," + y + ")");
				
			}else {
				System.out.println("Le fichier movement.txt est vide");
			}
			
			
			// Utilisation de la méthode move() à chaque fois que ma variable isMoveValide est true.
			boolean isMoveValide = true;
			String reading = reader.readLine();
			if(reading != null) {
				for (char direction: reading.toCharArray()) {
					isMoveValide = move(direction);
					
				}
				
				// Affichage de l'emplacement final de l'héros.
				if(isMoveValide) {
					System.out.println("Le personnage doit se trouver en (" + x + "," + y + ")");
				}else{
					System.out.println("Le déplacement n'est pas valide");
				}
				
			}
		
		} catch (IOException e1) {
			System.out.println("Erreur lors de la lecture du movement.txt");
			e1.printStackTrace();
		}		
	}
	

	
	// Création d'une méthode move qui s'occupe du déplacement de l'héros.
	public boolean move(char direction) {
		int x1 = x, y1 = y;
		switch(direction) {
		case 'N': y1 = y - 1;
		   		break;
		case 'S': y1 = y + 1;
				break;
		case 'E': x1 = x + 1;
				break;
		case 'O': x1 = x - 1;
				break;
		default: return false;
		   		
		}
		
		// Si la méthode isValid est true, les x et y reçoivent les nouvelles valeurs et on renvoie true.
		if(isValid(x1,y1)) {
			x = x1;
			y = y1;
			return true;
		}
		return false;		
	}
	
	
	
	// Cette méthode vérifie que mon héros ne dépasse ni les bordure de ma carte ni les obstacles.
	public boolean isValid(int x, int y) {
		if(x < 0 || y< 0 || y >= chart.length || x >= chart[0].length) {
			return false;
		}
		
		if(chart[y][x] == '#') {
			return false;
		}
		return true;
	}
}


















