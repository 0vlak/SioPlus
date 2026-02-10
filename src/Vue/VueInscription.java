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

public class VueInscription extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Font mainFont ;
	private Font mainTitre ;
	
    // Panel Inscription
    private JPanel inscriptionMainPanel;
	private JPanel inscriptionMainPanelAvecEmail;
    private JPanel inscriptionButtonPanel; 
    
    private JPanel inscriptionGauche;
    private JPanel inscriptionGauche2;
    
    private JPanel inscriptionGaucheNom ;
    private JPanel inscriptionGauchePrenom ; 
    private JPanel inscriptionGaucheMail ;
       
    private JPanel inscriptionPanelLblMdpVoir;
    private JPanel inscriptionPanelNomInvalide ;
    private JPanel inscriptionPanelPrenomInvalide ;
    private JPanel inscriptionPanelMailInvalide ;
    
    
    private JPanel inscriptionPanelDateNaiss;
    private JTextField inscriptionJtfNom;
    private JTextField inscriptionJtfPrenom;
    private JTextField inscriptionJtfMail;
    private JTextField inscriptionJtfMdpAffiche;
    private JTextField inscriptionJtfConfirmMdpAffiche;
    
    private JComboBox<String> inscriptionComboBoxAnnee;
    private JComboBox<String> inscriptionComboBoxMois;
    private JComboBox<String> inscriptionComboBoxJour;
    private JLabel inscriptionLabelAnnee ;
    private JLabel inscriptionLabelMois ;
    private JLabel inscriptionLabelJour ;
    
    
    private JPasswordField inscriptionJtfMdp;
    private JPasswordField inscriptionJtfConfirmMdp;
    private JLabel inscriptionLblMessage;
    
    private JLabel inscriptionLblNom;
    private JLabel inscriptionLblNomInvalide ;
       
    private JLabel inscriptionLblPrenom; 
    private JLabel inscriptionLblPrenomInvalide ;
    
    private JLabel inscriptionLblMail; 
    private JLabel inscriptionLblMailInvalide ;
    private JLabel inscriptionLblDateNaiss;
    private JLabel inscriptionLblMdp;
    private JLabel inscriptionLblConfirmMdp;
    private JLabel inscriptionStringMdp ;
    
    private JButton inscriptionBtnInscription;
    private JButton inscriptionBtnQuitter;
    private JButton inscriptionBtnVoirMdp;
    private JButton inscriptionBtnSeConnecter ;
    
    private int inscriptionCompteur;
    private String inscriptionMdp;
    private String inscriptionConfirmMdp;
    private int inscriptionJourAujourdhui;
    private int inscriptionMoisAujourdhui;
    private int inscriptionAnneeAujourdhui;
	private boolean inscriptionJOptionPaneVisible;
	private boolean inscriptionJOptionPaneVisibleVoir;
    
    public VueInscription() {
    	
           	
        this.inscriptionCompteur = 0 ;
        this.mainFont = new Font("Arial", Font.BOLD, 20);
        this.mainTitre = new Font("Arial", Font.BOLD, 15);
        this.inscriptionJOptionPaneVisible = false;
        this.inscriptionJOptionPaneVisibleVoir = false;
    	this.inscriptionJourAujourdhui = LocalDate.now().getDayOfMonth();
        this.inscriptionMoisAujourdhui = LocalDate.now().getMonthValue();
        this.inscriptionAnneeAujourdhui = LocalDate.now().getYear();
        this.inscriptionLabelAnnee = new JLabel("Année");
        this.inscriptionLabelMois = new JLabel("Mois");
        this.inscriptionLabelJour = new JLabel("Jour");
        String anneetransformString = Integer.toString(this.inscriptionAnneeAujourdhui).substring(2, 4);
        int annee2char = Integer.parseInt(anneetransformString) + 1;
        String[] jourString = new String[31];
        String[] moisString = new String[this.inscriptionMoisAujourdhui];
        String[] anneeString = new String[100 + annee2char];
        // Remplissage des tableaux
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
        this.inscriptionGaucheNom = new JPanel();
        this.inscriptionGauchePrenom = new JPanel();
        this.inscriptionGaucheMail = new JPanel();
        this.inscriptionGauche2 = new JPanel(); 
        
        this.inscriptionButtonPanel = new JPanel();
        
        this.inscriptionPanelLblMdpVoir = new JPanel();
        this.inscriptionPanelNomInvalide = new JPanel();
        this.inscriptionPanelPrenomInvalide = new JPanel();
        this.inscriptionPanelMailInvalide = new JPanel();
        
        this.inscriptionPanelDateNaiss = new JPanel();
        this.inscriptionLblMessage = new JLabel(" Inscription sur SIO+ ");
        
        this.inscriptionLblNom = new JLabel("Nom ");
        this.inscriptionLblNomInvalide = new JLabel("Veuillez entrer un nom. ");    
        this.inscriptionJtfNom = new JTextField();
        
        this.inscriptionLblPrenom = new JLabel("Prénom "); 
        this.inscriptionLblPrenomInvalide = new JLabel("Veuillez entrer un prénom. ");  
        this.inscriptionJtfPrenom = new JTextField();
        
        this.inscriptionLblDateNaiss = new JLabel("Date de Naissance ");            
        this.inscriptionComboBoxJour = new JComboBox<>(jourString);
        this.inscriptionComboBoxMois = new JComboBox<>(moisString);
        this.inscriptionComboBoxAnnee = new JComboBox<>(anneeString);
        
        this.inscriptionLblMail = new JLabel("Adresse mail "); 
        this.inscriptionLblMailInvalide = new JLabel("Veuillez entrer une adresse mail. ");  
        this.inscriptionJtfMail = new JTextField();
        
        this.inscriptionLblMdp = new JLabel("Mot de passe");
        this.inscriptionBtnVoirMdp = new JButton(" Afficher ");
        this.inscriptionStringMdp  = new JLabel();
        this.inscriptionJtfMdp = new JPasswordField();
        this.inscriptionLblConfirmMdp = new JLabel(" Confirmer le mot de passe ");
        this.inscriptionJtfConfirmMdp = new JPasswordField();
        this.inscriptionJtfMdpAffiche = new JTextField();
        this.inscriptionJtfConfirmMdpAffiche = new JTextField();
        
        this.inscriptionBtnInscription = new JButton(" Valider ");
        this.inscriptionBtnQuitter = new JButton(" Quitter ");
        this.inscriptionBtnSeConnecter = new JButton(" Se connecter ");
        
	    // Style pour Inscription
        
        this.inscriptionGauche.setLayout(new BorderLayout());
        this.inscriptionGaucheNom.setLayout(new BorderLayout());
        this.inscriptionGauchePrenom.setLayout(new BorderLayout());
        this.inscriptionGaucheMail.setLayout(new BorderLayout());
        this.inscriptionGauche2.setLayout(new BorderLayout());   
        this.inscriptionMainPanel.setLayout(new GridLayout(0, 1));
        
        this.inscriptionPanelLblMdpVoir.setLayout(new FlowLayout());
        this.inscriptionPanelNomInvalide.setLayout(new FlowLayout());
        this.inscriptionPanelPrenomInvalide.setLayout(new FlowLayout());
        this.inscriptionPanelDateNaiss.setLayout(new FlowLayout());
        this.inscriptionPanelMailInvalide.setLayout(new FlowLayout());       
        
        this.inscriptionMainPanel.setBackground(Color.DARK_GRAY);
        this.inscriptionButtonPanel.setBackground(Color.DARK_GRAY);
        
        this.inscriptionLabelAnnee.setFont(mainTitre);
        this.inscriptionLabelMois.setFont(mainTitre);
        this.inscriptionLabelJour.setFont(mainTitre);
        
        this.inscriptionLabelAnnee.setForeground(Color.WHITE);
        this.inscriptionLabelMois.setForeground(Color.WHITE);
        this.inscriptionLabelJour.setForeground(Color.WHITE);
       
        this.inscriptionGauche.setBackground(Color.DARK_GRAY);
        this.inscriptionGauche2.setBackground(Color.DARK_GRAY);
        this.inscriptionGaucheNom.setBackground(Color.DARK_GRAY);
        this.inscriptionGauchePrenom.setBackground(Color.DARK_GRAY);
        this.inscriptionGaucheMail.setBackground(Color.DARK_GRAY);
        
        this.inscriptionPanelNomInvalide.setBackground(Color.DARK_GRAY);
        this.inscriptionPanelPrenomInvalide.setBackground(Color.DARK_GRAY);
        this.inscriptionPanelMailInvalide.setBackground(Color.DARK_GRAY);
        
        this.inscriptionLblNomInvalide.setForeground(Color.RED);
        this.inscriptionLblPrenomInvalide.setForeground(Color.RED);
        this.inscriptionLblMailInvalide.setForeground(Color.RED);
        
        this.inscriptionPanelLblMdpVoir.setBackground(Color.DARK_GRAY);
        
        
        this.inscriptionPanelDateNaiss.setBackground(Color.DARK_GRAY);
            
        this.inscriptionLblMessage.setForeground(Color.RED);
        this.inscriptionLblNom.setForeground(Color.WHITE);
        this.inscriptionLblPrenom.setForeground(Color.WHITE);
        this.inscriptionLblDateNaiss.setForeground(Color.WHITE);
        this.inscriptionLblMail.setForeground(Color.WHITE);
        this.inscriptionLblMdp.setForeground(Color.WHITE);
        this.inscriptionLblConfirmMdp.setForeground(Color.WHITE);
        this.inscriptionStringMdp.setForeground(Color.WHITE);
        
        this.inscriptionBtnInscription.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
        this.inscriptionBtnQuitter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
        this.inscriptionBtnSeConnecter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
        this.inscriptionBtnSeConnecter.setBackground(Color.GRAY);
        this.inscriptionBtnInscription.setBackground(Color.GRAY);
        this.inscriptionBtnQuitter.setBackground(Color.GRAY);
        this.inscriptionBtnVoirMdp.setBackground(Color.GRAY);
        this.inscriptionStringMdp.setBackground(Color.GRAY);
        this.inscriptionBtnInscription.setForeground(Color.WHITE);
        this.inscriptionBtnQuitter.setForeground(Color.WHITE);
        this.inscriptionBtnVoirMdp.setForeground(Color.WHITE);
        this.inscriptionBtnSeConnecter.setForeground(Color.WHITE);
        
        this.inscriptionComboBoxJour.setBackground(Color.GRAY);
        this.inscriptionComboBoxMois.setBackground(Color.GRAY);
        this.inscriptionComboBoxAnnee.setBackground(Color.GRAY);
        this.inscriptionComboBoxJour.setForeground(Color.WHITE);
        this.inscriptionComboBoxMois.setForeground(Color.WHITE);
        this.inscriptionComboBoxAnnee.setForeground(Color.WHITE);
        
        this.inscriptionLblMessage.setFont(mainFont);
        
        this.inscriptionLblNom.setFont(mainTitre);
        this.inscriptionLblPrenom.setFont(mainTitre);
        this.inscriptionLblDateNaiss.setFont(mainTitre);
        this.inscriptionLblMail.setFont(mainTitre);
        this.inscriptionLblMdp.setFont(mainTitre);
        this.inscriptionLblConfirmMdp.setFont(mainTitre);
        
        // Ajout des composants pour Inscription
        
        this.inscriptionPanelLblMdpVoir.add(this.inscriptionLblMdp);
        this.inscriptionPanelLblMdpVoir.add(this.inscriptionBtnVoirMdp);
        this.inscriptionPanelLblMdpVoir.add(this.inscriptionStringMdp);
        
        this.inscriptionPanelNomInvalide.add(this.inscriptionLblNom);
        this.inscriptionPanelNomInvalide.add(this.inscriptionLblNomInvalide);
        
        this.inscriptionPanelPrenomInvalide.add(this.inscriptionLblPrenom);
        this.inscriptionPanelPrenomInvalide.add(this.inscriptionLblPrenomInvalide);
        
        this.inscriptionPanelMailInvalide.add(this.inscriptionLblMail);
        this.inscriptionPanelMailInvalide.add(this.inscriptionLblMailInvalide);
        this.inscriptionPanelMailInvalide.add(this.inscriptionBtnSeConnecter);
        
        this.inscriptionPanelDateNaiss.add(this.inscriptionLabelAnnee);
        this.inscriptionPanelDateNaiss.add(this.inscriptionComboBoxAnnee);
        this.inscriptionPanelDateNaiss.add(this.inscriptionLabelMois);
        this.inscriptionPanelDateNaiss.add(this.inscriptionComboBoxMois);
        this.inscriptionPanelDateNaiss.add(this.inscriptionLabelJour);
        this.inscriptionPanelDateNaiss.add(this.inscriptionComboBoxJour);
      
        this.inscriptionButtonPanel.add(this.inscriptionBtnInscription);
        this.inscriptionButtonPanel.add(this.inscriptionBtnQuitter);
        
        this.inscriptionMainPanel.add(this.inscriptionLblMessage);
        this.inscriptionGaucheNom.add(this.inscriptionPanelNomInvalide, BorderLayout.WEST);  
        this.inscriptionMainPanel.add(this.inscriptionGaucheNom);
        this.inscriptionMainPanel.add(this.inscriptionJtfNom);
        
        this.inscriptionGauchePrenom.add(this.inscriptionPanelPrenomInvalide, BorderLayout.WEST);  
        this.inscriptionMainPanel.add(this.inscriptionGauchePrenom);
        this.inscriptionMainPanel.add(this.inscriptionJtfPrenom);
        
        this.inscriptionMainPanel.add(this.inscriptionLblDateNaiss);
        this.inscriptionMainPanel.add(this.inscriptionGauche2);
        this.inscriptionMainPanel.add(this.inscriptionPanelDateNaiss);
        
        this.inscriptionGaucheMail.add(this.inscriptionPanelMailInvalide, BorderLayout.WEST);  
        this.inscriptionMainPanel.add(this.inscriptionGaucheMail);
        this.inscriptionMainPanel.add(this.inscriptionJtfMail);
        
        this.inscriptionGauche.add(this.inscriptionPanelLblMdpVoir, BorderLayout.WEST);   
        this.inscriptionGauche2.add(this.inscriptionPanelDateNaiss, BorderLayout.WEST);
        
        this.inscriptionMainPanel.add(this.inscriptionGauche);
        this.inscriptionMainPanel.add(this.inscriptionJtfMdp);
        this.inscriptionMainPanel.add(this.inscriptionLblConfirmMdp);
        this.inscriptionMainPanel.add(this.inscriptionJtfConfirmMdp);
        this.inscriptionMainPanel.add(this.inscriptionButtonPanel);
        
        this.inscriptionLblNomInvalide.setVisible(false);
        this.inscriptionLblPrenomInvalide.setVisible(false);
        this.inscriptionLblMailInvalide.setVisible(false);
        this.inscriptionBtnSeConnecter.setVisible(false);
        this.inscriptionStringMdp.setVisible(false);
        
          
    }
    
	public VueInscription(String unEmail) {
    	
        this.inscriptionCompteur = 0 ;
        this.mainFont = new Font("Arial", Font.BOLD, 20);
        this.mainTitre = new Font("Arial", Font.BOLD, 15);
       
    	this.inscriptionJourAujourdhui = LocalDate.now().getDayOfMonth();
        this.inscriptionMoisAujourdhui = LocalDate.now().getMonthValue();
        this.inscriptionAnneeAujourdhui = LocalDate.now().getYear();
        String anneetransformString = Integer.toString(this.inscriptionAnneeAujourdhui).substring(2, 4);
        int annee2char = Integer.parseInt(anneetransformString) + 1;
        String[] jourString = new String[31];
        String[] moisString = new String[this.inscriptionMoisAujourdhui];
        String[] anneeString = new String[100 + annee2char];
        // Remplissage des tableaux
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
        this.inscriptionMainPanelAvecEmail = new JPanel();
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
        this.inscriptionLblMail = new JLabel(" Email ");
        this.inscriptionJtfMail = new JTextField();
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
        this.inscriptionLblMail.setForeground(Color.WHITE);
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
		this.inscriptionJtfMail.setText(unEmail);
		this.inscriptionJtfMail.setForeground(Color.BLACK);
		this.inscriptionJtfMail.setEnabled(false);
        this.inscriptionLblMessage.setFont(mainFont);
        this.inscriptionLblNom.setFont(mainTitre);
        this.inscriptionLblPrenom.setFont(mainTitre);
        this.inscriptionLblDateNaiss.setFont(mainTitre);
        this.inscriptionLblMail.setFont(mainTitre);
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
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionLblNom);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionJtfNom);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionLblPrenom);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionJtfPrenom);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionLblDateNaiss);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionGauche2);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionPanelDateNaiss);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionLblMail);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionJtfMail);
        this.inscriptionGauche.add(this.inscriptionPanelLblMdpVoir, BorderLayout.WEST);
        this.inscriptionGauche2.add(this.inscriptionPanelDateNaiss, BorderLayout.WEST);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionGauche);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionJtfMdp);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionLblConfirmMdp);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionJtfConfirmMdp);
        this.inscriptionMainPanelAvecEmail.add(this.inscriptionButtonPanel);
                
    }
    
      
	public JLabel getInscriptionLabelAnnee() {
		return inscriptionLabelAnnee;
	}

	public JLabel getInscriptionLabelMois() {
		return inscriptionLabelMois;
	}

	public JLabel getInscriptionLabelJour() {
		return inscriptionLabelJour;
	}

	public JButton getInscriptionBtnSeConnecter() {
		return inscriptionBtnSeConnecter;
	}

	public void setInscriptionLabelAnnee(JLabel inscriptionLabelAnnee) {
		this.inscriptionLabelAnnee = inscriptionLabelAnnee;
	}

	public void setInscriptionLabelMois(JLabel inscriptionLabelMois) {
		this.inscriptionLabelMois = inscriptionLabelMois;
	}

	public void setInscriptionLabelJour(JLabel inscriptionLabelJour) {
		this.inscriptionLabelJour = inscriptionLabelJour;
	}

	public void setInscriptionBtnSeConnecter(JButton inscriptionBtnSeConnecter) {
		this.inscriptionBtnSeConnecter = inscriptionBtnSeConnecter;
	}

	public JPanel getVueInscription() {
		return inscriptionMainPanel;
	}
	
	public JPanel getInscriptionMainPanel() {
		return inscriptionMainPanel;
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

	public void setInscriptionMainPanelAvecEmail(JPanel inscriptionMainPanelAvecEmail) {
		this.inscriptionMainPanelAvecEmail = inscriptionMainPanelAvecEmail;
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

	public void setInscriptionJtfEmail(JTextField inscriptionJtfMail) {
		this.inscriptionJtfMail = inscriptionJtfMail;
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

	public void setInscriptionLblMail(JLabel inscriptionLblMail) {
		this.inscriptionLblMail = inscriptionLblMail;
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

	public void setInscriptionConfirmMdp(String inscriptionConfirmMdp) {
		this.inscriptionConfirmMdp = inscriptionConfirmMdp;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Font getMainFont() {
		return mainFont;
	}

	public void setInscriptionCompteur(int inscriptionCompteur) {
		this.inscriptionCompteur = inscriptionCompteur;
	}

	public void setInscriptionMdp(String inscriptionMdp) {
		this.inscriptionMdp = inscriptionMdp;
	}

	public Font getMainTitre() {
		return mainTitre;
	}

	public JPanel getInscriptionMainPanelAvecEmail() {
		return inscriptionMainPanelAvecEmail;
	}

	public JPanel getInscriptionButtonPanel() {
		return inscriptionButtonPanel;
	}

	public JPanel getInscriptionGauche() {
		return inscriptionGauche;
	}

	public JPanel getInscriptionGauche2() {
		return inscriptionGauche2;
	}

	public JPanel getInscriptionPanelLblMdpVoir() {
		return inscriptionPanelLblMdpVoir;
	}

	public JPanel getInscriptionPanelDateNaiss() {
		return inscriptionPanelDateNaiss;
	}

	public JTextField getInscriptionJtfNom() {
		return inscriptionJtfNom;
	}

	public JTextField getInscriptionJtfPrenom() {
		return inscriptionJtfPrenom;
	}

	public JTextField getInscriptionJtfMail() {
		return inscriptionJtfMail;
	}

	public JPanel getInscriptionGaucheMail() {
		return inscriptionGaucheMail;
	}

	public JPanel getInscriptionPanelMailInvalide() {
		return inscriptionPanelMailInvalide;
	}

	public JLabel getInscriptionLblMail() {
		return inscriptionLblMail;
	}

	public JLabel getInscriptionLblMailInvalide() {
		return inscriptionLblMailInvalide;
	}

	public void setInscriptionGaucheMail(JPanel inscriptionGaucheMail) {
		this.inscriptionGaucheMail = inscriptionGaucheMail;
	}

	public void setInscriptionPanelMailInvalide(JPanel inscriptionPanelMailInvalide) {
		this.inscriptionPanelMailInvalide = inscriptionPanelMailInvalide;
	}

	public void setInscriptionJtfMail(JTextField inscriptionJtfMail) {
		this.inscriptionJtfMail = inscriptionJtfMail;
	}

	public void setInscriptionLblMailInvalide(JLabel inscriptionLblMailInvalide) {
		this.inscriptionLblMailInvalide = inscriptionLblMailInvalide;
	}

	public JTextField getInscriptionJtfMdpAffiche() {
		return inscriptionJtfMdpAffiche;
	}

	public JTextField getInscriptionJtfConfirmMdpAffiche() {
		return inscriptionJtfConfirmMdpAffiche;
	}

	public JComboBox<String> getInscriptionComboBoxJour() {
		return inscriptionComboBoxJour;
	}

	public JComboBox<String> getInscriptionComboBoxMois() {
		return inscriptionComboBoxMois;
	}

	public JComboBox<String> getInscriptionComboBoxAnnee() {
		return inscriptionComboBoxAnnee;
	}

	public JPasswordField getInscriptionJtfMdp() {
		return inscriptionJtfMdp;
	}

	public JPasswordField getInscriptionJtfConfirmMdp() {
		return inscriptionJtfConfirmMdp;
	}

	public JLabel getInscriptionLblMessage() {
		return inscriptionLblMessage;
	}

	public JLabel getInscriptionLblNom() {
		return inscriptionLblNom;
	}

	public JLabel getInscriptionLblPrenom() {
		return inscriptionLblPrenom;
	}

	public JLabel getInscriptionLblDateNaiss() {
		return inscriptionLblDateNaiss;
	}

	public JLabel getInscriptionLblMdp() {
		return inscriptionLblMdp;
	}

	public JLabel getInscriptionLblConfirmMdp() {
		return inscriptionLblConfirmMdp;
	}

	public JButton getInscriptionBtnInscription() {
		return inscriptionBtnInscription;
	}

	public JButton getInscriptionBtnQuitter() {
		return inscriptionBtnQuitter;
	}

	public JButton getInscriptionBtnVoirMdp() {
		return inscriptionBtnVoirMdp;
	}

	public int getInscriptionCompteur() {
		return inscriptionCompteur;
	}

	public String getInscriptionMdp() {
		return inscriptionMdp;
	}

	public String getInscriptionConfirmMdp() {
		return inscriptionConfirmMdp;
	}

	public int getInscriptionJourAujourdhui() {
		return inscriptionJourAujourdhui;
	}

	public int getInscriptionMoisAujourdhui() {
		return inscriptionMoisAujourdhui;
	}

	public int getInscriptionAnneeAujourdhui() {
		return inscriptionAnneeAujourdhui;
	}

	public JPanel getInscriptionGaucheNom() {
		return inscriptionGaucheNom;
	}

	public JPanel getInscriptionPanelNomInvalide() {
		return inscriptionPanelNomInvalide;
	}

	public JLabel getInscriptionLblNomInvalide() {
		return inscriptionLblNomInvalide;
	}

	public void setInscriptionGaucheNom(JPanel inscriptionGaucheNom) {
		this.inscriptionGaucheNom = inscriptionGaucheNom;
	}

	public void setInscriptionPanelNomInvalide(JPanel inscriptionPanelNomInvalide) {
		this.inscriptionPanelNomInvalide = inscriptionPanelNomInvalide;
	}

	public void setInscriptionLblNomInvalide(JLabel inscriptionLblNomInvalide) {
		this.inscriptionLblNomInvalide = inscriptionLblNomInvalide;
	}

	public JPanel getInscriptionGauchePrenom() {
		return inscriptionGauchePrenom;
	}

	public JPanel getInscriptionPanelPrenomInvalide() {
		return inscriptionPanelPrenomInvalide;
	}

	public JLabel getInscriptionLblPrenomInvalide() {
		return inscriptionLblPrenomInvalide;
	}

	public void setInscriptionGauchePrenom(JPanel inscriptionGauchePrenom) {
		this.inscriptionGauchePrenom = inscriptionGauchePrenom;
	}

	public void setInscriptionPanelPrenomInvalide(JPanel inscriptionPanelPrenomInvalide) {
		this.inscriptionPanelPrenomInvalide = inscriptionPanelPrenomInvalide;
	}

	public void setInscriptionLblPrenomInvalide(JLabel inscriptionLblPrenomInvalide) {
		this.inscriptionLblPrenomInvalide = inscriptionLblPrenomInvalide;
	}
	
    public JLabel getInscriptionStringMdp() {
		return inscriptionStringMdp;
	}

	public void setInscriptionStringMdp(JLabel inscriptionStringMdp) {
		this.inscriptionStringMdp = inscriptionStringMdp;
	}

	public boolean isInscriptionJOptionPaneVisible() {
		return inscriptionJOptionPaneVisible;
	}

	public boolean isInscriptionJOptionPaneVisibleVoir() {
		return inscriptionJOptionPaneVisibleVoir;
	}

	public void setInscriptionJOptionPaneVisible(boolean inscriptionJOptionPaneVisible) {
		this.inscriptionJOptionPaneVisible = inscriptionJOptionPaneVisible;
	}

	public void setInscriptionJOptionPaneVisibleVoir(boolean inscriptionJOptionPaneVisibleVoir) {
		this.inscriptionJOptionPaneVisibleVoir = inscriptionJOptionPaneVisibleVoir;
	}
	
}
