package Controleur;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Modele.Genre;
import Modele.Modele;
import Modele.Programme;
import Modele.Utilisateur;
import Vue.VueProgramme;

public class ControleurProgramme implements ActionListener {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JFrame uneFenetre ;
	private VueProgramme programme ;
	private String verification ;
	private String verificationGenre ;
	private static Utilisateur unUtilisateur ;

	public ControleurProgramme(JFrame fenetre , Utilisateur utilisateur) {
		
		
		
	    this.uneFenetre = fenetre;
		this.uneFenetre.setResizable(true);
		
	    this.programme = new VueProgramme();
	    
	    ControleurProgramme.unUtilisateur = utilisateur ;
	    int idUtilisateur = unUtilisateur.getIdUtilisateur() ;
	    this.programme.getAllItem().addActionListener(this);
	    this.programme.getFavorisItem().addActionListener(this);
	    this.programme.getFilmItem().addActionListener(this);
	    this.programme.getSerieItem().addActionListener(this);
	    this.programme.getRechercheNomItem().addActionListener(this);
	    this.programme.getRechercheGenreItem().addActionListener(this);
	    this.programme.getQuitterItem().addActionListener(this);
	    	    	    	    	    
	    // Crée le panel une seule fois en dehors de la boucle
	    JPanel panelPrincipal = this.programme.getUnPanel();

	    // Récupère toutes les données de la base de données
	    ArrayList<Programme> lesProgrammes = Modele.selectLesProgrammes();
	    int programmesParLigne = 3;
	    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);

	    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
	    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));

	    for (Programme unProgramme : lesProgrammes) {
	        // Crée un nouveau panel pour chaque programme
	        JPanel unPanel = new JPanel();
	        unPanel.setLayout(new FlowLayout());
	   
	        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
	        JLabel imageLabel = new JLabel(uneImage);
	        unPanel.setBackground(Color.DARK_GRAY);
	        unPanel.add(imageLabel);

	        // Utilise un JLabel distinct pour chaque description
	        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
	        unPanel.add(descriptionLabel);
	        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
	        	JButton boutonAjoutFavoris = new JButton(""
	        			+ "<html>"
		                + "<style type='text/css'>"
		                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
		                + "</style>"
		                + "<body>"
		                + "★"
		                + "</div>"
		                + "</body>"
		                + "</html>"
	        			);
		        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
		        boutonAjoutFavoris.setForeground(Color.GREEN);
			    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
		        boutonAjoutFavoris.addActionListener(e -> {
		            // Ajouter le programme aux favoris dans la base de données
		            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
		            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
		            this.uneFenetre.getContentPane().repaint();
		            this.uneFenetre.getContentPane().revalidate();
		            new ControleurProgramme(this.uneFenetre , utilisateur);
		        });
		        unPanel.add(boutonAjoutFavoris);
		        // Ajoute le panel du programme au panel principal
		        panelPrincipal.add(unPanel);
	        }
	        else {
		        JButton boutonAjoutFavoris = new JButton(""
	        			+ "<html>"
		                + "<style type='text/css'>"
		                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
		                + "</style>"
		                + "<body>"
		                + "☆"
		                + "</div>"
		                + "</body>"
		                + "</html>"
	        			);
		        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
		        boutonAjoutFavoris.setForeground(Color.WHITE);
			    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
		        boutonAjoutFavoris.addActionListener(e -> {
		            // Ajouter le programme aux favoris dans la base de données
		            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
		            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
		            this.uneFenetre.getContentPane().repaint();
		            this.uneFenetre.getContentPane().revalidate();
		            new ControleurProgramme(this.uneFenetre , utilisateur);
		        });
		        unPanel.add(boutonAjoutFavoris);
		        // Ajoute le panel du programme au panel principal
		        panelPrincipal.add(unPanel);
		    }
	    }
	    	        
	    // Ajoute le panel principal à la fenêtre
	    this.programme.getVueProgramme().add(panelPrincipal);
	    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
	    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());

	    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
	    this.uneFenetre.getContentPane().repaint();
	    this.uneFenetre.getContentPane().validate();
	}

	public ControleurProgramme(JFrame fenetre , Utilisateur utilisateur , String verification) {
		
	    this.uneFenetre = fenetre;
	    this.verification = verification ;
		this.uneFenetre.setResizable(true);
	    this.programme = new VueProgramme();
	    ControleurProgramme.unUtilisateur = utilisateur ;
	    int idUtilisateur = unUtilisateur.getIdUtilisateur() ;
	    this.programme.getAllItem().addActionListener(this);
	    this.programme.getFavorisItem().addActionListener(this);
	    this.programme.getFilmItem().addActionListener(this);
	    this.programme.getSerieItem().addActionListener(this);
	    this.programme.getRechercheNomItem().addActionListener(this);
	    this.programme.getRechercheGenreItem().addActionListener(this);
	    this.programme.getQuitterItem().addActionListener(this);
	  	    
	    if(this.verification == "Film") {
		    // Crée le panel une seule fois en dehors de la boucle
		    JPanel panelPrincipal = this.programme.getUnPanel();

		    // Récupère toutes les données de la base de données
		    ArrayList<Programme> lesProgrammes = Modele.selectLesFilms();
		    int programmesParLigne = 3;
		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);

		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));

		    for (Programme unProgramme : lesProgrammes) {
		        // Crée un nouveau panel pour chaque programme
		        JPanel unPanel = new JPanel();
		        unPanel.setLayout(new FlowLayout());
		   
		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
		        JLabel imageLabel = new JLabel(uneImage);
		        unPanel.setBackground(Color.DARK_GRAY);
		        unPanel.add(imageLabel);

		        // Utilise un JLabel distinct pour chaque description
		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
		        unPanel.add(descriptionLabel);
		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
		        }
		        else {
			        JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "☆"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.WHITE);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel pr.incipal
			        panelPrincipal.add(unPanel);
			    }
		    }

		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());

		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	    }
	    if(this.verification == "Serie") {
		    // Crée le panel une seule fois en dehors de la boucle
		    JPanel panelPrincipal = this.programme.getUnPanel();

		    // Récupère toutes les données de la base de données
		    ArrayList<Programme> lesProgrammes = Modele.selectLesSeries();
		    int programmesParLigne = 3;
		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);

		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));

		    for (Programme unProgramme : lesProgrammes) {
		        // Crée un nouveau panel pour chaque programme
		        JPanel unPanel = new JPanel();
		        unPanel.setLayout(new FlowLayout());
		   
		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
		        JLabel imageLabel = new JLabel(uneImage);
		        unPanel.setBackground(Color.DARK_GRAY);
		        unPanel.add(imageLabel);

		        // Utilise un JLabel distinct pour chaque description
		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
		        unPanel.add(descriptionLabel);
		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur, this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
		        }
		        else {
			        JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "☆"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.WHITE);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
			    }
		    }

		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());

		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	    }
	    if(this.verification == "Tous") {
	        this.uneFenetre.remove(this.programme.getToolbar());
		    // Crée le panel une seule fois en dehors de la boucle
		    JPanel panelPrincipal = this.programme.getUnPanel();
	
		    // Récupère toutes les données de la base de données
		    ArrayList<Programme> lesProgrammes = Modele.selectLesProgrammes();
		    int programmesParLigne = 3;
		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);
	
		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));
	
		    for (Programme unProgramme : lesProgrammes) {
		        // Crée un nouveau panel pour chaque programme
		        JPanel unPanel = new JPanel();
		        unPanel.setLayout(new FlowLayout());
		   
		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
		        JLabel imageLabel = new JLabel(uneImage);
		        unPanel.setBackground(Color.DARK_GRAY);
		        unPanel.add(imageLabel);

		        // Utilise un JLabel distinct pour chaque description
		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
		        unPanel.add(descriptionLabel);
		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
		        }
		        else {
			        JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "☆"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.WHITE);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
			    }
		    }
	
		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());
	
		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	    }
	    if(this.verification == "Favoris") {
		    // Crée le panel une seule fois en dehors de la boucle
		    JPanel panelPrincipal = this.programme.getUnPanel();
		    // Récupère toutes les données de la base de données
		    ArrayList<Programme> lesProgrammes = Modele.getProgrammesFavoris(idUtilisateur);
		    int programmesParLigne = 3;
		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);
	
		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));
		    
		    if(lesProgrammes.size() != 0) {
			    for (Programme unProgramme : lesProgrammes) {
			        // Crée un nouveau panel pour chaque programme
			        JPanel unPanel = new JPanel();
		
			        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
			        JLabel imageLabel = new JLabel(uneImage);
			        unPanel.setBackground(Color.DARK_GRAY);
			        unPanel.add(imageLabel);
		
			        // Utilise un JLabel distinct pour chaque description
			        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
			        
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });		        
			        unPanel.add(descriptionLabel);
			        unPanel.add(boutonAjoutFavoris);	
		
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
			    }
		    }
		    else {
		        // Utilise un JLabel distinct pour chaque description
		        JLabel description = new JLabel(""
	        			+ "<html>"
		                + "<style type='text/css'>"
		                + "div#rien { color: white; text-align: left; font-size: 25}"
		                + "body {color: white; text-align: right;}"
		                + "</style>"
		                + "<body>"
		                + "<div id='rien'>"
		                + "😢 Oh non ! Vous n'avez aucun film ou série dans vos favoris. <br><br>"
		                + "Ajoutez-en quelques-uns pour égayer votre collection !"
		                + "</div>"
		                + "</body>"
		                + "</html>"
	        			);
	
		        // Ajoute le panel du programme au panel principal
		        panelPrincipal.add(description);
		    }
		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());
	
		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	    }
	    if(this.verification == "RechercheNom") {
		    this.uneFenetre.add(this.programme.getToolbar(), BorderLayout.NORTH);
	        // Crée le panel une seule fois en dehors de la boucle
		    JPanel panelPrincipal = this.programme.getUnPanel();

		    // Récupère toutes les données de la base de données
		    ArrayList<Programme> lesProgrammes = Modele.selectLesProgrammes();
		    int programmesParLigne = 3;
		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);

		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));

		    for (Programme unProgramme : lesProgrammes) {
		        // Crée un nouveau panel pour chaque programme
		        JPanel unPanel = new JPanel();
		        unPanel.setLayout(new FlowLayout());
		   
		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
		        JLabel imageLabel = new JLabel(uneImage);
		        unPanel.setBackground(Color.DARK_GRAY);
		        unPanel.add(imageLabel);

		        // Utilise un JLabel distinct pour chaque description
		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
		        unPanel.add(descriptionLabel);
		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
		        }
		        else {
			        JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "☆"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.WHITE);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
			    }
		    }
		    	        
		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());

		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	        this.programme.getJtfToolbar().getDocument().addDocumentListener(new DocumentListener() {
	            public void insertUpdate(DocumentEvent e) {
	                changementProgramme();
	            }

	            public void removeUpdate(DocumentEvent e) {
	            	changementProgramme();
	            }

	            public void changedUpdate(DocumentEvent e) {

	            }

	            private void changementProgramme() {            	
	            	String nomProgramme = programme.getJtfToolbar().getText();
	            	// Crée le panel une seule fois en dehors de la boucle
	    		    JPanel panelPrincipal = programme.getUnPanel();
	    		    panelPrincipal.removeAll();
	    		    // Récupère toutes les données de la base de données
	    		    ArrayList<Programme> lesProgrammes = Modele.rechercherProgrammeParNomDynamique(nomProgramme);
	    		    int programmesParLigne = 3;
	    		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);
	    	
	    		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
	    		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));
	    	
	    		    for (Programme unProgramme : lesProgrammes) {
	    		        // Crée un nouveau panel pour chaque programme
	    		        JPanel unPanel = new JPanel();
	    		        unPanel.setLayout(new FlowLayout());
	    		   
	    		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
	    		        JLabel imageLabel = new JLabel(uneImage);
	    		        unPanel.setBackground(Color.DARK_GRAY);
	    		        unPanel.add(imageLabel);

	    		        // Utilise un JLabel distinct pour chaque description
	    		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
	    		        unPanel.add(descriptionLabel);
	    		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
	    		        	JButton boutonAjoutFavoris = new JButton(""
	    		        			+ "<html>"
	    			                + "<style type='text/css'>"
	    			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
	    			                + "</style>"
	    			                + "<body>"
	    			                + "★"
	    			                + "</div>"
	    			                + "</body>"
	    			                + "</html>"
	    		        			);
	    			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
	    			        boutonAjoutFavoris.setForeground(Color.GREEN);
	    				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
	    			        boutonAjoutFavoris.addActionListener(e -> {
	    			            // Ajouter le programme aux favoris dans la base de données
	    			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
	    			            uneFenetre.getContentPane().remove(programme.getVueProgramme());
	    			            uneFenetre.getContentPane().repaint();
	    			            uneFenetre.getContentPane().revalidate();
	    			            new ControleurProgramme(uneFenetre , utilisateur , verification);
	    			        });
	    			        unPanel.add(boutonAjoutFavoris);
	    			        // Ajoute le panel du programme au panel principal
	    			        panelPrincipal.add(unPanel);
	    		        }
	    		        else {
	    			        JButton boutonAjoutFavoris = new JButton(""
	    		        			+ "<html>"
	    			                + "<style type='text/css'>"
	    			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
	    			                + "</style>"
	    			                + "<body>"
	    			                + "☆"
	    			                + "</div>"
	    			                + "</body>"
	    			                + "</html>"
	    		        			);
	    			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
	    			        boutonAjoutFavoris.setForeground(Color.WHITE);
	    				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
	    			        boutonAjoutFavoris.addActionListener(e -> {
	    			            // Ajouter le programme aux favoris dans la base de données
	    			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
	    			            uneFenetre.getContentPane().remove(programme.getVueProgramme());
	    			            uneFenetre.getContentPane().repaint();
	    			            uneFenetre.getContentPane().revalidate();
	    			            new ControleurProgramme(uneFenetre , utilisateur , verification);
	    			        });
	    			        unPanel.add(boutonAjoutFavoris);
	    			        // Ajoute le panel du programme au panel principal
	    			        panelPrincipal.add(unPanel);
	    			    }
	    		    }
	            	programme.getVueProgramme().add(panelPrincipal);
	            	uneFenetre.add(programme.getVueProgramme());
	            	uneFenetre.repaint();
	            	uneFenetre.revalidate();
	            }
	            
	        });		    	        
	    }
	    if(this.verification == "RechercheGenre") {
	    	ArrayList<Genre> lesGenres = Modele.getTousLesGenres();
	    	for(Genre unGenre : lesGenres) {
	    		String unNomItem = unGenre.getNomGenre() ;
	    		JMenuItem unItem = new JMenuItem(unNomItem);
	    		this.programme.getGenreProgramme().add(unItem);
		        unItem.addActionListener(e -> {
		        this.verificationGenre = unGenre.getNomGenre(); 
	            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
	            this.uneFenetre.getContentPane().repaint();
	            this.uneFenetre.getContentPane().revalidate();
	            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification , this.verificationGenre);
		        });
	    	}
	    	this.programme.getMenuBar().add(this.programme.getGenreProgramme());
	    	 // Crée le panel une seule fois en dehors de la boucle
		    JPanel panelPrincipal = this.programme.getUnPanel();
	
		    // Récupère toutes les données de la base de données
		    ArrayList<Programme> lesProgrammes = Modele.selectLesProgrammes();
		    int programmesParLigne = 3;
		    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);
	
		    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
		    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));
	
		    for (Programme unProgramme : lesProgrammes) {
		        // Crée un nouveau panel pour chaque programme
		        JPanel unPanel = new JPanel();
		        unPanel.setLayout(new FlowLayout());
		   
		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
		        JLabel imageLabel = new JLabel(uneImage);
		        unPanel.setBackground(Color.DARK_GRAY);
		        unPanel.add(imageLabel);

		        // Utilise un JLabel distinct pour chaque description
		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
		        unPanel.add(descriptionLabel);
		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
		        }
		        else {
			        JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "☆"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.WHITE);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
			    }
		    }
		    
		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());

		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	        
	    }
    }
	
	public ControleurProgramme(JFrame uneFenetre , Utilisateur utilisateur , String verification , String verificationGenre) {
		
		this.uneFenetre = uneFenetre ;
		ControleurProgramme.unUtilisateur = utilisateur ;
		int idUtilisateur = utilisateur.getIdUtilisateur();
		this.verification = verification ;
		this.verificationGenre = verificationGenre ;
		this.programme = new VueProgramme();
	    this.programme.getAllItem().addActionListener(this);
	    this.programme.getFavorisItem().addActionListener(this);
	    this.programme.getFilmItem().addActionListener(this);
	    this.programme.getSerieItem().addActionListener(this);
	    this.programme.getRechercheNomItem().addActionListener(this);
	    this.programme.getRechercheGenreItem().addActionListener(this);
	    this.programme.getQuitterItem().addActionListener(this);
	    
        this.uneFenetre.remove(this.programme.getToolbar());
	    
    	ArrayList<Genre> lesGenres = Modele.getTousLesGenres();
    	for(Genre unGenre : lesGenres) {
    		String unNomItem = unGenre.getNomGenre() ;
    		JMenuItem unItem = new JMenuItem(unNomItem);
    		this.programme.getGenreProgramme().add(unItem);
	        unItem.addActionListener(e -> {
	        this.verificationGenre = unGenre.getNomGenre(); 
            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
            this.uneFenetre.getContentPane().repaint();
            this.uneFenetre.getContentPane().revalidate();
            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification , this.verificationGenre);
	        });
    	}
    	this.programme.getMenuBar().add(this.programme.getGenreProgramme());
		// Crée le panel une seule fois en dehors de la boucle
	    JPanel panelPrincipal = this.programme.getUnPanel();

	    // Récupère toutes les données de la base de données
	    ArrayList<Programme> lesProgrammes = Modele.getTousLesProgrammesParGenre(verificationGenre);
	    int programmesParLigne = 3;
	    int lignes = (int) Math.ceil((double) lesProgrammes.size() / programmesParLigne);

	    // Ajuste le gestionnaire de disposition pour afficher 3 programmes par ligne
	    panelPrincipal.setLayout(new GridLayout(lignes, programmesParLigne));
	    if(lesProgrammes.size() != 0) {
		    for (Programme unProgramme : lesProgrammes) {
		        // Crée un nouveau panel pour chaque programme
		        JPanel unPanel = new JPanel();
		        unPanel.setLayout(new FlowLayout());
		   
		        ImageIcon uneImage = new ImageIcon(unProgramme.getLienImage());
		        JLabel imageLabel = new JLabel(uneImage);
		        unPanel.setBackground(Color.DARK_GRAY);
		        unPanel.add(imageLabel);
	
		        // Utilise un JLabel distinct pour chaque description
		        JLabel descriptionLabel = new JLabel("<html>" + unProgramme.afficher() + "</html>");
		        unPanel.add(descriptionLabel);
		        if(Modele.estEnFavoris(idUtilisateur, unProgramme.getIdProgramme())) {
		        	JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "★"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.GREEN);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.supprimerAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification , this.verificationGenre);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
		        }
		        else {
			        JButton boutonAjoutFavoris = new JButton(""
		        			+ "<html>"
			                + "<style type='text/css'>"
			                + "body {color: white; text-align: left; font-size : 35; color: yellow}"
			                + "</style>"
			                + "<body>"
			                + "☆"
			                + "</div>"
			                + "</body>"
			                + "</html>"
		        			);
			        boutonAjoutFavoris.setBackground(Color.DARK_GRAY);
			        boutonAjoutFavoris.setForeground(Color.WHITE);
				    boutonAjoutFavoris.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 5));
			        boutonAjoutFavoris.addActionListener(e -> {
			            // Ajouter le programme aux favoris dans la base de données
			            Modele.ajouterAuxFavoris(idUtilisateur, unProgramme.getIdProgramme());
			            this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
			            this.uneFenetre.getContentPane().repaint();
			            this.uneFenetre.getContentPane().revalidate();
			            new ControleurProgramme(this.uneFenetre , unUtilisateur , this.verification , this.verificationGenre);
			        });
			        unPanel.add(boutonAjoutFavoris);
			        // Ajoute le panel du programme au panel principal
			        panelPrincipal.add(unPanel);
			    }
		    }
	
		    // Ajoute le panel principal à la fenêtre
		    this.programme.getVueProgramme().add(panelPrincipal);
		    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
		    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());
	
		    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
		    this.uneFenetre.getContentPane().repaint();
		    this.uneFenetre.getContentPane().validate();
	    }
	    else {
	        // Utilise un JLabel distinct pour chaque description
	        JLabel description = new JLabel(""
        			+ "<html>"
	                + "<style type='text/css'>"
	                + "div#rien { color: white; text-align: left; font-size: 25}"
	                + "body {color: white; text-align: right;}"
	                + "</style>"
	                + "<body>"
	                + "<div id='rien'>"
	                + "😢 Oh non ! Aucun film ou série de la catégorie " + verificationGenre + " n'est disponible. <br><br>"
	                + "</div>"
	                + "</body>"
	                + "</html>"
        			);

	        // Ajoute le panel du programme au panel principal
	        panelPrincipal.add(description);
	    }
	    // Ajoute le panel principal à la fenêtre
	    this.programme.getVueProgramme().add(panelPrincipal);
	    this.uneFenetre.setJMenuBar(this.programme.getMenuBar());
	    this.uneFenetre.getContentPane().add(this.programme.getVueProgramme());

	    // Met à jour et valide la fenêtre après avoir ajouté tous les composants
	    this.uneFenetre.getContentPane().repaint();
	    this.uneFenetre.getContentPane().validate();
	}
	
    public void actionPerformed(ActionEvent e) {
    	// Si le bouton quitter est cliqué
        if (e.getSource() == this.programme.getQuitterItem()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nSe déconnecter ?", "Déconnexion", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture du panel
            if (confirm == JOptionPane.YES_OPTION) {
            	JOptionPane.showMessageDialog(null, "Vous êtes déconnecté de SIO+.");
            	this.uneFenetre.getJMenuBar().setVisible(false);
            	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
            	this.uneFenetre.getContentPane().revalidate();
            	this.uneFenetre.getContentPane().repaint();
		        new ControleurConnexion(this.uneFenetre);
            }
            else {
            	// L'utilisateur ne confirme pas la fermeture
            	// Ne rien faire
            }
        }
        if(e.getSource() == this.programme.getFilmItem()) {
	        this.uneFenetre.getContentPane().remove(this.programme.getToolbar());
        	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
        	this.uneFenetre.getContentPane().revalidate();
        	this.uneFenetre.getContentPane().repaint();
        	String film = "Film" ; 
        	Utilisateur utilisateur = ControleurProgramme.unUtilisateur ;
        	new ControleurProgramme(this.uneFenetre , utilisateur , film);
        }
        if(e.getSource() == this.programme.getSerieItem()) {
	        this.uneFenetre.getContentPane().remove(this.programme.getToolbar());
        	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
        	this.uneFenetre.getContentPane().revalidate();
        	this.uneFenetre.getContentPane().repaint();
        	String serie = "Serie" ;
        	Utilisateur utilisateur = ControleurProgramme.unUtilisateur ;
        	new ControleurProgramme(this.uneFenetre , utilisateur , serie);;
        }
        if(e.getSource() == this.programme.getAllItem()) {
	        this.uneFenetre.getContentPane().remove(this.programme.getToolbar());
        	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
        	this.uneFenetre.getContentPane().revalidate();
        	this.uneFenetre.getContentPane().repaint();
        	String tous = "Tous" ;
        	Utilisateur utilisateur = ControleurProgramme.unUtilisateur ;
        	new ControleurProgramme(this.uneFenetre , utilisateur , tous);
        }
        if(e.getSource() == this.programme.getFavorisItem()) {
	        this.uneFenetre.getContentPane().remove(this.programme.getToolbar());
        	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
        	this.uneFenetre.getContentPane().revalidate();
        	this.uneFenetre.getContentPane().repaint();
        	String favoris = "Favoris" ;
        	Utilisateur utilisateur = ControleurProgramme.unUtilisateur ;
        	new ControleurProgramme(this.uneFenetre , utilisateur , favoris);
        }
        if(e.getSource() == this.programme.getRechercheNomItem()) {
        	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
        	this.uneFenetre.getContentPane().revalidate();
        	this.uneFenetre.getContentPane().repaint();
        	String rechercheNom = "RechercheNom" ;
        	Utilisateur utilisateur = ControleurProgramme.unUtilisateur ;
        	new ControleurProgramme(this.uneFenetre , utilisateur , rechercheNom);
        }
        if(e.getSource() == this.programme.getRechercheGenreItem()) {
	        this.uneFenetre.getContentPane().remove(this.programme.getToolbar());
        	this.uneFenetre.getContentPane().remove(this.programme.getVueProgramme());
        	this.uneFenetre.getContentPane().revalidate();
        	this.uneFenetre.getContentPane().repaint();
        	String rechercheGenre = "RechercheGenre" ;
        	Utilisateur utilisateur = ControleurProgramme.unUtilisateur ;
        	new ControleurProgramme(this.uneFenetre , utilisateur , rechercheGenre);
        }
    }
}

