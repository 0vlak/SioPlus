package Vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Controleur.ControleurConnexion;


public class VueConnexion extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	private JPanel vueConnexion;
	private ControleurConnexion unControleurConnexion ;
	
	
	private JPanel connexionDescriptionPanel;
	private JPanel connexionTextFieldPanel;
	private JPanel connexionImagesPanel;
	private JLabel connexionEmailLabel;
	private JTextField connexionEmailField;
	private JLabel connexionMdpLabel;
	private JPasswordField connexionMdpField;
	private JPanel connexionButtonPanel;
	private JLabel connexionDescriptionLabel;
	private JButton connexionBtnConnexion;
	private JButton connexionBtnConfirmation;
	private JButton connexionBtnInscription;
	private JButton connexionBtnQuitter;
	private int connexionCompteurMdp;
	
	private boolean connexionJOptionPaneVisible;
		
	public VueConnexion() {
				
        this.connexionCompteurMdp = 3 ;
        this.connexionJOptionPaneVisible = false;
        
        // Initialisation        
        this.vueConnexion = new JPanel();     
        this.connexionTextFieldPanel = new JPanel();
        this.connexionDescriptionPanel = new JPanel();
        this.connexionButtonPanel = new JPanel();
        this.connexionImagesPanel = new JPanel();
        this.connexionDescriptionLabel = new JLabel(
                "<html>"
                + "<style type='text/css'>"
                + "div#test { color: red; text-align: center; font-size: 55; }"
                + "div#description {color: white; text-align: right; font-size:35;}"
                + "</style>"
                + "<body>"
                + "<div id='test'>"
                + "&nbsp;&nbsp;&nbsp;SIO+<br><br>"
                + "</div>"
                + "<div id='description'>"
                + "&nbsp;&nbsp;&nbsp;Les plus gros succès français et internationaux, "
                + "les meilleures histoires se trouvent ici.<br>"
                + "<center>Veuillez entrer un email.</center>"
                + "</div>"
                + "</body>"
                + "</html>"
            );
        this.connexionEmailLabel = new JLabel("Email :");
        this.connexionMdpLabel = new JLabel("Mot de passe :");
		this.connexionMdpField = new JPasswordField(20);
        this.connexionEmailField = new JTextField(20);
        this.connexionBtnConnexion = new JButton("Connexion");
        this.connexionBtnConfirmation = new JButton("Confirmer");
        this.connexionBtnInscription = new JButton("Nouveau ?");
        this.connexionBtnQuitter = new JButton("Quitter");
        
        // Style pour Connexion
		this.vueConnexion.setLayout(new BorderLayout());
        this.connexionImagesPanel.setLayout(new FlowLayout());
        this.connexionDescriptionPanel.setLayout(new BorderLayout());
        this.connexionButtonPanel.setLayout(new FlowLayout());
        this.connexionTextFieldPanel.setLayout(new FlowLayout());
        this.connexionButtonPanel.setPreferredSize(new Dimension(4, 120));
	    this.vueConnexion.setBackground(Color.DARK_GRAY);
	    this.connexionDescriptionPanel.setBackground(Color.DARK_GRAY);
	    this.connexionTextFieldPanel.setBackground(Color.DARK_GRAY);
	    this.connexionImagesPanel.setBackground(Color.DARK_GRAY);
	    this.connexionEmailField.setBackground(Color.WHITE);
	    this.connexionButtonPanel.setBackground(Color.DARK_GRAY);
	    this.connexionBtnConnexion.setBackground(Color.GRAY);
	    this.connexionBtnInscription.setBackground(Color.GRAY);
	    this.connexionBtnConfirmation.setBackground(Color.GRAY);
	    this.connexionBtnQuitter.setBackground(Color.GRAY);
	    this.connexionBtnInscription.setForeground(Color.WHITE);
	    this.connexionBtnQuitter.setForeground(Color.WHITE);
		this.connexionMdpField.setForeground(Color.BLACK);
	    this.connexionEmailLabel.setForeground(Color.WHITE);
	    this.connexionMdpLabel.setForeground(Color.WHITE);
	    this.connexionBtnConnexion.setForeground(Color.WHITE);
	    this.connexionBtnConfirmation.setForeground(Color.WHITE);
	    this.connexionBtnConnexion.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.connexionBtnConfirmation.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.connexionBtnInscription.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    this.connexionBtnQuitter.setBorder(BorderFactory.createLineBorder(Color.GRAY, 5));
	    
		// Ajout des composants pour Connexion
        this.connexionTextFieldPanel.add(this.connexionEmailLabel);
        this.connexionTextFieldPanel.add(this.connexionEmailField);
        this.connexionButtonPanel.add(this.connexionBtnConfirmation);
        this.connexionButtonPanel.add(this.connexionBtnInscription);
        this.connexionButtonPanel.add(this.connexionBtnQuitter);
        this.connexionDescriptionPanel.add(this.connexionImagesPanel, BorderLayout.NORTH);
        this.connexionDescriptionPanel.add(this.connexionDescriptionLabel, BorderLayout.CENTER);
        this.connexionDescriptionPanel.add(this.connexionTextFieldPanel, BorderLayout.SOUTH);
        this.vueConnexion.add(this.connexionDescriptionPanel, BorderLayout.CENTER);
        this.vueConnexion.add(this.connexionButtonPanel, BorderLayout.SOUTH);
             
	}
	

	public JPanel getVueConnexion() {
		return vueConnexion;
	}
	

	public boolean isConnexionJOptionPaneVisible() {
		return connexionJOptionPaneVisible;
	}


	public void setConnexionJOptionPaneVisible(boolean connexionJOptionPaneVisible) {
		this.connexionJOptionPaneVisible = connexionJOptionPaneVisible;
	}


	public ControleurConnexion getUnControleurConnexion() {
		return unControleurConnexion;
	}

	public JPanel getConnexionDescriptionPanel() {
		return connexionDescriptionPanel;
	}

	public JPanel getConnexionTextFieldPanel() {
		return connexionTextFieldPanel;
	}

	public JPanel getConnexionImagesPanel() {
		return connexionImagesPanel;
	}

	public JLabel getConnexionEmailLabel() {
		return connexionEmailLabel;
	}

	public JTextField getConnexionEmailField() {
		return connexionEmailField;
	}

	public JLabel getConnexionMdpLabel() {
		return connexionMdpLabel;
	}

	public JPasswordField getConnexionMdpField() {
		return connexionMdpField;
	}

	public JPanel getConnexionButtonPanel() {
		return connexionButtonPanel;
	}

	public JLabel getConnexionDescriptionLabel() {
		return connexionDescriptionLabel;
	}

	public JButton getConnexionBtnConnexion() {
		return connexionBtnConnexion;
	}

	public JButton getConnexionBtnConfirmation() {
		return connexionBtnConfirmation;
	}

	public JButton getConnexionBtnInscription() {
		return connexionBtnInscription;
	}

	public JButton getConnexionBtnQuitter() {
		return connexionBtnQuitter;
	}

	public int getConnexionCompteurMdp() {
		return connexionCompteurMdp;
	}

	public void setConnexionCompteurMdp(int connexionCompteurMdp) {
		this.connexionCompteurMdp = connexionCompteurMdp;
	}
}
