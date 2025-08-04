package Avanture;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class Main {

	public static void main(String[] args) {
		
		
		// Instanciation des nouveaux fichiers avec leurs paths.
		File chart = new File("C://Users/ilyes/eclipse-workspace/Aventurier/src/Avanture/chart.txt");
		System.out.println("Chemin absolu : " + chart.getAbsolutePath());
		
		File movement = new File("C://Users/ilyes/eclipse-workspace/Aventurier/src/Avanture/movement.txt");
		System.out.println("Chemin absolu : " + movement.getAbsolutePath());

		
		// Création du fichier chart.txt s'il n'existe pas.
		if(!chart.exists()) {
			try {
				chart.createNewFile();
			} catch (IOException e) {
				System.out.println("Le fichier chart.txt existe déjà");
				e.printStackTrace();
			}
		}
		
		
		
			// Remplissage du fichier chart.txt en utilisant le BufferedWriter.
			try (FileWriter writeChart = new FileWriter(chart);
					BufferedWriter bwChart = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(chart,false), StandardCharsets.UTF_8))){
				
				bwChart.write("###    ######    ###\n");
				bwChart.write("###      ##      ###\n");
				bwChart.write("##     ##  ##     ##\n");
				bwChart.write("#      ##  ##      #\n");
				bwChart.write("##                ##\n");
				bwChart.write("#####          #####\n");
				bwChart.write("###### ##  ##  #####\n");
				bwChart.write(" #     ######     # \n");
				bwChart.write("     ########       \n");
				bwChart.write("    ############    \n");
				bwChart.write("    ############    \n");
				bwChart.write("     ########      #\n");
				bwChart.write(" #     ######     ##\n");
				bwChart.write("###### ##  ## ######\n");
				bwChart.write("#####          #####\n");
				bwChart.write("##                ##\n");
				bwChart.write("#   ## #    # ##   #\n");
				bwChart.write("##   ##      ##   ##\n");
				bwChart.write("###    #    #    ###\n");
				bwChart.write("###    ######    ###\n");
				bwChart.close();
				writeChart.close();
			} catch (IOException e) {
				System.out.println("Erreur lors de l'écriture du fichier chart.txt");
				e.printStackTrace();
			} 
			
			
			// Création du fichier movement.txt s'il n'existe pas.
			if(!movement.exists()) {
				try {
					movement.createNewFile();
				} catch (IOException e) {
					System.out.println("Le fichier movement.txt existe déjà");
					e.printStackTrace();
				}
			}
			
			
			
			    // Remplissage du fichier movement.txt en utilisant le BufferedWriter.
				try (FileWriter writeMovement = new FileWriter(movement);
						BufferedWriter bwMovement = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(movement,false), StandardCharsets.UTF_8)) ){
					
					//exemple1 : 
					bwMovement.write("3,0\n");
					bwMovement.write("SSSSEEEEEENN\n");
					bwMovement.close();
					
					//Exemple2 : (dans ce cas, la position initiale du héros est sur un obstacle et donc il ne m'a pas affiché le résultat attendu.
					//bwMovement.write("6,9\n");
					//bwMovement.write("OONOOOSSO\n");
					//bwMovement.close();
					//writeMovement.close();
				} catch (IOException e) {
					System.out.println("Erreur lors de l'écriture du fichier movement.txt");
					e.printStackTrace();
				} 
				
				
				try {
					// Appel à ma méthode transformFileToTable pour transformer mon fichier en un tableau 2D.
					char[][] chartFile = Hero.transformFileToTable(chart);
					// Instanciation de l'objet hero.
					Hero hero = new Hero(chartFile);
					// Appliquer ma méthode heroMovement pour afficher le résultat
					hero.heroMovement(movement);
				} catch (Exception e) {
					System.out.println("Erreur lors de la lexture du fichier");
					e.printStackTrace();
				}

	}

}
