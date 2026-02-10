package Modele;
import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;

import Vue.VueInscription;

public class Modele {
	
	private static Connection connexion ;
	private static Statement st ;
	private static ResultSet rs ;
	private static PreparedStatement preparedStatement ;
	

	/**
	 * Établit une connexion à la base de données et renvoie l'objet Connection.
	 * 
	 * Cette méthode utilise JDBC pour se connecter à la base de données MySQL.
	 *
	 * @return Une instance de l'objet Connection représentant la connexion à la base de données.
	 */
	public static Connection connexionBD() {
	    try {
	        // URL de connexion à la base de données MySQL
	        String url = "jdbc:mysql://172.16.203.209/SioPlus?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC";

	        // Identifiants de connexion à la base de données (nom d'utilisateur et mot de passe)
	        String utilisateur = "sio";
	        String motDePasse = "Maxence30072003!";

	        // Établir la connexion � la base de données
	        connexion = DriverManager.getConnection(url, utilisateur, motDePasse);

	        // Créer un objet Statement pour exécuter des requêtes SQL
	         st = connexion.createStatement();
	    } catch (SQLException erreur) {
	        // En cas d'erreur de connexion, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la connexion à la base de données : " + erreur.getMessage());
	    }
	    return connexion;
	}


	
	/**
	 * Ferme la connexion à la base de données.
	 *
	 * @return Une instance de l'objet Connection représentant la connexion à la base de données (peut être nulle en cas d'erreur).
	 */
	public static Connection deconnexionBD() {
	    try {
	        // Fermer la connexion à la base de données
	        connexion.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur de déconnexion, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la déconnexion à la base de données : " + erreur.getMessage());
	    }
	    return connexion;
	}


	
	/**
	 * Vérifie si un utilisateur avec l'e-mail et le mot de passe fournis existe dans la base de données.
	 *
	 * @param unEmail L'e-mail de l'utilisateur à vérifier.
	 * @param unMdp   Le mot de passe de l'utilisateur à vérifier.
	 * @return true si l'utilisateur existe, sinon false.
	 */
	public static boolean verification(String unEmail, String unMdp , String unMdpHash) {
	    boolean rep = false;
	    try {
	        connexionBD();
	        // Récupérer le sel associé à l'utilisateur
	        preparedStatement = connexion.prepareStatement("SELECT idUtilisateur, emailUtilisateur, mdpUtilisateur FROM utilisateur WHERE emailUtilisateur = ?");
	        preparedStatement.setString(1, unEmail);
	        rs = preparedStatement.executeQuery();

	        // Si une ligne est retournée, l'utilisateur existe
	        if (rs.next()) {
	            String storedPasswordHash = rs.getString("mdpUtilisateur");
	            if(storedPasswordHash == unMdpHash) {
	            	rep = true ;
	            }
	        }
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL verification : " + erreur.getMessage());
	    } 
        // Déconnexion de la base de données, quelle que soit la situation
        deconnexionBD();
	    return rep;
	}





	/**
	 * Vérifie si l'e-mail et le mot de passe fournis existent dans la base de données et correspondent à un administrateur.
	 *
	 * @param unEmail L'e-mail de l'administrateur à vérifier.
	 * @param unMdp   Le mot de passe de l'administrateur à vérifier.
	 * @return true si l'administrateur existe, sinon false.
	 */
	public static boolean verificationAdmin(String unEmail, String unMdp) {
	    boolean rep = false;
	    try {
	        // Établir une connexion � la base de données
	        connexionBD();

	        // Pr�parer une requête SQL pour vérifier l'existence de l'administrateur avec l'ID 1
	        preparedStatement = connexion.prepareStatement("SELECT idUtilisateur, emailUtilisateur, mdpUtilisateur FROM utilisateur WHERE emailUtilisateur = ? AND mdpUtilisateur = ? AND idUtilisateur = 1");
	        preparedStatement.setString(1, unEmail);
	        preparedStatement.setString(2, unMdp);

	        // Exécute la requête SQL
	        ResultSet rs = preparedStatement.executeQuery();

	        // Si une ligne est retournée, l'e-mail et le mot de passe correspondent à un compte administrateur
	        if (rs.next()) {
	            rep = true;
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL verificationAdmin : " + erreur.getMessage());
	    } finally {
	        // Se déconnecter de la base de données, quelle que soit la situation
	        deconnexionBD();
	    }
	    return rep;
	}


	
	/**
	 * Sélectionne tous les programmes à partir de la base de données.
	 *
	 * @return Une liste d'objets Programme contenant les informations de chaque programme.
	 */
	public static ArrayList<Programme> selectLesProgrammes() {
	    ArrayList<Programme> uneCollection = new ArrayList<>();
	    Programme unProgramme;
	    int idProgramme;
	    String nomProgramme;
	    String anneeSortie;
	    String description;
	    int idActeurPrincipal;
	    String idImage;
	    String nomImage;
	    String lienImage;

	    // Établir une connexion à la base de données
	    connexionBD();

	    try {
	        // Requête SQL pour sélectionner tous les programmes avec les informations sur l'image
	        String reqProgrammes = "SELECT p.*, i.* FROM programme p, image i WHERE p.idImage = i.idImage";
	        rs = st.executeQuery(reqProgrammes);

	        // Parcourir les résultats de la requête pour les programmes
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");
	            nomProgramme = rs.getString("nomProgramme");
	            anneeSortie = rs.getString("anneeSortie");
	            description = rs.getString("description");
	            idActeurPrincipal = rs.getInt("idActeurPrincipal");
	            idImage = rs.getString("idImage");
	            nomImage = rs.getString("nomImage");
	            lienImage = rs.getString("lienImage");

	            // Créer un objet ProgrammeAvecImage avec les informations récupérées
	            unProgramme = new Programme(idProgramme, nomProgramme, anneeSortie, description, idActeurPrincipal, idImage, nomImage, lienImage);

	            // Ajouter l'objet ProgrammeAvecImage à la liste
	            uneCollection.add(unProgramme);
	        }

	        // Fermer le ResultSet pour les programmes
	        rs.close();

	        // Requête SQL pour sélectionner les genres associés aux programmes
	        String reqGenres = "SELECT pg.idProgramme, g.nomGenre FROM programme_genre pg, genre g WHERE pg.idGenre = g.idGenre";
	        rs = st.executeQuery(reqGenres);

	        // Parcourir les résultats de la requête pour les genres
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");
	            String nomGenre = rs.getString("nomGenre");

	            // Trouver le programme correspondant dans la liste
	            for (Programme programme : uneCollection) {
	                if (programme.getIdProgramme() == idProgramme) {
	                    // Ajouter le genre au programme
	                    programme.addGenre(nomGenre);
	                    break;
	                }
	            }
	        }

	        // Fermer le ResultSet pour les genres
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        System.out.println("Erreur lors de la requête SQL : " + erreur.getMessage());
	    } finally {
	        // Se déconnecter de la base de données, quelle que soit la situation
	        deconnexionBD();
	    }

