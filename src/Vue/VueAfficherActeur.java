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

public class VueAfficherActeur extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Font mainFont ;

    // Panel Admin
    private JPanel adminMainPanel;
    private JPanel lesBoutons ;
    private JPanel lesChamps ;

	private JButton afficherActeurBtnAjouter ;
	private JButton afficherActeurBtnRechercher ;
	private JButton afficherActeurBtnSupprimer ;
	private JButton afficherActeurBtnQuitter ;
	
	private JTextField unJtfNomActeur ;
	private JTextField unJtfPrenomActeur ;
	private JLabel uneRecherche;
	
    private String[] nomColonnes ;
    private DefaultTableModel modeleTable ;
	
	private JLabel unNomActeur ;
	private JLabel unPrenomActeur ;
	
	private JTable unJTable ;
	private JScrollPane unJScrollPane ;
	private DefaultTableCellRenderer cellRenderer ;
	
	private boolean recherche ;
	private boolean ajouter ;
	private boolean supprimer ;
	
	public VueAfficherActeur() {
		
        // Initialisation de la partie Admin
		this.adminMainPanel = new JPanel();
		this.lesBoutons = new JPanel();
		this.lesChamps = new JPanel();
		
		this.recherche = false ;
		this.ajouter = false ;
		this.supprimer = false ;
		
		this.nomColonnes = new String[]{"ID", "Nom", "Prénom"};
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

                // Changer la couleur de fond des cellules (par exemple, en rouge)
                component.setBackground(Color.GRAY);
                component.setForeground(Color.WHITE);

                return component;
            }
        };
        this.unJTable.setDefaultRenderer(Object.class, cellRenderer);
	    
		this.afficherActeurBtnAjouter = new JButton("Ajouter");
		this.afficherActeurBtnRechercher = new JButton("Rechercher");
		this.afficherActeurBtnSupprimer = new JButton("Supprimer");
		this.afficherActeurBtnQuitter = new JButton("Quitter");
		
		this.unJtfNomActeur = new JTextField(20);
		this.unJtfPrenomActeur = new JTextField(20);
		
		this.unPrenomActeur = new JLabel("Prénom : ");
		this.unNomActeur = new JLabel("Nom : ");
		this.uneRecherche = new JLabel("");
			
	    // Styler pour Admin
        this.adminMainPanel.setLayout(new GridLayout(0 , 1));
        this.lesBoutons.setLayout(new FlowLayout());
        this.lesChamps.setLayout(new FlowLayout());
	    this.adminMainPanel.setBackground(Color.DARK_GRAY);
		
		this.afficherActeurBtnAjouter.setBackground(Color.GRAY);
		this.afficherActeurBtnRechercher.setBackground(Color.GRAY);
		this.afficherActeurBtnSupprimer.setBackground(Color.GRAY);
		this.afficherActeurBtnQuitter.setBackground(Color.GRAY);
		this.unPrenomActeur.setForeground(Color.WHITE);
		this.unNomActeur.setForeground(Color.WHITE);
		this.uneRecherche.setForeground(Color.RED);
		this.lesBoutons.setBackground(Color.DARK_GRAY);
		this.lesChamps.setBackground(Color.DARK_GRAY);

		
	    this.afficherActeurBtnAjouter.setForeground(Color.WHITE);
	    this.afficherActeurBtnAjouter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.afficherActeurBtnRechercher.setForeground(Color.WHITE);
	    this.afficherActeurBtnRechercher.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.afficherActeurBtnSupprimer.setForeground(Color.WHITE);
	    this.afficherActeurBtnSupprimer.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.afficherActeurBtnQuitter.setForeground(Color.WHITE);
	    this.afficherActeurBtnQuitter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    
	    
	    this.lesBoutons.add(this.afficherActeurBtnAjouter);
	    this.lesBoutons.add(this.afficherActeurBtnSupprimer);
	    this.lesBoutons.add(this.afficherActeurBtnRechercher);
	    this.lesBoutons.add(this.afficherActeurBtnQuitter);
	    
	    this.lesChamps.add(this.unNomActeur);
	    this.lesChamps.add(this.unJtfNomActeur);
	    this.lesChamps.add(this.unPrenomActeur);
	    this.lesChamps.add(this.unJtfPrenomActeur);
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

	public boolean getAfficherActeurRecherche() {
		return recherche;
	}

	public void setAfficherActeurRecherche(boolean recherche) {
		this.recherche = recherche;
	}

	public JPanel getVueAfficherActeur() {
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

	public JButton getAfficherActeurBtnQuitter() {
		return afficherActeurBtnQuitter;
	}

	public void setAfficherActeurBtnQuitter(JButton afficherActeurBtnQuitter) {
		this.afficherActeurBtnQuitter = afficherActeurBtnQuitter;
	}

	public JPanel getLesBoutons() {
		return lesBoutons;
	}

	public JPanel getLesChamps() {
		return lesChamps;
	}

	public JButton getAfficherActeurBtnAjouter() {
		return afficherActeurBtnAjouter;
	}

	public JButton getAfficherActeurBtnSupprimer() {
		return afficherActeurBtnSupprimer;
	}

	public JTextField getUnJtfNomActeur() {
		return unJtfNomActeur;
	}

	public JTextField getUnJtfPrenomActeur() {
		return unJtfPrenomActeur;
	}

	public JLabel getUnNomActeur() {
		return unNomActeur;
	}

	public JLabel getUnPrenomActeur() {
		return unPrenomActeur;
	}

	public void setLesBoutons(JPanel lesBoutons) {
		this.lesBoutons = lesBoutons;
	}

	public void setLesChamps(JPanel lesChamps) {
		this.lesChamps = lesChamps;
	}

	public void setAfficherActeurBtnAjouter(JButton afficherActeurBtnAjouter) {
		this.afficherActeurBtnAjouter = afficherActeurBtnAjouter;
	}

	public void setAfficherActeurBtnSupprimer(JButton afficherActeurBtnSupprimer) {
		this.afficherActeurBtnSupprimer = afficherActeurBtnSupprimer;
	}

	public void setUnJtfNomActeur(JTextField unJtfNomActeur) {
		this.unJtfNomActeur = unJtfNomActeur;
	}

	public void setUnJtfPrenomActeur(JTextField unJtfPrenomActeur) {
		this.unJtfPrenomActeur = unJtfPrenomActeur;
	}

	public void setUnNomActeur(JLabel unNomActeur) {
		this.unNomActeur = unNomActeur;
	}

	public void setUnPrenomActeur(JLabel unPrenomActeur) {
		this.unPrenomActeur = unPrenomActeur;
	}

	public JButton getAfficherActeurBtnRechercher() {
		return afficherActeurBtnRechercher;
	}

	public void setAfficherActeurBtnRechercher(JButton afficherActeurBtnRechercher) {
		this.afficherActeurBtnRechercher = afficherActeurBtnRechercher;
	}

	public String[] getNomColonnes() {
		return nomColonnes;
	}


	public void setNomColonnes(String[] nomColonnes) {
		this.nomColonnes = nomColonnes;
	}

	public boolean getAfficherActeurAjouter() {
		return ajouter;
	}

	public boolean getAfficherActeurSupprimer() {
		return supprimer;
	}

	public void setAfficherActeurAjouter(boolean ajouter) {
		this.ajouter = ajouter;
	}
	
	public void setAfficherActeurSupprimer(boolean ajouter) {
		this.ajouter = ajouter;
	}
	
}
