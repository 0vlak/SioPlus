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

public class VueAfficherLogs extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Font mainFont ;

    // Panel Admin
    private JPanel adminMainPanel;
    private JPanel lesBoutons ;
    private JPanel lesChamps ;

	private JButton afficherLogsBtnQuitter ;
	
	private JLabel unUtilisateur ;
	private JTextField unIdUtilisateur ;
	
    private String[] nomColonnes ;
    private DefaultTableModel modeleTable ;
		
	private JTable unJTable ;
	private JScrollPane unJScrollPane ;
	private DefaultTableCellRenderer cellRenderer ;
		
	public VueAfficherLogs() {
		
        // Initialisation de la partie Admin
		this.adminMainPanel = new JPanel();
		this.lesBoutons = new JPanel();
		this.lesChamps = new JPanel();
			
		this.nomColonnes = new String[]{"ID log", "ID utilisateur", "Date log" , "IP utilisateur"};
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
	    
		this.afficherLogsBtnQuitter = new JButton("Quitter");
		
		this.unUtilisateur = new JLabel("Id de l'utlisateur : ");
		this.unIdUtilisateur = new JTextField(20);
					
	    // Styler pour Admin
        this.adminMainPanel.setLayout(new GridLayout(0 , 1));
        this.lesBoutons.setLayout(new FlowLayout());
        this.lesChamps.setLayout(new FlowLayout());
	    this.adminMainPanel.setBackground(Color.DARK_GRAY);
		
		this.afficherLogsBtnQuitter.setBackground(Color.GRAY);
		this.lesBoutons.setBackground(Color.DARK_GRAY);
		this.lesChamps.setBackground(Color.DARK_GRAY);
		
		this.unUtilisateur.setForeground(Color.WHITE);
	    this.afficherLogsBtnQuitter.setForeground(Color.WHITE);
	    this.afficherLogsBtnQuitter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    
	    
	    this.lesBoutons.add(this.afficherLogsBtnQuitter);
	    
	    this.lesChamps.add(this.unUtilisateur);
	    this.lesChamps.add(this.unIdUtilisateur);
	    
	    	    
        // Ajout des composants pour Admin
		this.adminMainPanel.add(this.lesBoutons);
		this.adminMainPanel.add(this.lesChamps);
		this.adminMainPanel.add(this.unJScrollPane);
			
	}

	public Font getMainFont() {
		return mainFont;
	}

	public void setMainFont(Font mainFont) {
		this.mainFont = mainFont;
	}

	public JPanel getVueAfficherLogs() {
		return adminMainPanel;
	}

	public void setAdminMainPanel(JPanel adminMainPanel) {
		this.adminMainPanel = adminMainPanel;
	}

	public JPanel getLesBoutons() {
		return lesBoutons;
	}

	public void setLesBoutons(JPanel lesBoutons) {
		this.lesBoutons = lesBoutons;
	}

	public JPanel getLesChamps() {
		return lesChamps;
	}

	public void setLesChamps(JPanel lesChamps) {
		this.lesChamps = lesChamps;
	}

	public JButton getAfficherLogsBtnQuitter() {
		return afficherLogsBtnQuitter;
	}

	public void setAfficherLogsBtnQuitter(JButton afficherLogsBtnQuitter) {
		this.afficherLogsBtnQuitter = afficherLogsBtnQuitter;
	}

	public JLabel getUnUtilisateur() {
		return unUtilisateur;
	}

	public void setUnUtilisateur(JLabel unUtilisateur) {
		this.unUtilisateur = unUtilisateur;
	}

	public JTextField getUnJtfIdUtilisateur() {
		return unIdUtilisateur;
	}

	public void setUnIdUtilisateur(JTextField unIdUtilisateur) {
		this.unIdUtilisateur = unIdUtilisateur;
	}

	public String[] getNomColonnes() {
		return nomColonnes;
	}

	public void setNomColonnes(String[] nomColonnes) {
		this.nomColonnes = nomColonnes;
	}

	public DefaultTableModel getModeleTable() {
		return modeleTable;
	}

	public void setModeleTable(DefaultTableModel modeleTable) {
		this.modeleTable = modeleTable;
	}

	public JTable getUnJTable() {
		return unJTable;
	}

	public void setUnJTable(JTable unJTable) {
		this.unJTable = unJTable;
	}

	public JScrollPane getUnJScrollPane() {
		return unJScrollPane;
	}

	public void setUnJScrollPane(JScrollPane unJScrollPane) {
		this.unJScrollPane = unJScrollPane;
	}

	public DefaultTableCellRenderer getCellRenderer() {
		return cellRenderer;
	}

	public void setCellRenderer(DefaultTableCellRenderer cellRenderer) {
		this.cellRenderer = cellRenderer;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
}