	    return uneCollection;
	}
	       
    public static String hashPassword(String password) {
        try {
            // Utilisez SHA-256 pour le hachage
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedPassword = md.digest(password.getBytes());

            // Retournez le mot de passe haché
            return bytesToHex(hashedPassword);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            // Gérer l'exception d'algorithme non trouvé
            return null;
        }
    }
    
    // Convertit un tableau de bytes en une chaîne hexadécimale
    public static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
    
    // Récupérer le mot de passe associé à un utilisateur en utilisant son email (à titre indicatif seulement)
    public static String getPasswordByEmail(String email) {
        String hashedPassword = null;

        try {
            connexionBD();

            preparedStatement = connexion.prepareStatement("SELECT mdpUtilisateur FROM utilisateur WHERE emailUtilisateur = ?");
            preparedStatement.setString(1, email);

            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                hashedPassword = rs.getString("mdpUtilisateur");
            }
        } catch (SQLException erreur) {
            erreur.printStackTrace();
            // Gérer l'exception SQL
        }
        deconnexionBD();
        return hashedPassword;
    }
    	
	/**
	 * Sélectionne toutes les informations sur les films à partir de la base de données.
	 * Les informations comprennent les détails du programme, l'image associée et les genres associés.
	 *
	 * @return Une liste d'objets Programme contenant les informations sur les films.
	 */
	public static ArrayList<Programme> selectLesFilms() {
	    // Liste pour stocker les objets Programme représentant les films
	    ArrayList<Programme> films = new ArrayList<>();

	    // Déclaration des variables pour stocker les données du programme
	    Programme unProgramme;
	    int idProgramme;
	    String nomProgramme;
	    String anneeSortie;
	    String description;
	    int idActeurPrincipal;
	    String idImage;
	    String nomImage;
	    String lienImage;

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Requête SQL pour récupérer les IDs des programmes qui sont des films
	        String reqFilms = "SELECT idProgramme FROM film";

	        // Exécuter la requête SQL pour les IDs des films
	        rs = st.executeQuery(reqFilms);

	        // Parcourir les résultats de la requête pour les IDs des films
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");

	            // Créer une nouvelle déclaration pour la deuxième requête
	            Statement stProgramme = connexion.createStatement();

	            // Requête SQL pour récupérer les informations des programmes correspondants aux films
	            String reqProgramme = ""
	            		+ "SELECT p.*, i.* " 
	            		+ "FROM programme p, image i " 
	            		+ "WHERE p.idImage = i.idImage " 
	            		+ "AND p.idProgramme = "+idProgramme+";";

	            // Exécuter la requête SQL pour les informations des programmes
	            ResultSet rsProgramme = stProgramme.executeQuery(reqProgramme);

	            // Vérifier s'il y a des résultats
	            if (rsProgramme.next()) {
	                // Récupérer les informations du programme
	                idProgramme = rsProgramme.getInt("idProgramme");
	                nomProgramme = rsProgramme.getString("nomProgramme");
	                anneeSortie = rsProgramme.getString("anneeSortie");
	                description = rsProgramme.getString("description");
	                idActeurPrincipal = rsProgramme.getInt("idActeurPrincipal");
	                idImage = rsProgramme.getString("idImage");
	                nomImage = rsProgramme.getString("nomImage");
	                lienImage = rsProgramme.getString("lienImage");

	                // Créer un objet Programme avec les informations récupérées
	                unProgramme = new Programme(idProgramme, nomProgramme, anneeSortie, description, idActeurPrincipal, idImage, nomImage, lienImage);

	                // Ajouter l'objet Programme à la liste
	                films.add(unProgramme);
	            }

	            // Fermer le ResultSet du programme
	            rsProgramme.close();
	        }

	        // Fermer le ResultSet des IDs des films
	        rs.close();

	        // Requête SQL pour sélectionner les genres associés aux programmes
	        connexionBD();
	        String reqGenres = "SELECT pg.idProgramme, g.nomGenre FROM programme_genre pg, genre g WHERE pg.idGenre = g.idGenre";
	        rs = st.executeQuery(reqGenres);

	        // Parcourir les résultats de la requête pour les genres
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");
	            String nomGenre = rs.getString("nomGenre");

	            // Trouver le programme correspondant dans la liste
	            for (Programme programme : films) {
	                if (programme.getIdProgramme() == idProgramme) {
	                    // Ajouter le genre au programme
	                    programme.addGenre(nomGenre);
	                    break;
	                }
	            }
	        }

	        // Fermer le ResultSet pour les genres
	        rs.close();

	    } catch (SQLException erreur) {
	        // Gérer les erreurs liées à l'exécution des requêtes SQL
	        System.out.println("Erreur lors de la requête SQL selectLesFilms : " + erreur.getMessage());
	    } 
        // Déconnexion de la base de données (dans le bloc finally pour garantir la déconnexion)
        deconnexionBD();

	    // Retourner la liste des films
	    return films;
	}

       
	/**
	 * Sélectionne toutes les informations sur les séries à partir de la base de données.
	 * Les informations comprennent les détails du programme, l'image associée et les genres associés.
	 *
	 * @return Une liste d'objets Programme contenant les informations sur les séries.
	 */
	public static ArrayList<Programme> selectLesSeries() {
	    // Liste pour stocker les objets Programme représentant les séries
	    ArrayList<Programme> series = new ArrayList<>();

	    // Déclaration des variables pour stocker les données du programme
	    Programme unProgramme;
	    int idProgramme;
	    String nomProgramme;
	    String anneeSortie;
	    String description;
	    int idActeurPrincipal;
	    String idImage;
	    String nomImage;
	    String lienImage;

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Requête SQL pour récupérer les IDs des programmes qui sont des séries
	        String reqSeries = "SELECT idProgramme FROM serie";

	        // Exécuter la requête SQL pour les IDs des séries
	        rs = st.executeQuery(reqSeries);

	        // Parcourir les résultats de la requête pour les IDs des séries
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");

	            // Requête SQL pour récupérer les informations des séries
	            connexionBD();
	            String reqSerie = ""
	            	    + "SELECT p.*, i.* "
	            	    + "FROM programme p, image i "
	            	    + "WHERE p.idImage = i.idImage "
	            	    + "AND p.idProgramme = " + idProgramme;

	            // Utiliser une nouvelle variable ResultSet pour la deuxième requête
	             ResultSet rsSerie = st.executeQuery(reqSerie);
	                // Vérifier s'il y a des résultats
	                while (rsSerie.next()) {
	                    // Récupérer les informations de la série
	                    idProgramme = rsSerie.getInt("idProgramme");
	                    nomProgramme = rsSerie.getString("nomProgramme");
	                    anneeSortie = rsSerie.getString("anneeSortie");
	                    description = rsSerie.getString("description");
	                    idActeurPrincipal = rsSerie.getInt("idActeurPrincipal");
	                    idImage = rsSerie.getString("idImage");
	                    nomImage = rsSerie.getString("nomImage");
	                    lienImage = rsSerie.getString("lienImage");

	                    // Créer un objet Programme avec les informations récupérées
	                    unProgramme = new Programme(idProgramme, nomProgramme, anneeSortie, description, idActeurPrincipal, idImage, nomImage, lienImage);

	                    // Ajouter l'objet Programme à la liste
	                    series.add(unProgramme);
	                }
	        }
	        // Fermer le ResultSet
	        rs.close();

	        // Requête SQL pour sélectionner les genres associés aux programmes
	        connexionBD();
	        String reqGenres = "SELECT pg.idProgramme, g.nomGenre FROM programme_genre pg, genre g WHERE pg.idGenre = g.idGenre";
	        rs = st.executeQuery(reqGenres);

	        // Parcourir les résultats de la requête pour les genres
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");
	            String nomGenre = rs.getString("nomGenre");

	            // Trouver le programme correspondant dans la liste
	            for (Programme programme : series) {
	                if (programme.getIdProgramme() == idProgramme) {
	                    // Ajouter le genre au programme
	                    programme.addGenre(nomGenre);
	                    break;
	                }
	            }
	        }

	        // Fermer le ResultSet pour les genres
	        rs.close();

	    } catch (SQLException erreur) {
	        // Gérer les erreurs liées à l'exécution des requêtes SQL
	        System.out.println("Erreur lors de la requête SQL selectLesSeries : " + erreur.getMessage());
	    } 
	    
        // Déconnexion de la base de données
        deconnexionBD();
	    // Retourner la liste des séries
	    return series;
	}
   
    /**
	 * Recherche un utlisateur par son adresse mail dans la base de données.
	 *
	 * @param email    L'adresse mail de l'utlisateur à rechercher.
	 * @return L'ID de l'utlisateur s'il existe, -1 sinon.
	 */
	public static Utilisateur getUtilisateur(String uneAdresseMail) {
		Utilisateur unUtilisateur = null ;
	    int idUtlisateur ;
	    String nomUtilisateur ;
	    String prenomUtilisateur ;
	    Date dateNaissUtilisateur ;
	    String emailUtilisateur ;

	    // Établir une connexion à la base de données
	    connexionBD();

	    // Requête SQL préparée pour rechercher un utilisateur
	    String req = "SELECT * FROM utilisateur WHERE emailUtilisateur = ?";

	    try {
	        // Préparer la requête SQL avec des paramètres
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, uneAdresseMail);

	        // Exécuter la requête préparée
	        rs = preparedStatement.executeQuery();

	        // Vérifier si l'utilisateur existe en vérifiant s'il y a des résultats dans le ResultSet
	        if (rs.next()) {
	            idUtlisateur = rs.getInt("idUtilisateur");
	            nomUtilisateur = rs.getString("prenomUtilisateur");
	    	    prenomUtilisateur = rs.getString("nomUtilisateur");
	    	    dateNaissUtilisateur = rs.getDate("dateNaissUtilisateur");
	    	    emailUtilisateur = rs.getString("emailUtilisateur");
	            unUtilisateur = new Utilisateur(idUtlisateur , nomUtilisateur , prenomUtilisateur , dateNaissUtilisateur , emailUtilisateur);
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la recherche, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche de l'utlisateur : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();
	    return unUtilisateur;
	}
    
    /**
	 * Recherche un ID d'utlisateur par son adresse mail dans la base de données.
	 *
	 * @param email    L'adresse mail de l'utlisateur à rechercher.
	 * @return L'ID de l'utlisateur s'il existe, -1 sinon.
	 */
	public static int getIdUtilisateur(String uneAdresseMail) {
	    int idUtlisateur = -1;

	    // Établir une connexion à la base de données
	    connexionBD();

	    // Requête SQL préparée pour rechercher un utilisateur
	    String req = "SELECT idUtilisateur FROM utilisateur WHERE emailUtilisateur = ?";

	    try {
	        // Préparer la requête SQL avec des paramètres
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, uneAdresseMail);

	        // Exécuter la requête préparée
	        rs = preparedStatement.executeQuery();

	        // Vérifier si l'utilisateur existe en vérifiant s'il y a des résultats dans le ResultSet
	        if (rs.next()) {
	            idUtlisateur = rs.getInt("idUtilisateur");
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la recherche, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche de l'utlisateur : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();
	    return idUtlisateur;
	}

	/**
	 * Ajoute un log utilisateur à la base de données.
	 *
	 * @param idUtilisateur Identifiant de l'utilisateur pour lequel le log est ajouté.
	 */
	public static void ajouterLogUtilisateur(int idUtilisateur) {
	    // Requête SQL pour l'ajout du log
	    String req = "INSERT INTO log (idUtilisateur, dateLog, ipUtilisateur) VALUES (?, ?, ?)";

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Utilisation de try-with-resources pour garantir la fermeture correcte des ressources JDBC
        	preparedStatement = connexion.prepareStatement(req);
            // Paramètres de la requête
	        preparedStatement.setInt(1, idUtilisateur);            
            // Timestamp pour la date et l'heure actuelles
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            preparedStatement.setTimestamp(2, timestamp);
            
            // Adresse IP de la machine locale ou de l'hôte distant
            InetAddress inetAddress;
            String adresseIP = null;
            try {
                inetAddress = InetAddress.getLocalHost();
                adresseIP = inetAddress.getHostAddress();
            } catch (UnknownHostException e) {
                e.printStackTrace(); // Gérer l'exception d'une manière plus précise si nécessaire
            }
            
            // Paramètre de l'adresse IP
            preparedStatement.setString(3, adresseIP);
            
            // Exécution de la requête d'insertion
            preparedStatement.executeUpdate();
	    }
	    catch (SQLException erreur) {
            // Gérer l'exception d'une manière plus précise
            System.out.println("Erreur lors de l'ajout du log utilisateur : " + erreur.getMessage());
        }  
        // Fermeture de la connexion à la base de données
        deconnexionBD();
	}

    
	/**
	 * Sélectionne tous les logs présents dans la base de données.
	 *
	 * @return Une HashMap contenant les logs, avec l'ID du log comme clé.
	 */
	public static HashMap<Integer, Log> selectTousLesLogs() {
	    // Initialisation de la HashMap pour stocker les logs
	    HashMap<Integer, Log> logs = new HashMap<>();

	    // Requête SQL pour récupérer tous les logs
	    String req = "SELECT * FROM log";

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Préparation de la requête SQL
	        preparedStatement = connexion.prepareStatement(req);

	        // Exécution de la requête SQL et récupération des résultats
	        rs = preparedStatement.executeQuery();

	        // Parcourir les résultats de la requête
	        while (rs.next()) {
	            // Récupération des données du log
	            int idLog = rs.getInt("idLog");
	            int idUtilisateur = rs.getInt("idUtilisateur");
	            Timestamp dateLog = rs.getTimestamp("dateLog");
	            String ipUtilisateur = rs.getString("ipUtilisateur");

	            // Création d'un objet Log avec les données récupérées
	            Log log = new Log(idLog, idUtilisateur, dateLog, ipUtilisateur);

	            // Ajout du log à la HashMap, avec l'ID du log comme clé
	            logs.put(idLog, log);
	        }
	    } catch (SQLException erreur) {
	        // Gérer l'exception d'une manière plus précise
	        System.out.println("Erreur lors de la récupération des logs : " + erreur.getMessage());
	    } 
	    
        // Fermeture de la connexion à la base de données
        deconnexionBD();
	    // Retourner la HashMap contenant tous les logs
	    return logs;
	}

    
	/**
	 * Vérifie si le fichier spécifié existe.
	 *
	 * @param unCheminFichier Le chemin du fichier à vérifier.
	 * @return true si le fichier existe, sinon false.
	 */
	public static boolean verificationFichierCree(File unCheminFichier) {
	    // Initialise la réponse à false
	    boolean rep = false;

	    // Spécifiez le chemin vers votre fichier CSV
	    String cheminFichierCSV = "csv/logs.csv";

	    // Créez un objet File avec le chemin spécifié
	    File fichier = new File(cheminFichierCSV);

	    // Vérifiez si le fichier existe
	    if (fichier.exists()) {
	        // Si le fichier existe, mettez la réponse à true
	        rep = true;
	    }

	    // Retourne la réponse (true si le fichier existe, sinon false)
	    return rep;
	}

    
	/**
	 * Télécharge les logs depuis la base de données et les écrit dans un fichier CSV.
	 */
	public static void telechargerLogsEnCSV() {
	    // Initialise une variable pour indiquer si le fichier a déjà été créé
	    boolean rep = false;

	    // Récupérez les logs depuis la base de données ou ailleurs
	    HashMap<Integer, Log> logs = Modele.selectTousLesLogs();

	    // Spécifiez le chemin vers votre fichier CSV
	    String cheminFichierCSV = "csv/logs.csv";

	    // Créez un objet File avec le chemin spécifié
	    File fichier = new File(cheminFichierCSV);

	    // Vérifiez si le fichier existe
	    if (Modele.verificationFichierCree(fichier)) {
	        // Si le fichier existe, demandez à l'utilisateur s'il veut l'écraser
	        JOptionPane.showMessageDialog(null, "Le fichier a déjà été créé.");
	        int confirm = JOptionPane.showConfirmDialog(null, "Écraser le fichier CSV?", "Fichier CSV", JOptionPane.YES_NO_OPTION);

	        // Si l'utilisateur confirme, écrasez le fichier et mettez la variable rep à true
	        if (confirm == JOptionPane.YES_OPTION) {
	            fichier.delete();
	            Modele.telechargerLogsEnCSV();
	            rep = true;
	        }
	    } else {
	        // Écrivez les logs dans le fichier CSV
	        LogWriter.writeLogsToCSV(logs, cheminFichierCSV);

	        // Affichez un message à l'utilisateur indiquant que les logs ont été téléchargés
	        if (rep) {
	            JOptionPane.showMessageDialog(null, "Le fichier des logs a bien été écrasé.");
	        } else {
	            JOptionPane.showMessageDialog(null, "Le fichier des logs a bien été créé.");
	        }
	    }
	}
   
	/**
	 * Ouvre le fichier CSV des logs.
	 */
	public static void ouvrirFichierLogsCSV() {
	    try {
	        // Spécifiez le chemin vers le fichier CSV
	        File fichier = new File("csv/logs.csv");

	        // Vérifiez si le bureau est pris en charge (Desktop.isDesktopSupported())
	        // et si l'action d'ouverture est prise en charge (Desktop.Action.OPEN)
	        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
	            // Vérifiez si le fichier existe
	            if (Modele.verificationFichierCree(fichier)) {
	                // Ouvrez le fichier CSV avec l'application par défaut associée aux fichiers CSV
	                Desktop.getDesktop().open(fichier);
	            } else {
	                // Si le fichier n'existe pas, informez l'utilisateur
	                JOptionPane.showMessageDialog(null, "Aucun fichier n'a été créé auparavant.");

	                // Demandez à l'utilisateur s'il veut créer le fichier CSV
	                int confirm = JOptionPane.showConfirmDialog(null, "Voulez-vous créer le fichier CSV ?", "Fichier CSV", JOptionPane.YES_NO_OPTION);

	                // Si l'utilisateur confirme, créez le fichier CSV en appelant la méthode correspondante
	                if (confirm == JOptionPane.YES_OPTION) {
	                    Modele.telechargerLogsEnCSV();
	                }
	            }
	        } else {
	            // Gestion si le bureau n'est pas pris en charge ou si l'action d'ouverture n'est pas prise en charge
	            JOptionPane.showMessageDialog(null, "Le bureau n'est pas pris en charge ou l'action d'ouverture n'est pas prise en charge.");
	        }
	    } catch (IOException e) {
	        // Gestion des exceptions liées à l'ouverture du fichier
	        e.printStackTrace();
	    }
	}
   
	/**
	 * Ajoute ou supprime un programme des favoris pour un utilisateur donné.
	 * 
	 * @param idUtilisateur L'identifiant de l'utilisateur.
	 * @param idProgramme   L'identifiant du programme.
	 */
	public static void ajouterAuxFavoris(int idUtilisateur, int idProgramme) {
	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Vérifier d'abord si le programme n'est pas déjà dans les favoris pour cet utilisateur
	        String verifExistence = "SELECT * FROM favoris WHERE idUtilisateur = ? AND idProgramme = ?";
	        preparedStatement = connexion.prepareStatement(verifExistence);
	        preparedStatement.setInt(1, idUtilisateur);
	        preparedStatement.setInt(2, idProgramme);
	        rs = preparedStatement.executeQuery();

	        if (!rs.next()) {
	            // Ajouter aux favoris uniquement si ce n'est pas déjà dans les favoris
	            String reqAjout = "INSERT INTO favoris (idUtilisateur, idProgramme) VALUES (?, ?)";
	            preparedStatement = connexion.prepareStatement(reqAjout);
	            preparedStatement.setInt(1, idUtilisateur);
	            preparedStatement.setInt(2, idProgramme);
	            preparedStatement.executeUpdate();
	        } else {
	            // Si le programme est déjà en favoris, le supprimer de la liste des favoris
	            String reqSuppression = "DELETE FROM favoris WHERE idUtilisateur = ? AND idProgramme = ?";
	            preparedStatement = connexion.prepareStatement(reqSuppression);
	            preparedStatement.setInt(1, idUtilisateur);
	            preparedStatement.setInt(2, idProgramme);
	            preparedStatement.executeUpdate();
	        }

	    } catch (SQLException erreur) {
	        // Gérer les erreurs liées à l'ajout/suppression aux favoris
	        JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout/suppression aux favoris : " + erreur.getMessage());
	    } 
        // Fermer la connexion à la base de données
        deconnexionBD();
	}

    
	/**
	 * Supprime un programme des favoris pour un utilisateur donné.
	 * 
	 * @param idUtilisateur L'identifiant de l'utilisateur.
	 * @param idProgramme   L'identifiant du programme.
	 */
	public static void supprimerAuxFavoris(int idUtilisateur, int idProgramme) {
	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Vérifier d'abord si le programme est dans les favoris pour cet utilisateur
	        String verifExistence = "SELECT * FROM favoris WHERE idUtilisateur = ? AND idProgramme = ?";
	        preparedStatement = connexion.prepareStatement(verifExistence);
	        preparedStatement.setInt(1, idUtilisateur);
	        preparedStatement.setInt(2, idProgramme);
	        rs = preparedStatement.executeQuery();

	        if (rs.next()) {
	            // Si le programme est en favoris, le supprimer de la liste des favoris
	            String reqSuppression = "DELETE FROM favoris WHERE idUtilisateur = ? AND idProgramme = ?";
	            preparedStatement = connexion.prepareStatement(reqSuppression);
	            preparedStatement.setInt(1, idUtilisateur);
	            preparedStatement.setInt(2, idProgramme);
	            preparedStatement.executeUpdate();
	        }

	    } catch (SQLException erreur) {
	        // Gérer les erreurs liées à la suppression des favoris
	        JOptionPane.showMessageDialog(null, "Erreur lors de la suppression des favoris : " + erreur.getMessage());
	    } 
        // Fermer la connexion à la base de données
        deconnexionBD();
	}
   
	/**
	 * Vérifie si un programme est en favoris pour un utilisateur donné.
	 * 
	 * @param idUtilisateur L'identifiant de l'utilisateur.
	 * @param idProgramme   L'identifiant du programme.
	 * @return true si le programme est en favoris, sinon false.
	 */
	public static boolean estEnFavoris(int idUtilisateur, int idProgramme) {
	    boolean enFavoris = false;

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Requête pour vérifier l'existence du programme dans les favoris
	        String req = "SELECT * FROM favoris WHERE idUtilisateur = ? AND idProgramme = ?";
	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setInt(1, idUtilisateur);
	        preparedStatement.setInt(2, idProgramme);
	        ResultSet rs = preparedStatement.executeQuery();

	        // Si la requête retourne des résultats, le programme est en favoris
	        enFavoris = rs.next();

	    } catch (SQLException erreur) {
	        // Gérer les erreurs liées à la vérification des favoris
	        JOptionPane.showMessageDialog(null, "Erreur lors de la vérification des favoris : " + erreur.getMessage());
	    } 
        // Fermer la connexion à la base de données
        deconnexionBD();

	    return enFavoris;
	}

    
	/**
	 * Récupère les programmes favoris d'un utilisateur donné.
	 * 
	 * @param idUtilisateur L'identifiant de l'utilisateur pour lequel récupérer les favoris.
	 * @return Une liste d'objets Programme représentant les programmes favoris de l'utilisateur.
	 */
	public static ArrayList<Programme> getProgrammesFavoris(int idUtilisateur) {
	    // Initialisation de la liste des programmes favoris
	    ArrayList<Programme> programmesFavoris = new ArrayList<>();

	    // Variables pour stocker les informations d'un programme
	    Programme unProgramme;
	    int idProgramme;
	    String nomProgramme;
	    String anneeSortie;
	    String description;
	    int idActeurPrincipal;
	    String idImage;
	    String nomImage;
	    String lienImage;

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();

	        // Requête SQL pour récupérer les programmes favoris d'un utilisateur avec les informations d'image
	        String req = ""
	        		+ "SELECT p.*, i.* FROM programme p, favoris f, image i " 
	        		+"WHERE p.idProgramme = f.idProgramme " 
	        		+"AND p.idImage = i.idImage " 
	        		+"AND f.idUtilisateur = ?"
	        		;

	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setInt(1, idUtilisateur);
	        rs = preparedStatement.executeQuery();

	        // Parcourir les résultats de la requête
	        while (rs.next()) {
	            // Récupérer les informations du programme favori
	            idProgramme = rs.getInt("idProgramme");
	            nomProgramme = rs.getString("nomProgramme");
	            anneeSortie = rs.getString("anneeSortie");
	            description = rs.getString("description");
	            idActeurPrincipal = rs.getInt("idActeurPrincipal");
	            idImage = rs.getString("idImage");
	            nomImage = rs.getString("nomImage");
	            lienImage = rs.getString("lienImage");

	            // Créer un objet Programme Avec Image avec les informations récupérées
	            unProgramme = new Programme(idProgramme, nomProgramme, anneeSortie, description, idActeurPrincipal, idImage, nomImage, lienImage);
	            programmesFavoris.add(unProgramme);
	        }
	        rs.close();

	        // Requête SQL pour sélectionner les genres associés aux programmes favoris
	        String reqGenres = "SELECT pg.idProgramme, g.nomGenre FROM programme_genre pg, genre g WHERE pg.idGenre = g.idGenre";
	        rs = st.executeQuery(reqGenres);

	        // Parcourir les résultats de la requête pour les genres
	        while (rs.next()) {
	            idProgramme = rs.getInt("idProgramme");
	            String nomGenre = rs.getString("nomGenre");

	            // Trouver le programme correspondant dans la liste
	            for (Programme programme : programmesFavoris) {
	                if (programme.getIdProgramme() == idProgramme) {
	                    // Ajouter le genre au programme
	                    programme.addGenre(nomGenre);
	                    break;
	                }
	            }
	        }
	    } catch (SQLException erreur) {
	        // Gérer les erreurs liées à la requête SQL
	        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des programmes favoris : " + erreur.getMessage());
	    } 
	    
        // Fermer la connexion à la base de données, indépendamment du succès ou de l'échec
        deconnexionBD();
	    // Retourner la liste des programmes favoris récupérés
	    return programmesFavoris;
	}


    /**
     * Récupère tous les genres disponibles dans la base de données.
     * 
     * @return Une liste d'objets Genre représentant tous les genres disponibles.
     */
    public static ArrayList<Genre> getTousLesGenres() {
        // Initialisation de la liste des genres
        ArrayList<Genre> lesGenres = new ArrayList<>();

        // Variables pour stocker les informations d'un genre
        Genre unGenre;
        int idGenre;
        String nomGenre;

        // Requête SQL pour récupérer tous les genres distincts
        String req = "SELECT DISTINCT * FROM genre";

        try {
            // Établir une connexion à la base de données
            connexionBD();

            // Préparer la requête SQL sans paramètres, car aucune condition n'est nécessaire
            preparedStatement = connexion.prepareStatement(req);
            
            // Exécuter la requête SQL
            rs = preparedStatement.executeQuery();

            // Vérifier s'il y a des résultats
            while (rs.next()) {
                // Récupérer les informations du genre
                idGenre = rs.getInt("idGenre");
                nomGenre = rs.getString("nomGenre");

                // Créer un objet Genre avec les informations récupérées
                unGenre = new Genre(idGenre, nomGenre);

                // Ajouter l'objet Genre à la liste
                lesGenres.add(unGenre);
            }

            // Fermer le ResultSet
            rs.close();
        } catch (SQLException erreur) {
            // Gérer les erreurs liées à la requête SQL
            System.out.println("Erreur lors de la requête SQL pour récupérer les genres : " + erreur.getMessage());
        } 
        
        // Fermer la connexion à la base de données, indépendamment du succès ou de l'échec
        deconnexionBD();
        // Retourner la liste des genres récupérés
        return lesGenres;
    }
 
    /**
     * Récupère tous les programmes d'un genre spécifique avec leurs genres associés.
     * 
     * @param unGenre Le genre pour lequel récupérer les programmes.
     * @return Une liste d'objets Programme correspondant au genre spécifié avec leurs genres associés.
     */
    public static ArrayList<Programme> getTousLesProgrammesParGenre(String unGenre) {
        ArrayList<Programme> programmesParGenre = new ArrayList<>();
        Programme unProgramme;
        int idProgramme;
        String nomProgramme;
        String anneeSortie;
        String description;
        int idActeurPrincipal;
        String idImage;
        String nomImage;
        String lienImage;

        // Requête SQL pour récupérer les programmes d'un genre spécifique avec leurs genres associés
        String req = "SELECT p.*, i.*, g.nomGenre " +
                     "FROM programme p, programme_genre pg, genre g, image i " +
                     "WHERE p.idProgramme = pg.idProgramme " +
                     "AND pg.idGenre = g.idGenre " +
                     "AND p.idImage = i.idImage " +
                     "AND g.nomGenre = ?";

        try {
            // Établir une connexion à la base de données
            connexionBD();

            // Préparer la requête SQL avec des paramètres
            preparedStatement = connexion.prepareStatement(req);
            preparedStatement.setString(1, unGenre);

            // Exécuter la requête SQL
            rs = preparedStatement.executeQuery();

            // Vérifier s'il y a des résultats
            while (rs.next()) {
                // Récupérer les informations du programme
                idProgramme = rs.getInt("idProgramme");
                nomProgramme = rs.getString("nomProgramme");
                anneeSortie = rs.getString("anneeSortie");
                description = rs.getString("description");
                idActeurPrincipal = rs.getInt("idActeurPrincipal");
                idImage = rs.getString("idImage");
                nomImage = rs.getString("nomImage");
                lienImage = rs.getString("lienImage");

                // Récupérer le genre du programme
                String nomGenre = rs.getString("nomGenre");

                // Créer un objet Programme Avec Image avec les informations récupérées
                unProgramme = new Programme(idProgramme, nomProgramme, anneeSortie, description, idActeurPrincipal, idImage, nomImage, lienImage);
                
                // Ajouter le genre au programme
                unProgramme.addGenre(nomGenre);

                // Ajouter l'objet Programme Avec Image à la liste
                programmesParGenre.add(unProgramme);
            }

            // Fermer le ResultSet
            rs.close();
        } catch (SQLException erreur) {
            // Gérer les erreurs liées à la requête SQL
            System.out.println("Erreur lors de la requête SQL pour récupérer les genres : " + erreur.getMessage());
        } 
        // Fermer la connexion à la base de données
        deconnexionBD();

        return programmesParGenre;
    }

    
    /**
     * Cette méthode récupère le nombre de saisons d'une série à partir de son ID de programme.
     *
     * @param idProgramme L'ID du programme (série) pour lequel on veut connaître le nombre de saisons.
     * @return Le nombre de saisons de la série. Retourne -1 en cas d'erreur ou si le programme n'a pas d'information sur les saisons.
     */
    public static int getNombreSaisonsByIdProgramme(int idProgramme) {
        int nombreSaisons = -1; // Valeur par défaut en cas d'erreur ou de programme sans information sur les saisons

        // Requête SQL pour récupérer le nombre de saisons par l'ID du programme
        String req = "SELECT nombreSaisons FROM serie WHERE idProgramme = ?";

        try {
            // Établir une connexion à la base de données
            connexionBD();

            // Préparer la requête SQL avec des paramètres
            preparedStatement = connexion.prepareStatement(req);
            preparedStatement.setInt(1, idProgramme);

            // Exécuter la requête SQL
            rs = preparedStatement.executeQuery();

            // Vérifier s'il y a des résultats
            if (rs.next()) {
                // Récupérer le nombre de saisons
                nombreSaisons = rs.getInt("nombreSaisons");
            }
            // Fermer le ResultSet
            rs.close();
        } catch (SQLException erreur) {
            System.out.println("Erreur lors de la requête SQL pour récupérer le nombre de saisons : " + erreur.getMessage());
        } 
        
        // Assurer la déconnexion de la base de données
        deconnexionBD();
        // Retourner le nombre de saisons
        return nombreSaisons;
    }

	
    /**
     * Cette méthode convertit la durée en minutes en format "0h00".
     *
     * @param dureeEnMinutes La durée en minutes à convertir.
     * @return Une chaîne de caractères représentant la durée au format "0h00".
     */
    public static String convertirDureeEnFormatHeureMinute(int dureeEnMinutes) {
        // Calculer le nombre d'heures en divisant la durée en minutes par 60
        int heures = dureeEnMinutes / 60;

        // Calculer le nombre de minutes restantes après avoir extrait les heures
        int minutes = dureeEnMinutes % 60;

        // Retourner la durée formatée en tant que chaîne de caractères
        return heures + "h" + minutes;
    }


    /**
     * Cette méthode récupère les détails d'un acteur à partir de son ID.
     *
     * @param idActeurPrincipal L'ID de l'acteur dont les détails doivent être récupérés.
     * @return Un objet Acteur contenant les informations sur l'acteur, ou null si l'acteur n'est pas trouvé.
     */
    public static Acteur selectActeurById(int idActeurPrincipal) {
        Acteur unActeur = null; // Initialisez à null, si l'acteur n'est pas trouvé, la méthode renverra null.
        String nomActeur;
        String prenomActeur;

        // Requête SQL pour récupérer les détails de l'acteur par son ID
        String req = "SELECT * FROM acteur WHERE idActeur = ?";

        try {
            // Établir une connexion à la base de données
            connexionBD();

            // Préparer la requête SQL avec des paramètres
            preparedStatement = connexion.prepareStatement(req);
            preparedStatement.setInt(1, idActeurPrincipal);

            // Exécuter la requête SQL
            rs = preparedStatement.executeQuery();

            // Vérifier s'il y a des résultats
            if (rs.next()) {
                // Récupérer les informations de l'acteur
                nomActeur = rs.getString("nomActeur");
                prenomActeur = rs.getString("prenomActeur");

                // Créer un objet Acteur avec les informations récupérées
                unActeur = new Acteur(idActeurPrincipal, nomActeur, prenomActeur);
            }
            // Fermer le ResultSet
            rs.close();
        } catch (SQLException erreur) {
            System.out.println("Erreur lors de la requête SQL pour récupérer l'acteur : " + erreur.getMessage());
        } 
        
        // Assurez-vous de déconnecter la base de données
        deconnexionBD();
        return unActeur;
    }

	

    /**
     * Cette méthode récupère la durée d'un film à partir de l'ID du programme associé.
     *
     * @param idProgramme L'ID du programme dont la durée du film doit être récupérée.
     * @return La durée du film en minutes, ou -1 en cas d'erreur ou si le programme n'a pas d'information sur la durée.
     */
    public static int getDureeFilmByIdProgramme(int idProgramme) {
        int dureeFilm = -1; // Initialisez à -1, si la durée n'est pas trouvée, la méthode renverra -1.

        // Requête SQL pour récupérer la durée du film par l'ID du programme
        String req = "SELECT dureeFilm FROM film WHERE idProgramme = ?";

        try {
            // Établir une connexion à la base de données
            connexionBD();

            // Préparer la requête SQL avec des paramètres
            preparedStatement = connexion.prepareStatement(req);
            preparedStatement.setInt(1, idProgramme);

            // Exécuter la requête SQL
            rs = preparedStatement.executeQuery();

            // Vérifier s'il y a des résultats
            if (rs.next()) {
                // Récupérer la durée du film
                dureeFilm = rs.getInt("dureeFilm");
            }
            // Fermer le ResultSet
            rs.close();
        } catch (SQLException erreur) {
            System.out.println("Erreur lors de la requête SQL pour récupérer la durée du film : " + erreur.getMessage());
        } 
        
        // Assurez-vous de déconnecter la base de données dans le bloc finally
        deconnexionBD();
        return dureeFilm;
    }

	/**
	 * Récupère le nombre total d'acteurs dans la base de données.
	 *
	 * @return Le nombre d'acteurs dans la base de données.
	 */
	public static int getNbActeur() {
	    int count = 0;
	    // requête SQL pour compter le nombre d'acteurs
	    String req = "SELECT COUNT(*) AS nbActeur FROM acteur";
	    try {
		    // Établir une connexion � la base de données
		    connexionBD();
	        // exécuter la requête SQL
	        rs = st.executeQuery(req);

	        // récupérer le nombre d'acteurs à partir du résultat de la requête
	        if (rs.next()) {
	            count = rs.getInt("nbActeur");
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getNbActeur : " + erreur);
	    } finally {
	        // Se déconnecter de la base de données, quelle que soit la situation
	        deconnexionBD();
	    }

	    return count;
	}
	
	/**
	 * Vérifie si un acteur avec le nom et le prénom donnés existe déjà dans la base de données.
	 *
	 * @param nom    Le nom de l'acteur.
	 * @param prenom Le prénom de l'acteur.
	 * @return true si l'acteur existe déjà, false sinon.
	 */
	public static boolean acteurExiste(String nom, String prenom) {
	    // Requête SQL pour vérifier si l'acteur existe déjà
	    String req = "SELECT COUNT(*) AS nbActeur FROM acteur WHERE nomActeur = ? AND prenomActeur = ?";
	    int count = 0;

	    try {
		    // Établir une connexion � la base de données
		    connexionBD();
	        // Préparer la requête SQL avec des paramètres
	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        rs = preparedStatement.executeQuery();

	        // Récupérer le nombre d'acteurs correspondant aux paramètres fournis
	        if (rs.next()) {
	            count = rs.getInt("nbActeur");
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la vérification, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la vérification de l'existence de l'acteur : " + erreur);
	    }

	    // Retourner true si l'acteur existe déjà, false sinon
	    return count > 0;
	}
	
	/**
	 * Vérifie si un utilisateur avec le nom et le prénom donnés existe déjà dans la base de données.
	 *
	 * @param nom    Le nom de l'utilisateur.
	 * @param prenom Le prénom de l'utilisateur.
	 * @return true si l'utilisateur existe déjà, false sinon.
	 */
	public static boolean utilisateurExiste(String nom, String prenom) {
	    // Requête SQL pour vérifier si l'utilisateur existe déjà
	    String req = "SELECT COUNT(*) AS nbUtilisateur FROM utilisateur WHERE nomUtilisateur = ? AND prenomUtilisateur = ?";
	    int count = 0;

	    try {
	        // Établir une connexion à la base de données
	        connexionBD();
	        // Préparer la requête SQL avec des paramètres
	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        rs = preparedStatement.executeQuery();

	        // Récupérer le nombre d'utilisateurs correspondant aux paramètres fournis
	        if (rs.next()) {
	            count = rs.getInt("nbUtilisateur");
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la vérification, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la vérification de l'existence de l'utilisateur : " + erreur);
	    } finally {
	        // Assurez-vous de déconnecter la base de données dans le bloc finally
	        deconnexionBD();
	    }

	    // Retourner true si l'utilisateur existe déjà, false sinon
	    return count > 0;
	}

	
	/**
	 * Ajoute un nouvel acteur avec son nom et son prénom.
	 *
	 * @param nom    Le nom de l'acteur.
	 * @param prenom Le prénom de l'acteur.
	 */
	public static void ajouterActeur(String nom, String prenom) {
	    // Requête SQL préparée pour insérer un nouvel acteur
	    String req = "INSERT INTO Acteur (nomActeur, prenomActeur) VALUES (?, ?)";
	    try {
		    // Établir une connexion � la base de données
		    connexionBD();
	        // Préparer la requête SQL avec des paramètres
	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        preparedStatement.executeUpdate();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de l'insertion, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'acteur : " + erreur);
	    } 
        // Se déconnecter de la base de données, quelle que soit la situation
        deconnexionBD();
	}
		
	/**
	 * Supprime un acteur avec le nom et le prénom donnés.
	 *
	 * @param nom    Le nom de l'acteur.
	 * @param prenom Le prénom de l'acteur.
	 */
	public static void supprimerActeur(String nom, String prenom) {
	    // Requête SQL préparée pour supprimer un acteur
	    String req = "DELETE FROM Acteur WHERE nomActeur = ? AND prenomActeur = ?";
	    try {
		    // Établir une connexion � la base de données
		    connexionBD();
	        // Préparer la requête SQL avec des paramètres
	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        preparedStatement.executeUpdate();
	    } 
	    catch (SQLException erreur) {
	        // En cas d'erreur lors de la suppression, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'acteur : " + erreur);
	    }
	    // Se déconnecter de la base de données
	    deconnexionBD();
	}
	
	/**
	 * Supprime un utilisateur avec le nom et le prénom donnés.
	 *
	 * @param nom    Le nom de l'utilisateur.
	 * @param prenom Le prénom de l'utilisateur.
	 */
	public static void supprimerUtilisateur(String nom, String prenom) {
	    // Requête SQL préparée pour supprimer un utilisateur
	    String req = "DELETE FROM utilisateur WHERE nomUtilisateur = ? AND prenomUtilisateur = ?";
	    try {
	        // Établir une connexion à la base de données
	        connexionBD();
	        // Préparer la requête SQL avec des paramètres
	        preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        preparedStatement.executeUpdate();
	    } 
	    catch (SQLException erreur) {
	        // En cas d'erreur lors de la suppression, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'utilisateur : " + erreur);
	    }
	    // Se déconnecter de la base de données
	    deconnexionBD();
	}

	
	
	/**
	 * Recherche un acteur par son nom et son prénom dans la base de données.
	 *
	 * @param nom    Le nom de l'acteur à rechercher.
	 * @param prenom Le prénom de l'acteur à rechercher.
	 * @return true si l'acteur existe, false sinon.
	 */
	public static boolean rechercherActeur(String nom, String prenom) {
		boolean acteurExiste = false ;
	    // Établir une connexion à la base de données
	    connexionBD();

	    // Requête SQL préparée pour rechercher un acteur
	    String req = "SELECT * FROM acteur WHERE nomActeur = ? AND prenomActeur = ?";

	    try {
	        // Préparer la requête SQL avec des paramètres
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        rs = preparedStatement.executeQuery();

	        // Vérifier si l'acteur existe en vérifiant s'il y a des résultats dans le ResultSet
	        acteurExiste = rs.next();

	        // Fermer le ResultSet
	        rs.close();
	    } 
	    catch (SQLException erreur) {
	        // En cas d'erreur lors de la recherche, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche de l'acteur : " + erreur);
	        
	    }
	    // Se déconnecter de la base de données
	    deconnexionBD();
        return acteurExiste;
	}
	
	/**
	 * Recherche un acteur par son nom et son prénom dans la base de données.
	 *
	 * @param nom    Le nom de l'acteur à rechercher.
	 * @param prenom Le prénom de l'acteur à rechercher.
	 * @return L'ID de l'acteur s'il existe, -1 sinon.
	 */
	public static int getIdActeur(String nom, String prenom) {
	    int idActeur = -1;

	    // Établir une connexion à la base de données
	    connexionBD();

	    // Requête SQL préparée pour rechercher un acteur
	    String req = "SELECT idActeur FROM acteur WHERE nomActeur = ? AND prenomActeur = ?";

	    try {
	        // Préparer la requête SQL avec des paramètres
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, nom);
	        preparedStatement.setString(2, prenom);

	        // Exécuter la requête préparée
	        rs = preparedStatement.executeQuery();

	        // Vérifier si l'acteur existe en vérifiant s'il y a des résultats dans le ResultSet
	        if (rs.next()) {
	            idActeur = rs.getInt("idActeur");
	        }

	        // Fermer le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la recherche, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la recherche de l'acteur : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();
	    return idActeur;
	}
	
	/**
	 * Recherche les acteurs par nom dans la base de données.
	 *
	 * @param nom Le nom de l'acteur à rechercher.
	 */
	public static ArrayList<Acteur> rechercherActeurParNomDynamique(String unNom , String unPrenom) {
	    connexionBD();
	    ArrayList<Acteur> lesActeurs = new ArrayList<Acteur>();
	    Acteur unActeur;
	    int idActeur;
	    String nomActeur;
	    String prenomActeur;

	    // Requête SQL préparée pour rechercher les acteurs par nom
	    String req = "SELECT * FROM acteur WHERE nomActeur LIKE ? AND prenomActeur LIKE ?";

	    try {
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, "%" + unNom + "%"); // Utilisation du joker % pour correspondre à n'importe quelle partie du nom
	        preparedStatement.setString(2, "%" +unPrenom + "%"); // Utilisation du joker % pour correspondre à n'importe quelle partie du prénom
	        // Exécute la requête SQL préparée
	        rs = preparedStatement.executeQuery();

	        // Parcours les résultats de la requête
	        while (rs.next()) {
	            idActeur = rs.getInt("idActeur");
	            nomActeur = rs.getString("nomActeur");
	            prenomActeur = rs.getString("prenomActeur");
	            unActeur = new Acteur(idActeur, nomActeur, prenomActeur);
	            lesActeurs.add(unActeur);
	        }

	        // Ferme le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL rechercherActeurParNomDynamique : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();

	    return lesActeurs;
	}
	
	/**
	 * Recherche les utlisateurs par nom dans la base de données.
	 *
	 * @param nom Le nom de l'utilisateur à rechercher.
	 */
	public static ArrayList<Utilisateur> rechercherUtilisateurParNomDynamique(String unNom , String unPrenom) {
	    connexionBD();
	    ArrayList<Utilisateur> lesUtilisateurs = new ArrayList<Utilisateur>();
	    Utilisateur unUtilisateur;
	    int idUtilisateur;
	    String nomUtilisateur;
	    String prenomUtilisateur;
	    Date dateNaissUtilisateur;
	    String emailUtilisateur;
	    // Requête SQL préparée pour rechercher les acteurs par nom
	    String req = "SELECT * FROM utilisateur WHERE nomUtilisateur LIKE ? AND prenomUtilisateur LIKE ?";

	    try {
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, "%" + unNom + "%"); // Utilisation du joker % pour correspondre à n'importe quelle partie du nom
	        preparedStatement.setString(2, "%" +unPrenom + "%"); // Utilisation du joker % pour correspondre à n'importe quelle partie du prénom
	        // Exécute la requête SQL préparée
	        rs = preparedStatement.executeQuery();

	        // Parcours les résultats de la requête
	        while (rs.next()) {
	    	    idUtilisateur = rs.getInt("idUtilisateur");
	    	    nomUtilisateur = rs.getString("nomUtilisateur");
	    	    prenomUtilisateur = rs.getString("prenomUtilisateur");
	    	    dateNaissUtilisateur = rs.getDate("dateNaissUtilisateur");
	    	    emailUtilisateur = rs.getString("emailUtilisateur");
	            unUtilisateur = new Utilisateur(idUtilisateur , nomUtilisateur , prenomUtilisateur , dateNaissUtilisateur , emailUtilisateur);
	            lesUtilisateurs.add(unUtilisateur);
	        }

	        // Ferme le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL rechercherUtilisateurParNomDynamique : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();

	    return lesUtilisateurs;
	}
	

	public static ArrayList<Programme> rechercherProgrammeParNomDynamique(String unNom) {
	    connexionBD();
	    ArrayList<Programme> lesProgrammes = new ArrayList<Programme>();
	    Programme unProgramme;
	    int idProgramme;
	    String nomProgramme;
	    String anneeSortie;
	    String description;
	    int idActeurPrincipal;
	    String idImage;
	    String nomImage;
	    String lienImage;

	    // Requête SQL préparée pour rechercher les acteurs par nom
	    String req = "SELECT * "
	    		+ "FROM programme , image "
	    		+ "WHERE programme.idImage = image.idImage "
	    		+ "AND nomProgramme LIKE ?";

	    try {
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, "%" + unNom + "%"); // Utilisation du joker % pour correspondre à n'importe quelle partie du nom
	        // Exécute la requête SQL préparée
	        rs = preparedStatement.executeQuery();

	        // Parcours les résultats de la requête
	        while (rs.next()) {
                // Récupérer les informations du programme favori
                idProgramme = rs.getInt("idProgramme");
                nomProgramme = rs.getString("nomProgramme");
                anneeSortie = rs.getString("anneeSortie");
                description = rs.getString("description");
                idActeurPrincipal = rs.getInt("idActeurPrincipal");
                idImage = rs.getString("idImage");
                nomImage = rs.getString("nomImage");
                lienImage = rs.getString("lienImage");
                
                // Créer un objet Programme Avec Image avec les informations récupérées
                unProgramme = new Programme(idProgramme, nomProgramme, anneeSortie, description, idActeurPrincipal, idImage, nomImage, lienImage);
                lesProgrammes.add(unProgramme);
	        }

	        // Ferme le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getLesActeur : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();

	    return lesProgrammes;
	}
	
	/**
	 * Recherche les logs d'utilisateurs par ID dans la base de données.
	 *
	 * @param unID L'id de l'utilisateur à rechercher.
	 * @return lesLogs Une liste de logs avec l'ID de l'utilisateur associé.
	 */
	public static HashMap<Integer , Log> rechercherLogParIPDynamique(String unID) {
	    connexionBD();
	    HashMap<Integer , Log> lesLogs = new HashMap<>();
	    Log unLog;
	    int idLog;
	    int idUtilisateur ;
	    Timestamp dateLog ;
	    String ipUtilisateur ;

	    // Requête SQL préparée pour rechercher des logs par ID d'utilisateur
	    String req = "SELECT * FROM log WHERE idUtilisateur LIKE ?";

	    try {
	    	preparedStatement = connexion.prepareStatement(req);
	        preparedStatement.setString(1, "%" + unID + "%"); // Utilisation du  % pour correspondre à n'importe quelle partie de l'ID
	        // Exécute la requête SQL préparée
	        rs = preparedStatement.executeQuery();

	        // Parcours les résultats de la requête
	        while (rs.next()) {
	            idLog = rs.getInt("idLog");
	            idUtilisateur = rs.getInt("idUtilisateur");
	            dateLog = rs.getTimestamp("dateLog");
	            ipUtilisateur = rs.getString("ipUtilisateur");
	            unLog = new Log(idLog , idUtilisateur , dateLog , ipUtilisateur);
	            lesLogs.put(idLog, unLog);
	        }

	        // Ferme le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getLesLogs : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();

	    return lesLogs;
	}
	
	/**
	 * Récupère la liste de tous les acteurs depuis la base de données.
	 *
	 * @return Une liste d'objets Acteur contenant les informations sur les acteurs.
	 */
	public static ArrayList<Acteur> getLesActeurs() {
	    connexionBD();
	    ArrayList<Acteur> lesActeurs = new ArrayList<Acteur>();
	    Acteur unActeur;
	    int idActeur;
	    String nomActeur;
	    String prenomActeur;

	    // Requête SQL pour récupérer tous les acteurs
	    String req = "SELECT * FROM acteur";

	    try {
	        // Exécute la requête SQL
	        rs = st.executeQuery(req);

	        // Parcours les résultats de la requête
	        while (rs.next()) {
	            idActeur = rs.getInt("idActeur");
	            nomActeur = rs.getString("nomActeur");
	            prenomActeur = rs.getString("prenomActeur");
	            unActeur = new Acteur(idActeur, nomActeur, prenomActeur);
	            lesActeurs.add(unActeur);
	        }

	        // Ferme le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getLesActeur : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();

	    return lesActeurs;
	}
	
	/**
	 * Récupère la liste de tous les utilisateurs depuis la base de données.
	 *
	 * @return Une liste d'objets Utilisateur contenant les informations sur les utilisateurs.
	 */
	public static ArrayList<Utilisateur> getLesUtilisateurs() {
	    connexionBD();
	    ArrayList<Utilisateur> lesUtilisateurs = new ArrayList<Utilisateur>();
	    Utilisateur unUtilisateur;
	    int idUtilisateur;
	    String nomUtilisateur;
	    String prenomUtilisateur;
	    Date dateNaissUtilisateur;
	    String emailUtilisateur;

	    // Requête SQL pour récupérer tous les utilisateurs
	    String req = "SELECT * FROM utilisateur";

	    try {
	        // Exécute la requête SQL
	        rs = st.executeQuery(req);

	        // Parcours les résultats de la requête
	        while (rs.next()) {
	    	    idUtilisateur = rs.getInt("idUtilisateur");
	    	    nomUtilisateur = rs.getString("nomUtilisateur");
	    	    prenomUtilisateur = rs.getString("prenomUtilisateur");
	    	    dateNaissUtilisateur = rs.getDate("dateNaissUtilisateur");
	    	    emailUtilisateur = rs.getString("emailUtilisateur");
	            unUtilisateur = new Utilisateur(idUtilisateur , nomUtilisateur , prenomUtilisateur , dateNaissUtilisateur , emailUtilisateur);
	            lesUtilisateurs.add(unUtilisateur);
	        }

	        // Ferme le ResultSet
	        rs.close();
	    } catch (SQLException erreur) {
	        // En cas d'erreur lors de la requête SQL, afficher un message d'erreur
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getLesUtilisateurs : " + erreur);
	    } 
	    // Se déconnecter de la base de données
	    deconnexionBD();
	    return lesUtilisateurs;
	}

	/**
	 * Récupère la liste de tous les acteurs depuis la base de données et les affiche sous forme de chaîne de caractères.
	 *
	 * @return Une chaîne de caractères contenant la liste des acteurs.
	 */
	public static String afficherTousLesActeur() {
	    String rep = "";
	    ArrayList<Acteur> lesActeurs = getLesActeurs();

	    // Parcourir la liste des acteurs et les ajouter à la chaîne de caractères de rep
	    for (Acteur unActeur : lesActeurs) {
	        rep = rep + unActeur.afficher();
	    }

	    return rep;
	}

	/**
	 * Récupère le prénom de l'utilisateur associé à l'e-mail spécifiée depuis la base de données.
	 *
	 * @param unEmail L'e-mail de l'utilisateur dont on souhaite récupérer le prénom.
	 * @return Le prénom de l'utilisateur ou null s'il n'existe pas dans la base de données.
	 */
	
	public static String getPrenomVerif(String unEmail) {
	    String prenom = null;
	    try {
	        connexionBD();
	        preparedStatement = connexion.prepareStatement("SELECT prenomUtilisateur FROM utilisateur WHERE emailUtilisateur = ?");
	        preparedStatement.setString(1, unEmail);
	        ResultSet rs = preparedStatement.executeQuery();

	        if (rs.next()) {
	            // Si la requête a retourné au moins une ligne, récupération du prénom
	            prenom = rs.getString("prenomUtilisateur");
	        }
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getPrenomVerif : " + erreur);
	    }
	    deconnexionBD();
	    return prenom;
	}
	
	/**
	 * Récupère le nom complet de l'acteur associé à l'identifiant spécifié depuis la base de données.
	 * 
	 * Cette méthode permet de déterminer si l'acteur est bien pr�sent dans la base de données.
	 *
	 * @param unId L'identifiant de l'acteur dont on souhaite récupérer le nom.
	 * @return Le nom complet de l'acteur (nom et prénom) ou null si l'acteur n'existe pas dans la base de données.
	 */
	public static String getNom(String unId) {
	    String nomActeur = null;
	    String prenomActeur = null;
	    try {
	        connexionBD();
	        preparedStatement = connexion.prepareStatement("SELECT nomActeur, prenomActeur FROM acteur WHERE idActeur = ?");
	        preparedStatement.setString(1, unId);
	        ResultSet rs = preparedStatement.executeQuery();

	        if (rs.next()) {
	            // Si la requête a retourné au moins une ligne, récupération du nom et le prénom de l'acteur
	            nomActeur = rs.getString("nomActeur");
	            prenomActeur = rs.getString("prenomActeur");
	        }
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL getNom : " + erreur);
	    }
	    deconnexionBD();
	    return nomActeur + " " + prenomActeur;
	}
	
	/**
	 * Insère un nouvel utilisateur dans la base de données.
	 *
	 * @param unNom             Le nom de l'utilisateur.
	 * @param unPrenom          Le prénom de l'utilisateur.
	 * @param uneDateNaissance  La date de naissance de l'utilisateur (au format "YYYY-MM-DD").
	 * @param unEmail           L'e-mail de l'utilisateur.
	 * @param unMdp             Le mot de passe de l'utilisateur.
	 * @return true si l'insertion a réussi, false en cas d'erreur.
	 */
	public static boolean insertInto(String unNom, String unPrenom, String uneDateNaissance, String unEmail, String unMdp) {
	    boolean rep = false;
	    connexionBD();
	    try {
	        // Mettre en majuscule la premi�re lettre du nom et du prénom, et construire le login
	        unNom = unNom.substring(0, 1).toUpperCase() + unNom.substring(1).toLowerCase();
	        unPrenom = unPrenom.substring(0, 1).toUpperCase() + unPrenom.substring(1).toLowerCase();
	        String resultat = unPrenom.toLowerCase().substring(0, 1) + unNom.toLowerCase();
	        preparedStatement = connexion.prepareStatement("INSERT INTO utilisateur (nomUtilisateur, prenomUtilisateur, dateNaissUtilisateur, emailUtilisateur, loginUtilisateur, mdpUtilisateur) VALUES (?, ?, ?, ?, ?, ?)");
	        preparedStatement.setString(1, unNom);
	        preparedStatement.setString(2, unPrenom);
	        preparedStatement.setString(3, uneDateNaissance);
	        preparedStatement.setString(4, unEmail);
	        preparedStatement.setString(5, resultat);
	        preparedStatement.setString(6, unMdp);
	        preparedStatement.executeUpdate();
	        rep = true;
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Erreur lors de la requête SQL insertInto : " + erreur);
	    }
	    deconnexionBD();
	    return rep;
	}
	
	/**
	 * Vérifie si un utilisateur avec l'e-mail spécifiée existe dans la base de données.
	 *
	 * @param unEmail L'e-mail � vérifier.
	 * @return true si un utilisateur avec cet e-mail existe, sinon false.
	 */
	public static boolean verifPersonneViaEmailBoolean(String unEmail) {
	    boolean rep = false;
	    connexionBD();
	    try {
	        preparedStatement = connexion.prepareStatement("SELECT * FROM utilisateur WHERE emailUtilisateur = ? ;");
	        preparedStatement.setString(1, unEmail);
	        ResultSet rs = preparedStatement.executeQuery();
	        rep = rs.next();
	        if(rep) {
	        	rep = true ;
	        }
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Une erreur est survenue dans la requête SQL verifPersonneViaEmail : " + erreur);
	    }
	    deconnexionBD();
	    return rep;
	}
		
	/**
	 * Vérifie si un utilisateur avec l'e-mail spécifiée existe dans la base de données.
	 * 
	 * Cette méthode permet de déterminer si l'e-mail existe bien et envoie toutes les informations de l'utilisateur relié à cet e-mail.
	 *
	 * @param unEmail L'e-mail à vérifier.
	 * @return true si un utilisateur avec cet e-mail existe, sinon false.
	 */
	public static void verifPersonneViaEmail(String unEmail) {
	    boolean rep = false;
	    String email = "";
	    connexionBD();
	    try {
	        preparedStatement = connexion.prepareStatement("SELECT * FROM utilisateur WHERE emailUtilisateur = ? ;");
	        preparedStatement.setString(1, unEmail);
	        ResultSet rs = preparedStatement.executeQuery();
	        rep = rs.next();
	        email = rs.getString("emailUtilisateur");
	        if(rep) {
	        	JOptionPane.showMessageDialog(null, "Utilisateur trouvé !\n" + Modele.infoPersonneViaEmail(email));
	        }
	        else {
	        	JOptionPane.showMessageDialog(null, "Aucun utilisateur possède cet e-mail.");
	        }
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Une erreur est survenue dans la requête SQL verifPersonneViaEmail : " + erreur);
	    }
	    deconnexionBD();
	}

	/**
	 * Récupère les informations d'un utilisateur en utilisant son e-mail.
	 * 
	 * Cette méthode permet de déterminer si l'utilisateur existe bien dans la base de données avec son e-mail.
	 *
	 * @param unEmail L'e-mail de l'utilisateur.
	 * @return Une chaîne de caractères contenant les informations de l'utilisateur ou une chaîne vide si aucun utilisateur correspondant n'est trouvé.
	 */
	public static String infoPersonneViaEmail(String unEmail) {
	    int id = 0;
	    String rep = "";
	    String nom = "";
	    String prenom = "";
	    Date dateNaiss = null;
	    String email = "";
	    connexionBD();
	    try {
	        preparedStatement = connexion.prepareStatement("SELECT * FROM utilisateur WHERE emailUtilisateur = ? ;");
	        preparedStatement.setString(1, unEmail);
	        ResultSet rs = preparedStatement.executeQuery();
	        if (rs.next()) {
	            id = rs.getInt("idUtilisateur");
	            nom = rs.getString("nomUtilisateur");
	            prenom = rs.getString("prenomUtilisateur");
	            dateNaiss = rs.getDate("dateNaissUtilisateur");
	            email = rs.getString("emailUtilisateur");
	            Utilisateur unUtilisateur = new Utilisateur(id, nom, prenom, dateNaiss, email);
	            rep = unUtilisateur.afficher();
	        }
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Une erreur est survenue dans la requête SQL infoPersonneViaEmail : " + erreur);
	    }
	    deconnexionBD();
	    return rep;
	}
		
	/**
	 * Supprime un utilisateur de la base de données en utilisant son e-mail.
	 * 
	 * Cette méthode permet de déterminer si d'abord, l'utilisateur existe. Si l'utilisateur existe, l'utilisateur est supprimé.
	 *
	 * @param unEmail L'e-mail de l'utilisateur à supprimer.
	 * @return true si l'utilisateur a été supprimé avec succès, sinon false.
	 */
	public static boolean supprimerUtilisateur(String unEmail) {
	    boolean rep = false;
	    connexionBD();
	    try {
	        // Vérifie d'abord si l'utilisateur existe
	        preparedStatement = connexion.prepareStatement("SELECT * FROM utilisateur WHERE emailUtilisateur = ?;");
	        preparedStatement.setString(1, unEmail);
	        ResultSet rs = preparedStatement.executeQuery();
	        
	        if (rs.next()) {
	            // L'utilisateur existe, supprime l'utilisateur
	            preparedStatement = connexion.prepareStatement("DELETE FROM utilisateur WHERE emailUtilisateur = ?;");
	            preparedStatement.setString(1, unEmail);
	            int ligne = preparedStatement.executeUpdate();
	            
	            if (ligne > 0) {
	            	JOptionPane.showMessageDialog(null, "L'utilisateur a bien été supprimé de la base de données.");
	                rep = true;
	            }
	            else {
					JOptionPane.showMessageDialog(null, "Aucun utilisateur possède cette e-mail.");
	            }
	        }
	    } catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Une erreur est survenue dans la requête SQL supprimerUtilisateur : " + erreur);
	    }
	    deconnexionBD();
	    return rep;
	}

	/**
	 * Récupère le lien de l'image associée à un identifiant d'image spécifié.
	 * 
	 * Cette méthode permet de déterminer si l'image existe bien dans la base de données.
	 *
	 * @param uneImage L'identifiant de l'image pour laquelle récupérer le lien.
	 * @return Le lien de l'image s'il est trouvé, sinon une chaîne vide.
	 */
	public static String getUnePhoto(int uneImage) {
	    String rep = "";
	    connexionBD();
	    try {				
	        preparedStatement = connexion.prepareStatement("SELECT lienImage FROM image WHERE idImage = ?;");
	        preparedStatement.setInt(1, uneImage);
	        ResultSet rs = preparedStatement.executeQuery();
	        if(rs.next()) {
	            rep = rs.getString("lienImage");
	        }
	    }
	    catch (SQLException erreur) {
	        JOptionPane.showMessageDialog(null, "Une erreur est survenue dans la requête SQL getUnePhoto : " + erreur);
	    }	  
	    deconnexionBD();
	    return rep;
	}
	
	/**
	 * Vérifie si un e-mail est valide en utilisant une expression régulière et en vérifiant le nombre de points consécutifs, le nombre de '@' ainsi que la longueur les caractères.
	 * 
	 *
	 * @param email L'e-mail à valider.
	 * @return true si l'e-mail est valide, sinon false.
	 */
	public static boolean isEmailValid(String email) {
	    boolean rep = false;

	    // D�finir une expression régulière pour valider l'e-mail
	    String regex = "^[^@\\s]+@[^@\\s]+(\\.[^.\\s]+)+$";

	    // Créer un objet Pattern pour l'expression régulière
	    Pattern pattern = Pattern.compile(regex);

	    // Créer un objet Matcher pour faire correspondre l'e-mail � l'expression régulière
	    Matcher matcher = pattern.matcher(email);

	    int caractere = 0;  // Compteur pour les points consécutifs

	    for (int i = 0; i < email.length(); i++) {
	        char c = email.charAt(i);

	        if (c == '.') {
	            caractere++;

	            // Si plus d'un point consécutif est d�tect�, renvoyer false
	            if (caractere > 1) {
	                return false;
	            }
	        } else {
	            caractere = 0;  // Réinitialise le compteur pour les points consécutifs
	        }

	        if (c == '@') {
	            caractere = 0;  // Réinitialise le compteur s'il y a un "@" dans l'e-mail
	        }
	    }

	    // Vérifie si l'e-mail correspond � l'expression régulière et qu'il n'y a qu'un "@" dans l'e-mail
	    if (matcher.matches() && email.indexOf('@') == email.lastIndexOf('@')) {
	        // L'e-mail est valide
	        rep = true;
	    } else {
	        // L'e-mail est invalide
	        rep = false;
	    }

	    return rep;
	}

	/**
	 * Vérifie si un mot de passe est suffisamment fort en suivant certains critères.
	 * 
	 * Cette méthode permet de déterminer si le mot de passe contient 8 caractères au minimum, au moins un chiffre et au moins un caractère spécial.
	 *
	 * @param password Le mot de passe � vérifier.
	 * @return true si le mot de passe est suffisamment fort, sinon false.
	 */
	public static boolean isStrongPassword(VueInscription uneVueInscription , String password) {
		
	    boolean rep = false;
	    VueInscription inscription = uneVueInscription ;	    
	   
	    // Si le mot de passe est égal ou supérieur à 8 caractères
	    if (password.length() >= 8) {
	        // Si le mot de passe contient un chiffre
	        if (Pattern.compile("[0-9]").matcher(password).find()) {
	            // Si le mot de passe contient un caractère spécial
	            if (Pattern.compile("[!@#$%^&*()_+\\[\\]{};':\"\\\\|,.<>/?-]").matcher(password).find()) {
	                rep = true;
	            } else {
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins un caractère spécial.");
	                
	            }
	        } else {
	            // Si le mot de passe contient un caractère spécial
	            if (Pattern.compile("[!@#$%^&*()_+\\[\\]{};':\"\\\\|,.<>/?-]").matcher(password).find()) {
	                // Le mot de passe ne contient pas de chiffre
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins un chiffre.");
	            } else {
	                // Le mot de passe ne contient ni de chiffre ni de caractère spécial
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins un chiffre et au moins un caractère spécial.");
	            }
	        }
	    } else {
	        // Le mot de passe est inférieur à 8 caractères
	        // Si le mot de passe contient un chiffre
	        if (Pattern.compile("[0-9]").matcher(password).find()) {
	            // Si le mot de passe contient un caractère spécial
	            if (Pattern.compile("[!@#$%^&*()_+\\[\\]{};':\"\\\\|,.<>/?-]").matcher(password).find()) {
	                // Le mot de passe est inférieur à 8 caractères
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins 8 caractères.");
	            } 
	            else {
	                // Le mot de passe est inférieur à 8 caractères et n'a pas de caractère spécial
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins 8 caractères et au moins un caractère spécial.");
	                
	            }
	        } else {
	            // Si le mot de passe contient un caractère spécial
	            if (Pattern.compile("[!@#$%^&*()_+\\[\\]{};':\"\\\\|,.<>/?-]").matcher(password).find()) {
	                // Le mot de passe est inférieur à 8 caractères et ne contient pas de chiffre
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins 8 caractères et au moins un chiffre.");
	            } else {
	                // Le mot de passe est inférieur à 8 caractères et ne contient ni de chiffre ni de caractère spécial
	                inscription.getInscriptionStringMdp().setText("Le mot de passe doit contenir au moins 8 caractères, au moins un chiffre et au moins un caractère spécial.");
	            }
	        }
	    }
	    return rep;
	}
			
	/**
	 * Vérifie si le nom et le prénom sont valides en suivant certains critères.
	 * 
	 * Cette méthode permet de déterminer si le nom et le prénom ne contiennent pas de chiffres, de caractères non-autorisés et ne sont pas vides ou avec 1
	 * seul caractère.
	 *
	 * @param unNom Le nom à vérifier.
	 * @param unPrenom Le prénom à vérifier.
	 * @return true si le nom et le prénom sont valides, sinon false.
	 */
	public static boolean verifNomPrenom(String unNom, String unPrenom) {
	    boolean rep = false;  // Initialisation de la réponse (par d�faut, considérée comme incorrecte).
	    String champsIncorrects = "";  // Variable pour stocker les noms des champs incorrects.

	    // vérification du nom
	    if (unNom.length() <= 1) {
	        champsIncorrects += "Nom, ";
	    } else if (Pattern.compile("[0-9]").matcher(unNom).find() || Pattern.compile("[^a-zA-Zéèêëàâäôöûüç]").matcher(unNom).find()) {
	        champsIncorrects += "Nom, ";
	    }

	    // vérification du prénom
	    if (unPrenom.length() <= 1) {
	        champsIncorrects += "prénom, ";
	    } else if (Pattern.compile("[0-9]").matcher(unPrenom).find() || Pattern.compile("[^a-zA-Zéèêëàâäôöûüç]").matcher(unPrenom).find()) {
	        champsIncorrects += "prénom, ";
	    }

	    // Supprimer la virgule et l'espace finaux, le cas échéant
	    champsIncorrects = champsIncorrects.trim();
	    if (champsIncorrects.endsWith(",")) {
	        champsIncorrects = champsIncorrects.substring(0, champsIncorrects.length() - 1);
	    }

	    // Affichage du message d'erreur si des champs sont incorrects, sinon, la réponse est correcte.
	    if (!champsIncorrects.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Champ " + champsIncorrects.toLowerCase() + " possède des caractères spéciaux non autorisés ou sont trop courts.");
	    } else {
	        rep = true;  // Les deux champs sont corrects.
	    }

	    return rep;  // Renvoie la réponse.
	}
	
	/**
	 * Vérifie si le nom est valide en suivant certains critères.
	 * 
	 * Cette méthode permet de déterminer si le nom ne contient pas de chiffres, de caractères non-autorisés et n'est pas vide ou avec 1 seul caractère.
	 *
	 * @param unNom Le nom à vérifier.
	 * @return true si le nom est valide, sinon false.
	 */
	public static boolean verifNom(String unNom) {
	    boolean rep = false;  // Initialisation de la réponse (par d�faut, considérée comme incorrecte).
	    String champsIncorrects = "";  // Variable pour stocker les noms des champs incorrects.

	    // vérification du nom
	    if (unNom.length() <= 1) {
	        champsIncorrects += "Nom ";
	    } else if (Pattern.compile("[0-9]").matcher(unNom).find() || Pattern.compile("[^a-zA-ZéèêëàâäôöûüçáéíóúÁÉÍÓÚ]").matcher(unNom).find()) {
	        champsIncorrects += "Nom ";
	    }

	    // Affichage du message d'erreur si des champs sont incorrects, sinon, la réponse est correcte.
	    if (!champsIncorrects.isEmpty()) {
	    } else {
	        rep = true;  // Le nom est correct.
	    }

	    return rep;  // Renvoie la réponse.
	}
	
	/**
	 * Vérifie si le prénom est valide en suivant certains critères.
	 * 
	 * Cette méthode permet de déterminer si le prénom ne contient pas de chiffres, de caractères non-autorisés et n'est pas vide ou avec 1 seul caractère.
	 *
	 * @param unPrenom Le nom à vérifier.
	 * @return true si le prénom est valide, sinon false.
	 */
	public static boolean verifPrenom(String unPrenom) {
	    boolean rep = false;  // Initialisation de la réponse (par d�faut, considérée comme incorrecte).
	    String champsIncorrects = "";  // Variable pour stocker les noms des champs incorrects.

	    // vérification du nom
	    if (unPrenom.length() <= 1) {
	        champsIncorrects += "Nom ";
	    } else if (Pattern.compile("[0-9]").matcher(unPrenom).find() || Pattern.compile("[^a-zA-ZéèêëàâäôöûüçáéíóúÁÉÍÓÚ]").matcher(unPrenom).find()) {
	        champsIncorrects += "Nom ";
	    }

	    // Affichage du message d'erreur si des champs sont incorrects, sinon, la réponse est correcte.
	    if (!champsIncorrects.isEmpty()) {
	    } else {
	        rep = true;  // Le prénom est correct.
	    }

	    return rep;  // Renvoie la réponse.
	}
	
	/**
	 * Vérifie si une chaîne de caractères spécifiée n'est pas vide.
	 *
	 * Cette méthode permet de déterminer si une chaîne de caractères (dans ce cas, un e-mail) est vide ou non.
	 * Une chaîne est considérée comme vide si elle est nulle ou si elle ne contient que des espaces.
	 *
	 * @param unEmail La chaîne de caractères (e-mail) à vérifier.
	 * @return true si la chaîne n'est pas vide, sinon false.
	 */
	public static boolean estPasVide(String unEmail) {
	    boolean nonVide = false; // Variable pour stocker le résultat de la vérification

	    if (unEmail.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Veuillez remplir le champ Email.");
	    } else {
	        nonVide = true;
	    }

	    return nonVide;
	}
	
	/**
	 * Vérifie si les chaînes de caractères spécifiées ne sont pas vides.
	 *
	 * Une chaîne est considérée comme vide si elle est nulle ou si elle ne contient que des espaces.
	 *
	 * @param unEmail La chaîne de caractères de l'e-mail � vérifier.
	 * @param unMdp La chaîne de caractères du mot de passe � vérifier.
	 * @return true si les deux chaînes ne sont pas vides, sinon false.
	 */
	public static boolean estPasVide(String unEmail, String unMdp) {
	    boolean nonVide = false; // Variable pour stocker le résultat de la vérification

	    if (unEmail.isEmpty() || unMdp.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Veuillez remplir tous les champs.");
	    } else {
	        nonVide = true;
	    }

	    return nonVide;
	}

	
	/**
	 * Vérifie si les chaînes de caractères spécifiés pour le nom, le prénom, l'e-mail, le mot de passe et la confirmation de mot de passe ne sont pas vides.
	 *
	 * Une chaîne est considérée comme vide si elle est nulle ou si elle ne contient que des espaces.
	 *
	 * @param unNom La chaîne de caractères du nom à vérifier.
	 * @param unPrenom La chaîne de caractères du prénom à vérifier.
	 * @param unEmail La chaîne de caractères de l'e-mail à vérifier.
	 * @param unMdp La chaîne de caractères du mot de passe à vérifier.
	 * @param unConfirmeMdp La chaîne de caractères de la confirmation du mot de passe � vérifier.
	 * @return true si toutes les chaînes ne sont pas vides, sinon false.
	 */
	public static boolean estPasVide(String unNom, String unPrenom, String unEmail, String unMdp, String unConfirmeMdp) {
	    boolean nonVide = false; // Variable pour stocker le résultat de la vérification

	    if (unNom.isEmpty() || unPrenom.isEmpty() || unEmail.isEmpty() || unMdp.isEmpty() || unConfirmeMdp.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Veuillez remplir tous les champs.");
	    } else {
	        nonVide = true;
	    }

	    return nonVide;
	}

	
	/**
	 * Change la casse du premier caractère d'une chaîne de caractères pour qu'il soit en majuscule suivi de caractères en minuscules.
	 *
	 * @param unNom La chaîne de caractères à traiter.
	 * @return La chaine de caractères avec le premier caractère en majuscule et les autres en minuscules.
	 */
	public static String changerPremiereLettre(String unString) {
	    return unString.substring(0, 1).toUpperCase() + unString.substring(1).toLowerCase();
	}
	
	/**
	 * Vérifie si deux chaînes de caractères représentant des mots de passes correspondent entre eux.
	 *
	 * @param unMdp Le mot de passe à vérifier.
	 * @param unConfirmeMdp La confirmation de mot de passe à vérifier.
	 * @return true si les deux mots de passe correspondent, sinon false.
	 */
	public static boolean correspondMotDePasse(VueInscription uneVueInscription , String unMdp, String unConfirmeMdp) {
		
	    boolean correspondent = false;
	    VueInscription inscription = uneVueInscription ;

		    if (!unMdp.equals(unConfirmeMdp)) {
		        inscription.getInscriptionStringMdp().setText("Les mots de passe ne correspondent pas.");
		        inscription.getInscriptionStringMdp().setForeground(Color.RED);
		    } 
		    else {
		        correspondent = true;
		    }
	  
	    return correspondent;
	}

}

