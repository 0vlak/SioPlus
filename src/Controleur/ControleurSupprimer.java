package Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import Modele.Modele;
import Vue.VueSupprimer;

public class ControleurSupprimer implements ActionListener {
	
	private VueSupprimer supprimer ;
	private JFrame uneFenetre;
	
	public ControleurSupprimer(JFrame uneFenetre) {
		
		this.uneFenetre = uneFenetre ;
		this.supprimer = new VueSupprimer();
		
		this.supprimer.getSupprimerJtfEmail().addActionListener(this);
		this.supprimer.getSupprimerBtnQuitter().addActionListener(this);
		this.supprimer.getSupprimerBtnRechercher().addActionListener(this);
		
		this.uneFenetre.getContentPane().add(this.supprimer.getSupprimerMainPanel());
		this.uneFenetre.revalidate();
		this.uneFenetre.repaint();
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Admin pour Rechercher est appuy� , demande de fermer le panel
		if(e.getSource() == this.supprimer.getSupprimerBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fen�tre ?", "Fermeture", JOptionPane.YES_NO_OPTION);         
			// Si l'utilisateur confirme la fermeture
			if (confirm == JOptionPane.YES_OPTION) {
				this.uneFenetre.remove(this.supprimer.getVueSupprimer());
				this.supprimer.getSupprimerJtfEmail().setText("");
				this.uneFenetre.revalidate();
				this.uneFenetre.repaint();
				new ControleurAdmin(this.uneFenetre);
			}
			else {
            	// L'utilisateur ne confirme pas
            	// Ne rien faire
			}
		}
		// Si le bouton Supprimer du panel Recherche pour Supprimer est appuy� , r�cup�ration du e-mail
		if (e.getSource() == this.supprimer.getSupprimerBtnRechercher()) {
			String email = this.supprimer.getSupprimerJtfEmail().getText();
			// Si l'e-mail est vide , affiche une erreur
			if (!Modele.estPasVide(email)) {
			} 
			else {
				//L'e-mail n'est pas vide
				// Si l'e-mail ne respecte pas les conditions
				if(!Modele.isEmailValid(email)) {
				}
				else {
					// L'e-mail respecte les conditions , demande la confirmation de recherche
					String message = "Email : " + email ;
					int confirm = JOptionPane.showConfirmDialog(null, message + "\n\nVerifiez que l'e-mail est valide.", "Confirmation", JOptionPane.YES_NO_OPTION);
					// Si l'utilisateur confirme la recherche
					if (confirm == JOptionPane.YES_OPTION) {
						if(Modele.verifPersonneViaEmailBoolean(email)) {
							Modele.supprimerUtilisateur(email);	
						}
						else {
							JOptionPane.showMessageDialog(null, "Aucun utilisateur avec cet e-mail est associ�.");
						}
						this.supprimer.getSupprimerJtfEmail().setText("");

					} 
					else {
						//L'utilisateur ne confirme pas
						// Ne rien faire
		            }
            	}
            }
        }
		
	}

}
