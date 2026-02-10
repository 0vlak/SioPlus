package Vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class VueAjouter extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Font mainFont ;
	private Font mainTitre ;
	
    // Panel Inscription
    private JPanel inscriptionMainPanel;
    private JPanel inscriptionButtonPanel;
    private JPanel inscriptionGauche;
    private JPanel inscriptionGauche2;
    private JPanel inscriptionPanelLblMdpVoir;
    private JPanel inscriptionPanelDateNaiss;
    private JTextField inscriptionJtfNom;
    private JTextField inscriptionJtfPrenom;
    private JTextField inscriptionJtfEmail;
    private JTextField inscriptionJtfMdpAffiche;
    private JTextField inscriptionJtfConfirmMdpAffiche;
    private JComboBox<String> inscriptionComboBoxJour;
    private JComboBox<String> inscriptionComboBoxMois;
    private JComboBox<String> inscriptionComboBoxAnnee;
    private JPasswordField inscriptionJtfMdp;
    private JPasswordField inscriptionJtfConfirmMdp;
    private JLabel inscriptionLblMessage;
    private JLabel inscriptionLblNom;
    private JLabel inscriptionLblPrenom;
    private JLabel inscriptionLblDateNaiss;
    private JLabel inscriptionLblEmail;
    private JLabel inscriptionLblMdp;
    private JLabel inscriptionLblConfirmMdp;
    private JButton inscriptionBtnInscription;
    private JButton inscriptionBtnQuitter;
    private JButton inscriptionBtnVoirMdp;
    private int inscriptionCompteur;
    private String inscriptionMdp;
    private String inscriptionConfirmMdp;
    private boolean inscriptionJOptionPaneVisible;
    private boolean inscriptionJOptionPaneVisibleVoir;
    private int inscriptionJourAujourdhui;
    private int inscriptionMoisAujourdhui;
    private int inscriptionAnneeAujourdhui;
	private JButton adminInscriptionBtnAjouter ;
    
    public VueAjouter() {
    	
        this.inscriptionCompteur = 0 ;
        this.mainFont = new Font("Arial", Font.BOLD, 20);
        this.mainTitre = new Font("Arial", Font.BOLD, 15);
        
        this.inscriptionJOptionPaneVisible = false;
        this.inscriptionJOptionPaneVisibleVoir = false;
    	this.inscriptionJourAujourdhui = LocalDate.now().getDayOfMonth();
        this.inscriptionMoisAujourdhui = LocalDate.now().getMonthValue();
        this.inscriptionAnneeAujourdhui = LocalDate.now().getYear();
        String anneetransformString = Integer.toString(this.inscriptionAnneeAujourdhui).substring(2, 4);
        int annee2char = Integer.parseInt(anneetransformString) + 1;
        String[] jourString = new String[31];
        String[] moisString = new String[this.inscriptionMoisAujourdhui];
        String[] anneeString = new String[100 + annee2char];
        // Calendrier
        for (int i = 1; i <= 31; i++) {
            jourString[i - 1] = Integer.toString(i);
        }
        for (int i = 1; i <= this.inscriptionMoisAujourdhui; i++) {
            moisString[i - 1] = Integer.toString(i);
        }
        for (int i = this.inscriptionAnneeAujourdhui; i >= 1900; i--) {
            anneeString[this.inscriptionAnneeAujourdhui - i] = Integer.toString(i);
        }
        
        // Initialisation de la partie Inscription
        this.inscriptionMainPanel = new JPanel();
        this.inscriptionGauche = new JPanel();
        this.inscriptionGauche2 = new JPanel();
        this.inscriptionButtonPanel = new JPanel();
        this.inscriptionPanelLblMdpVoir = new JPanel();
        this.inscriptionPanelDateNaiss = new JPanel();
        this.inscriptionLblMessage = new JLabel(" Inscription sur SIO+ ");
        this.inscriptionLblNom = new JLabel(" Nom ");
        this.inscriptionJtfNom = new JTextField();
        this.inscriptionLblPrenom = new JLabel(" Prénom ");
        this.inscriptionJtfPrenom = new JTextField();
        this.inscriptionLblDateNaiss = new JLabel(" Date de Naissance ");            
        this.inscriptionComboBoxJour = new JComboBox<>(jourString);
        this.inscriptionComboBoxMois = new JComboBox<>(moisString);
        this.inscriptionComboBoxAnnee = new JComboBox<>(anneeString);
        this.inscriptionLblEmail = new JLabel(" Email ");
        this.inscriptionJtfEmail = new JTextField();
        this.inscriptionLblMdp = new JLabel("Mot de passe");
        this.inscriptionBtnVoirMdp = new JButton(" Afficher ");
        this.inscriptionJtfMdp = new JPasswordField();
        this.inscriptionLblConfirmMdp = new JLabel(" Confirmer le mot de passe ");
        this.inscriptionJtfConfirmMdp = new JPasswordField();
        this.inscriptionJtfMdpAffiche = new JTextField();
        this.inscriptionJtfConfirmMdpAffiche = new JTextField();
        this.inscriptionBtnInscription = new JButton(" Valider ");
        this.inscriptionBtnQuitter = new JButton(" Quitter ");
        
	    // Style pour Inscription
        this.inscriptionGauche.setLayout(new BorderLayout());
        this.inscriptionGauche2.setLayout(new BorderLayout());
        this.inscriptionMainPanel.setLayout(new GridLayout(0, 1));
        this.inscriptionPanelLblMdpVoir.setLayout(new FlowLayout());
        this.inscriptionPanelDateNaiss.setLayout(new FlowLayout());
        this.inscriptionMainPanel.setBackground(Color.DARK_GRAY);
        this.inscriptionButtonPanel.setBackground(Color.DARK_GRAY);
        this.inscriptionGauche.setBackground(Color.DARK_GRAY);
        this.inscriptionPanelLblMdpVoir.setBackground(Color.DARK_GRAY);
        this.inscriptionPanelDateNaiss.setBackground(Color.DARK_GRAY);
        this.inscriptionGauche2.setBackground(Color.DARK_GRAY);
        this.inscriptionBtnInscription.setBackground(Color.GRAY);
        this.inscriptionBtnQuitter.setBackground(Color.GRAY);
        this.inscriptionBtnVoirMdp.setBackground(Color.GRAY);
        this.inscriptionComboBoxJour.setBackground(Color.GRAY);
        this.inscriptionComboBoxMois.setBackground(Color.GRAY);
        this.inscriptionComboBoxAnnee.setBackground(Color.GRAY);
        this.inscriptionLblMessage.setForeground(Color.RED);
        this.inscriptionLblNom.setForeground(Color.WHITE);
        this.inscriptionLblPrenom.setForeground(Color.WHITE);
        this.inscriptionLblDateNaiss.setForeground(Color.WHITE);
        this.inscriptionLblEmail.setForeground(Color.WHITE);
        this.inscriptionLblMdp.setForeground(Color.WHITE);
        this.inscriptionLblConfirmMdp.setForeground(Color.WHITE);
        this.inscriptionBtnInscription.setForeground(Color.WHITE);
        this.inscriptionBtnQuitter.setForeground(Color.WHITE);
        this.inscriptionBtnVoirMdp.setForeground(Color.WHITE);
        this.inscriptionComboBoxJour.setForeground(Color.WHITE);
        this.inscriptionComboBoxMois.setForeground(Color.WHITE);
        this.inscriptionComboBoxAnnee.setForeground(Color.WHITE);
        this.inscriptionBtnInscription.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
        this.inscriptionBtnQuitter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
        this.inscriptionLblMessage.setFont(mainFont);
        this.inscriptionLblNom.setFont(mainTitre);
        this.inscriptionLblPrenom.setFont(mainTitre);
        this.inscriptionLblDateNaiss.setFont(mainTitre);
        this.inscriptionLblEmail.setFont(mainTitre);
        this.inscriptionLblMdp.setFont(mainTitre);
        this.inscriptionLblConfirmMdp.setFont(mainTitre);
        
        // Ajout des composants pour Inscription
        this.inscriptionPanelLblMdpVoir.add(this.inscriptionLblMdp);
        this.inscriptionPanelLblMdpVoir.add(this.inscriptionBtnVoirMdp);
        this.inscriptionPanelDateNaiss.add(this.inscriptionComboBoxJour);
        this.inscriptionPanelDateNaiss.add(this.inscriptionComboBoxMois);
        this.inscriptionPanelDateNaiss.add(this.inscriptionComboBoxAnnee);
        this.inscriptionMainPanel.add(this.inscriptionLblMessage);
        this.inscriptionButtonPanel.add(this.inscriptionBtnInscription);
        this.inscriptionButtonPanel.add(this.inscriptionBtnQuitter);
        this.inscriptionMainPanel.add(this.inscriptionLblNom);
        this.inscriptionMainPanel.add(this.inscriptionJtfNom);
        this.inscriptionMainPanel.add(this.inscriptionLblPrenom);
        this.inscriptionMainPanel.add(this.inscriptionJtfPrenom);
        this.inscriptionMainPanel.add(this.inscriptionLblDateNaiss);
        this.inscriptionMainPanel.add(this.inscriptionGauche2);
        this.inscriptionMainPanel.add(this.inscriptionPanelDateNaiss);
        this.inscriptionMainPanel.add(this.inscriptionLblEmail);
        this.inscriptionMainPanel.add(this.inscriptionJtfEmail);
        this.inscriptionGauche.add(this.inscriptionPanelLblMdpVoir, BorderLayout.WEST);
        this.inscriptionGauche2.add(this.inscriptionPanelDateNaiss, BorderLayout.WEST);
        this.inscriptionMainPanel.add(this.inscriptionGauche);
        this.inscriptionMainPanel.add(this.inscriptionJtfMdp);
        this.inscriptionMainPanel.add(this.inscriptionLblConfirmMdp);
        this.inscriptionMainPanel.add(this.inscriptionJtfConfirmMdp);
        this.inscriptionMainPanel.add(this.inscriptionButtonPanel);
                
   }

	public JPanel getVueInscriptionAdmin() {
		return inscriptionMainPanel;
	}

	public JPanel getInscriptionAdminButtonPanel() {
		return inscriptionButtonPanel;
	}

	public JPanel getInscriptionAdminGauche() {
		return inscriptionGauche;
	}

	public JPanel getInscriptionAdminGauche2() {
		return inscriptionGauche2;
	}

	public JPanel getInscriptionAdminPanelLblMdpVoir() {
		return inscriptionPanelLblMdpVoir;
	}

	public JPanel getInscriptionAdminPanelDateNaiss() {
		return inscriptionPanelDateNaiss;
	}

	public JTextField getInscriptionAdminJtfNom() {
		return inscriptionJtfNom;
	}

	public JTextField getInscriptionAdminJtfPrenom() {
		return inscriptionJtfPrenom;
	}

	public JTextField getInscriptionAdminJtfEmail() {
		return inscriptionJtfEmail;
	}

	public JTextField getInscriptionAdminJtfMdpAffiche() {
		return inscriptionJtfMdpAffiche;
	}

	public JTextField getInscriptionAdminJtfConfirmMdpAffiche() {
		return inscriptionJtfConfirmMdpAffiche;
	}

	public JComboBox<String> getInscriptionAdminComboBoxJour() {
		return inscriptionComboBoxJour;
	}

	public JComboBox<String> getInscriptionAdminComboBoxMois() {
		return inscriptionComboBoxMois;
	}

	public JComboBox<String> getInscriptionAdminComboBoxAnnee() {
		return inscriptionComboBoxAnnee;
	}

	public JPasswordField getInscriptionAdminJtfMdp() {
		return inscriptionJtfMdp;
	}

	public JPasswordField getInscriptionAdminJtfConfirmMdp() {
		return inscriptionJtfConfirmMdp;
	}

	public JLabel getInscriptionAdminLblMessage() {
		return inscriptionLblMessage;
	}

	public JLabel getInscriptionAdminLblNom() {
		return inscriptionLblNom;
	}

	public JLabel getInscriptionAdminLblPrenom() {
		return inscriptionLblPrenom;
	}

	public JLabel getInscriptionAdminLblDateNaiss() {
		return inscriptionLblDateNaiss;
	}

	public JLabel getInscriptionAdminLblEmail() {
		return inscriptionLblEmail;
	}

	public JLabel getInscriptionAdminLblMdp() {
		return inscriptionLblMdp;
	}

	public JLabel getInscriptionAdminLblConfirmMdp() {
		return inscriptionLblConfirmMdp;
	}

	public JButton getInscriptionAdminBtnInscription() {
		return inscriptionBtnInscription;
	}

	public JButton getInscriptionAdminBtnQuitter() {
		return inscriptionBtnQuitter;
	}

	public JButton getInscriptionAdminBtnVoirMdp() {
		return inscriptionBtnVoirMdp;
	}

	public int getInscriptionAdminCompteur() {
		return inscriptionCompteur;
	}

	public String getInscriptionAdminMdp() {
		return inscriptionMdp;
	}

	public String getInscriptionAdminConfirmMdp() {
		return inscriptionConfirmMdp;
	}

	public boolean isInscriptionAdminJOptionPaneVisible() {
		return inscriptionJOptionPaneVisible;
	}

	public boolean isInscriptionAdminJOptionPaneVisibleVoir() {
		return inscriptionJOptionPaneVisibleVoir;
	}

	public int getInscriptionAdminJourAujourdhui() {
		return inscriptionJourAujourdhui;
	}

	public int getInscriptionAdminMoisAujourdhui() {
		return inscriptionMoisAujourdhui;
	}

	public int getInscriptionAdminAnneeAujourdhui() {
		return inscriptionAnneeAujourdhui;
	}

	public JButton getInscriptionAdminBtnAjouter() {
		return adminInscriptionBtnAjouter;
	}

	public void setMainFont(Font mainFont) {
		this.mainFont = mainFont;
	}

	public void setMainTitre(Font mainTitre) {
		this.mainTitre = mainTitre;
	}

	public void setInscriptionMainPanel(JPanel inscriptionMainPanel) {
		this.inscriptionMainPanel = inscriptionMainPanel;
	}

	public void setInscriptionButtonPanel(JPanel inscriptionButtonPanel) {
		this.inscriptionButtonPanel = inscriptionButtonPanel;
	}

	public void setInscriptionGauche(JPanel inscriptionGauche) {
		this.inscriptionGauche = inscriptionGauche;
	}

	public void setInscriptionGauche2(JPanel inscriptionGauche2) {
		this.inscriptionGauche2 = inscriptionGauche2;
	}

	public void setInscriptionPanelLblMdpVoir(JPanel inscriptionPanelLblMdpVoir) {
		this.inscriptionPanelLblMdpVoir = inscriptionPanelLblMdpVoir;
	}

	public void setInscriptionPanelDateNaiss(JPanel inscriptionPanelDateNaiss) {
		this.inscriptionPanelDateNaiss = inscriptionPanelDateNaiss;
	}

	public void setInscriptionJtfNom(JTextField inscriptionJtfNom) {
		this.inscriptionJtfNom = inscriptionJtfNom;
	}

	public void setInscriptionJtfPrenom(JTextField inscriptionJtfPrenom) {
		this.inscriptionJtfPrenom = inscriptionJtfPrenom;
	}

	public void setInscriptionJtfEmail(JTextField inscriptionJtfEmail) {
		this.inscriptionJtfEmail = inscriptionJtfEmail;
	}

	public void setInscriptionJtfMdpAffiche(JTextField inscriptionJtfMdpAffiche) {
		this.inscriptionJtfMdpAffiche = inscriptionJtfMdpAffiche;
	}

	public void setInscriptionJtfConfirmMdpAffiche(JTextField inscriptionJtfConfirmMdpAffiche) {
		this.inscriptionJtfConfirmMdpAffiche = inscriptionJtfConfirmMdpAffiche;
	}

	public void setInscriptionComboBoxJour(JComboBox<String> inscriptionComboBoxJour) {
		this.inscriptionComboBoxJour = inscriptionComboBoxJour;
	}

	public void setInscriptionComboBoxMois(JComboBox<String> inscriptionComboBoxMois) {
		this.inscriptionComboBoxMois = inscriptionComboBoxMois;
	}

	public void setInscriptionComboBoxAnnee(JComboBox<String> inscriptionComboBoxAnnee) {
		this.inscriptionComboBoxAnnee = inscriptionComboBoxAnnee;
	}

	public void setInscriptionJtfMdp(JPasswordField inscriptionJtfMdp) {
		this.inscriptionJtfMdp = inscriptionJtfMdp;
	}

	public void setInscriptionJtfConfirmMdp(JPasswordField inscriptionJtfConfirmMdp) {
		this.inscriptionJtfConfirmMdp = inscriptionJtfConfirmMdp;
	}

	public void setInscriptionLblMessage(JLabel inscriptionLblMessage) {
		this.inscriptionLblMessage = inscriptionLblMessage;
	}

	public void setInscriptionLblNom(JLabel inscriptionLblNom) {
		this.inscriptionLblNom = inscriptionLblNom;
	}

	public void setInscriptionLblPrenom(JLabel inscriptionLblPrenom) {
		this.inscriptionLblPrenom = inscriptionLblPrenom;
	}

	public void setInscriptionLblDateNaiss(JLabel inscriptionLblDateNaiss) {
		this.inscriptionLblDateNaiss = inscriptionLblDateNaiss;
	}

	public void setInscriptionLblEmail(JLabel inscriptionLblEmail) {
		this.inscriptionLblEmail = inscriptionLblEmail;
	}

	public void setInscriptionLblMdp(JLabel inscriptionLblMdp) {
		this.inscriptionLblMdp = inscriptionLblMdp;
	}

	public void setInscriptionLblConfirmMdp(JLabel inscriptionLblConfirmMdp) {
		this.inscriptionLblConfirmMdp = inscriptionLblConfirmMdp;
	}

	public void setInscriptionBtnInscription(JButton inscriptionBtnInscription) {
		this.inscriptionBtnInscription = inscriptionBtnInscription;
	}

	public void setInscriptionBtnQuitter(JButton inscriptionBtnQuitter) {
		this.inscriptionBtnQuitter = inscriptionBtnQuitter;
	}

	public void setInscriptionBtnVoirMdp(JButton inscriptionBtnVoirMdp) {
		this.inscriptionBtnVoirMdp = inscriptionBtnVoirMdp;
	}

	public void setInscriptionCompteur(int inscriptionCompteur) {
		this.inscriptionCompteur = inscriptionCompteur;
	}

	public void setInscriptionAdminMdp(String inscriptionAdminMdp) {
		this.inscriptionMdp = inscriptionAdminMdp;
	}

	public void setInscriptionAdminConfirmMdp(String inscriptionAdminConfirmMdp) {
		this.inscriptionConfirmMdp = inscriptionAdminConfirmMdp;
	}

	public void setInscriptionJOptionPaneVisible(boolean inscriptionJOptionPaneVisible) {
		this.inscriptionJOptionPaneVisible = inscriptionJOptionPaneVisible;
	}

	public void setInscriptionJOptionPaneVisibleVoir(boolean inscriptionJOptionPaneVisibleVoir) {
		this.inscriptionJOptionPaneVisibleVoir = inscriptionJOptionPaneVisibleVoir;
	}

	public void setInscriptionJourAujourdhui(int inscriptionJourAujourdhui) {
		this.inscriptionJourAujourdhui = inscriptionJourAujourdhui;
	}

	public void setInscriptionMoisAujourdhui(int inscriptionMoisAujourdhui) {
		this.inscriptionMoisAujourdhui = inscriptionMoisAujourdhui;
	}

	public void setInscriptionAnneeAujourdhui(int inscriptionAnneeAujourdhui) {
		this.inscriptionAnneeAujourdhui = inscriptionAnneeAujourdhui;
	}

	public void setAdminInscriptionBtnAjouter(JButton adminInscriptionBtnAjouter) {
		this.adminInscriptionBtnAjouter = adminInscriptionBtnAjouter;
	}
    
}
