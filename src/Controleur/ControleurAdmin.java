package Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import Modele.Modele;
import Vue.VueAdmin;

public class ControleurAdmin implements ActionListener {
	
	private JFrame uneFenetre ;
	private VueAdmin admin ;
	
	public ControleurAdmin(JFrame uneFenetre) {
		
		this.uneFenetre = uneFenetre ;
		this.uneFenetre.setResizable(true);
	    this.uneFenetre.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.admin = new VueAdmin();
		
		this.admin.getAdminListe().addActionListener(this.admin.getAdminListe());
		this.admin.getAdminBtnConfirmer().addActionListener(this);
		this.admin.getAdminBtnQuitter().addActionListener(this);
		this.admin.getAdminInscriptionBtnAjouter().addActionListener(this);
		this.admin.getAdminInscriptionBtnQuitter().addActionListener(this);
		
		this.uneFenetre.add(this.admin.getVueAdmin());
		this.uneFenetre.repaint();
		this.uneFenetre.validate();
	}
	
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Admin est appuyé , demande de fermer le panel
		if(e.getSource() == this.admin.getAdminBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nSe déconnecter ?", "Déconnexion administrateur", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture du panel
            if (confirm == JOptionPane.YES_OPTION) {
            	JOptionPane.showMessageDialog(null, "Déconnecté de l'interface administrateur.");
            	this.uneFenetre.getContentPane().remove(this.admin.getVueAdmin());
		        this.uneFenetre.getContentPane().repaint();
		        this.uneFenetre.getContentPane().revalidate();
		        new ControleurConnexion(this.uneFenetre);
            }
            else {
            	// L'utilisateur ne confirme pas la fermeture
            	// Ne rien faire
            }
		}
		// Si le bouton Confirmer du panel Admin est appuyé
		if(e.getSource() == this.admin.getAdminBtnConfirmer()) {
			// Si Ajouter un utilisateur est sélectionné , bascule sur le panel ajouter un utlisateur
			if(this.admin.getAdminListe().getSelectedItem().toString() == "Partie Utilisateur") {
				this.uneFenetre.remove(this.admin.getVueAdmin());
		        this.uneFenetre.repaint();
		        this.uneFenetre.revalidate();
		        new ControleurAfficherUtilisateur(this.uneFenetre);
			} 
			else {
				if(this.admin.getAdminListe().getSelectedItem().toString() == "Partie Acteur") {
					this.uneFenetre.remove(this.admin.getVueAdmin());
					this.uneFenetre.repaint();
					this.uneFenetre.revalidate();
					new ControleurAfficherActeur(this.uneFenetre);
				}
				else {
					if(this.admin.getAdminListe().getSelectedItem().toString() == "Voir les logs") {
						this.uneFenetre.remove(this.admin.getVueAdmin());
						this.uneFenetre.repaint();
						this.uneFenetre.revalidate();
						new ControleurAfficherLogs(this.uneFenetre);
					}
					else {
						if(this.admin.getAdminListe().getSelectedItem().toString() == "Telecharger les logs") {
							Modele.telechargerLogsEnCSV();
						}								
						else {
							if(this.admin.getAdminListe().getSelectedItem().toString() == "Ouvrir le fichier CSV des logs") {
								Modele.ouvrirFichierLogsCSV();
							}						
							else {
								// Si aucun des choix n'est sélectionné
								// Ne rien faire
							}
						}
					}
				}			
			}
		}		
	}

}
