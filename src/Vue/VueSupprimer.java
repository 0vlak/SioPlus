package Vue;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;


import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VueSupprimer extends JPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Font mainFont ;
	
	private JPanel supprimerMainPanel;
	private JPanel supprimerPanel1;
	private JPanel supprimerPanel2;
	private JPanel supprimerPanel3;
	private JTextField supprimerJtfEmail;
	private JLabel supprimerLblMessage;
	private JLabel supprimerLblEmail;
	private JButton supprimerBtnRechercher;
	private JButton supprimerBtnQuitter;
	
	public VueSupprimer() {
		
		// Initialisation de la partie Recherche
		this.supprimerMainPanel = new JPanel();
		this.supprimerPanel1 = new JPanel();
		this.supprimerPanel2 = new JPanel();
		this.supprimerPanel3 = new JPanel();
		this.supprimerLblMessage = new JLabel("SUPPRIMER UTILISATEUR");
		this.supprimerLblEmail = new JLabel("Email :");
		this.supprimerJtfEmail = new JTextField();
		this.supprimerBtnRechercher = new JButton("Supprimer");
		this.supprimerBtnQuitter = new JButton("Quitter");
		
	    // Style pour Recherche
		this.supprimerPanel3.setLayout(new GridLayout(0 , 1));
		this.supprimerMainPanel.setBackground(Color.DARK_GRAY);
		this.supprimerPanel1.setBackground(Color.DARK_GRAY);
		this.supprimerPanel2.setBackground(Color.DARK_GRAY);
		this.supprimerPanel3.setBackground(Color.DARK_GRAY);
		this.supprimerLblMessage.setForeground(Color.RED);
		this.supprimerLblEmail.setForeground(Color.WHITE);
		this.supprimerLblMessage.setFont(mainFont);
		
		// Ajout des composants pour Recherche
		this.supprimerPanel1.add(this.supprimerLblMessage);
		this.supprimerPanel2.add(this.supprimerBtnRechercher);
		this.supprimerPanel2.add(this.supprimerBtnQuitter);
		this.supprimerPanel3.add(this.supprimerPanel1);
		this.supprimerPanel3.add(this.supprimerLblEmail);
		this.supprimerPanel3.add(this.supprimerJtfEmail);
		this.supprimerPanel3.add(this.supprimerPanel2);
		this.supprimerMainPanel.add(this.supprimerPanel3);
					
		// Style pour Supprimer
		this.supprimerLblMessage.setForeground(Color.RED);
		this.supprimerLblMessage.setFont(mainFont);
		
	}
	
	public JPanel getVueSupprimer() {
		return supprimerMainPanel ;
	}

	public JPanel getSupprimerMainPanel() {
		return supprimerMainPanel;
	}

	public JPanel getSupprimerPanel1() {
		return supprimerPanel1;
	}

	public JPanel getSupprimerPanel2() {
		return supprimerPanel2;
	}

	public JPanel getSupprimerPanel3() {
		return supprimerPanel3;
	}

	public JTextField getSupprimerJtfEmail() {
		return supprimerJtfEmail;
	}

	public JLabel getSupprimerLblMessage() {
		return supprimerLblMessage;
	}

	public JLabel getSupprimerLblEmail() {
		return supprimerLblEmail;
	}

	public JButton getSupprimerBtnRechercher() {
		return supprimerBtnRechercher;
	}

	public JButton getSupprimerBtnQuitter() {
		return supprimerBtnQuitter;
	}

	

}

