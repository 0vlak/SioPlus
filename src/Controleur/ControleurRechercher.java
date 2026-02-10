package Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import Modele.Modele;
import Vue.VueRechercher;



public class ControleurRechercher implements ActionListener {
	
	private JFrame uneFenetre ;
	private VueRechercher rechercher ;
	
	public ControleurRechercher(JFrame uneFenetre) {
		
		
		this.uneFenetre = uneFenetre ;
		this.rechercher = new VueRechercher();
		
		this.rechercher.getRechercherJtfEmail().addActionListener(this);
		this.rechercher.getRechercherBtnQuitter().addActionListener(this);
		this.rechercher.getRechercherBtnRechercher().addActionListener(this);
		
		this.uneFenetre.getContentPane().add(this.rechercher.getRechercherMainPanel());
		this.uneFenetre.revalidate();
		this.uneFenetre.repaint();
		
	}
	

	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Admin pour Rechercher est appuy� , demande de fermer le panel
		if(e.getSource() == this.rechercher.getRechercherBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fen�tre ?", "Fermeture", JOptionPane.YES_NO_OPTION);         
			// Si l'utilisateur confirme la fermeture
			if (confirm == JOptionPane.YES_OPTION) {
				this.uneFenetre.remove(this.rechercher.getVueRechercher());
				this.rechercher.getRechercherJtfEmail().setText("");
				this.uneFenetre.revalidate();
				this.uneFenetre.repaint();
				new ControleurAdmin(this.uneFenetre);
			}
			else {
            	// L'utilisateur ne confirme pas
            	// Ne rien faire
			}
		}
		// Si le bouton Rechercher du panel Admin pour Rechecher est appuy� , r�cup�ration du e-mail
		if (e.getSource() == this.rechercher.getRechercherBtnRechercher()) {
			String email = this.rechercher.getRechercherJtfEmail().getText();
			// Si l'e-mail est vide , affiche une erreur
			if (!Modele.estPasVide(email)) {
			} 
			else {
				// L'e-mail n'est pas vide
				// Si l'e-mail ne respecte pas les conditions , affiche une erreur
				if(!Modele.isEmailValid(email)) {	
				}
				else {
					// L'e-mail respecte les conditions , demande la confirmation de la recherche
					String message = "E-mail : " + email ;
					int confirm = JOptionPane.showConfirmDialog(null, message + "\n\nVerifiez que l'e-mail est valide.", "Confirmation", JOptionPane.YES_NO_OPTION);
					// Si l'utilisateur confirme la recherche
					if (confirm == JOptionPane.YES_OPTION) {
						Modele.verifPersonneViaEmail(email);
					} 
					else {
						// L'utilisateur ne confirme pas
						// Ne rien faire
		            }
            	}
            }
        }
		
	}
}
