package Vue;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class VueAfficherUtilisateur extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Font mainFont ;

    // Panel Admin
    private JPanel adminMainPanel;
    private JPanel lesBoutons ;
    private JPanel lesChamps ;

	private JButton afficherUtilisateurBtnRechercher ;
	private JButton afficherUtilisateurBtnSupprimer ;
	private JButton afficherUtilisateurBtnQuitter ;
	
	private JTextField unJtfNomUtilisateur ;
	private JTextField unJtfPrenomUtilisateur ;
	private JLabel uneRecherche;
	
    private String[] nomColonnes ;
    private DefaultTableModel modeleTable ;
	
	private JLabel unNomUtilisateur ;
	private JLabel unPrenomUtilisateur ;
	
	private JTable unJTable ;
	private JScrollPane unJScrollPane ;
	private DefaultTableCellRenderer cellRenderer ;
	
	private boolean recherche ;
	private boolean ajouter ;
	private boolean supprimer ;
	
	public VueAfficherUtilisateur() {
		
        // Initialisation de la partie Admin
		this.adminMainPanel = new JPanel();
		this.lesBoutons = new JPanel();
		this.lesChamps = new JPanel();
		
		this.recherche = false ;
		this.ajouter = false ;
		this.supprimer = false ;
		
		this.nomColonnes = new String[]{"ID", "Nom", "Prénom" , "Date de naissance" , "Adresse mail"};
		this.modeleTable = new DefaultTableModel(this.nomColonnes , 0);
		this.unJTable = new JTable();
	    this.unJScrollPane = new JScrollPane();
        this.cellRenderer = new DefaultTableCellRenderer() {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                // Changer la couleur de fond des cellules
                component.setBackground(Color.GRAY);
                component.setForeground(Color.WHITE);

                return component;
            }
        };
        this.unJTable.setDefaultRenderer(Object.class, cellRenderer);
	    
		this.afficherUtilisateurBtnRechercher = new JButton("Rechercher");
		this.afficherUtilisateurBtnSupprimer = new JButton("Supprimer");
		this.afficherUtilisateurBtnQuitter = new JButton("Quitter");
		
		this.unJtfNomUtilisateur = new JTextField(20);
		this.unJtfPrenomUtilisateur = new JTextField(20);
		
		this.unPrenomUtilisateur = new JLabel("Prénom : ");
		this.unNomUtilisateur = new JLabel("Nom : ");
		this.uneRecherche = new JLabel("");
			
	    // Styler pour Admin
        this.adminMainPanel.setLayout(new GridLayout(0 , 1));
        this.lesBoutons.setLayout(new FlowLayout());
        this.lesChamps.setLayout(new FlowLayout());
	    this.adminMainPanel.setBackground(Color.DARK_GRAY);
		
		this.afficherUtilisateurBtnRechercher.setBackground(Color.GRAY);
		this.afficherUtilisateurBtnSupprimer.setBackground(Color.GRAY);
		this.afficherUtilisateurBtnQuitter.setBackground(Color.GRAY);
		this.unPrenomUtilisateur.setForeground(Color.WHITE);
		this.unNomUtilisateur.setForeground(Color.WHITE);
		this.uneRecherche.setForeground(Color.RED);
		this.lesBoutons.setBackground(Color.DARK_GRAY);
		this.lesChamps.setBackground(Color.DARK_GRAY);

		
	    this.afficherUtilisateurBtnRechercher.setForeground(Color.WHITE);
	    this.afficherUtilisateurBtnRechercher.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.afficherUtilisateurBtnSupprimer.setForeground(Color.WHITE);
	    this.afficherUtilisateurBtnSupprimer.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.afficherUtilisateurBtnQuitter.setForeground(Color.WHITE);
	    this.afficherUtilisateurBtnQuitter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    
	    
	    this.lesBoutons.add(this.afficherUtilisateurBtnSupprimer);
	    this.lesBoutons.add(this.afficherUtilisateurBtnRechercher);
	    this.lesBoutons.add(this.afficherUtilisateurBtnQuitter);
	    
	    this.lesChamps.add(this.unNomUtilisateur);
	    this.lesChamps.add(this.unJtfNomUtilisateur);
	    this.lesChamps.add(this.unPrenomUtilisateur);
	    this.lesChamps.add(this.unJtfPrenomUtilisateur);
	    this.lesChamps.add(this.uneRecherche);
	    this.uneRecherche.setVisible(false);
	    	    
        // Ajout des composants pour Admin
		this.adminMainPanel.add(this.lesBoutons);
		this.adminMainPanel.add(this.lesChamps);
		this.adminMainPanel.add(this.unJScrollPane);
			
	}
	
	public JLabel getUneRecherche() {
		return uneRecherche;
	}

	public boolean isRecherche() {
		return recherche;
	}

	public void setUneRecherche(JLabel uneRecherche) {
		this.uneRecherche = uneRecherche;
	}

	public void setRecherche(boolean recherche) {
		this.recherche = recherche;
	}

	public boolean getAfficherUtilisateurRecherche() {
		return recherche;
	}

	public void setAfficherUtilisateurRecherche(boolean recherche) {
		this.recherche = recherche;
	}

	public JPanel getVueAfficherUtilisateur() {
		return adminMainPanel;
	}
	
	public DefaultTableModel getModeleTable() {
		return modeleTable ;
	}

	public JTable getUnJTable() {
		return unJTable;
	}

	public JScrollPane getUnJScrollPane() {
		return unJScrollPane;
	}

	public void setModeleTable(DefaultTableModel unModeleTableau) {
		this.modeleTable = unModeleTableau;
	}

	public void setUnJTable(JTable unJTable) {
		this.unJTable = unJTable;
	}

	public void setUnJScrollPane(JScrollPane unJScrollPane) {
		this.unJScrollPane = unJScrollPane;
	}

	public Font getMainFont() {
		return mainFont;
	}

	public void setMainFont(Font mainFont) {
		this.mainFont = mainFont;
	}

	public void setAdminMainPanel(JPanel adminMainPanel) {
		this.adminMainPanel = adminMainPanel;
	}	

	public JButton getAfficherUtilisateurBtnQuitter() {
		return afficherUtilisateurBtnQuitter;
	}

	public void setAfficherUtilisateurBtnQuitter(JButton afficherUtilisateurBtnQuitter) {
		this.afficherUtilisateurBtnQuitter = afficherUtilisateurBtnQuitter;
	}

	public JPanel getLesBoutons() {
		return lesBoutons;
	}

	public JPanel getLesChamps() {
		return lesChamps;
	}


	public JButton getAfficherUtilisateurBtnSupprimer() {
		return afficherUtilisateurBtnSupprimer;
	}

	public JTextField getUnJtfNomUtilisateur() {
		return unJtfNomUtilisateur;
	}

	public JTextField getUnJtfPrenomUtilisateur() {
		return unJtfPrenomUtilisateur;
	}

	public JLabel getUnNomUtilisateur() {
		return unNomUtilisateur;
	}

	public JLabel getUnPrenomUtilisateur() {
		return unPrenomUtilisateur;
	}

	public void setLesBoutons(JPanel lesBoutons) {
		this.lesBoutons = lesBoutons;
	}

	public void setLesChamps(JPanel lesChamps) {
		this.lesChamps = lesChamps;
	}


	public void setAfficherUtilisateurBtnSupprimer(JButton afficherUtilisateurBtnSupprimer) {
		this.afficherUtilisateurBtnSupprimer = afficherUtilisateurBtnSupprimer;
	}

	public void setUnJtfNomUtilisateur(JTextField unJtfNomUtilisateur) {
		this.unJtfNomUtilisateur = unJtfNomUtilisateur;
	}

	public void setUnJtfPrenomUtilisateur(JTextField unJtfPrenomUtilisateur) {
		this.unJtfPrenomUtilisateur = unJtfPrenomUtilisateur;
	}

	public void setUnNomUtilisateur(JLabel unNomUtilisateur) {
		this.unNomUtilisateur = unNomUtilisateur;
	}

	public void setUnPrenomUtilisateur(JLabel unPrenomUtilisateur) {
		this.unPrenomUtilisateur = unPrenomUtilisateur;
	}

	public JButton getAfficherUtilisateurBtnRechercher() {
		return afficherUtilisateurBtnRechercher;
	}

	public void setAfficherUtilisateurBtnRechercher(JButton afficherUtilisateurBtnRechercher) {
		this.afficherUtilisateurBtnRechercher = afficherUtilisateurBtnRechercher;
	}

	public String[] getNomColonnes() {
		return nomColonnes;
	}


	public void setNomColonnes(String[] nomColonnes) {
		this.nomColonnes = nomColonnes;
	}

	public boolean getAfficherUtilisateurAjouter() {
		return ajouter;
	}

	public boolean getAfficherUtilisateurSupprimer() {
		return supprimer;
	}

	public void setAfficherUtilisateurAjouter(boolean ajouter) {
		this.ajouter = ajouter;
	}
	
	public void setAfficherUtilisateurSupprimer(boolean ajouter) {
		this.ajouter = ajouter;
	}
	
}
