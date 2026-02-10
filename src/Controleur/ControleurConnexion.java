package Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import Modele.Modele;
import Vue.VueConnexion;

public class ControleurConnexion implements ActionListener {
	
	private JFrame uneFenetre ;
	private VueConnexion connexion ;
			
	public ControleurConnexion(JFrame uneFenetre) {
		
		this.uneFenetre = uneFenetre ;
		this.connexion = new VueConnexion() ;
		this.uneFenetre.setSize(1500, 850);
		this.uneFenetre.setResizable(false);
		this.uneFenetre.setLocationRelativeTo(null);
		
		// Photo
        for (int i = 0; i < 6; i++) {
            ImageIcon uneImage = new ImageIcon(Modele.getUnePhoto(i));
            JLabel imageLabel = new JLabel(uneImage);
            this.connexion.getConnexionImagesPanel().add(imageLabel);
        }
		this.connexion.getConnexionBtnQuitter().addActionListener(this);
		this.connexion.getConnexionBtnConfirmation().addActionListener(this);
		this.connexion.getConnexionBtnInscription().addActionListener(this);
		this.connexion.getConnexionBtnConnexion().addActionListener(this);
        // Champ email et mot de passe qui écoutent la touche Entrée
        this.connexion.getConnexionEmailField().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (!connexion.isConnexionJOptionPaneVisible()) {
                        connexion.getConnexionBtnConfirmation().doClick();
                    } 
                    else {
                    	connexion.setConnexionJOptionPaneVisible(false);
                    }
                }
            }
        });
        this.connexion.getConnexionMdpField().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (!connexion.isConnexionJOptionPaneVisible()) {
                        connexion.getConnexionBtnConnexion().doClick();
                    }
                    else {
                    	connexion.setConnexionJOptionPaneVisible(false);
                    }
                }
            }
        });
		this.uneFenetre.getContentPane().add(this.connexion.getVueConnexion());
		this.connexion.getConnexionEmailField().requestFocusInWindow();
		this.uneFenetre.setVisible(true);
	}
        	
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter est appuyé , demande la fermeture
		if(e.getSource() == this.connexion.getConnexionBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fenêtre ?", "Fermeture", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture de la fenêtre
			if (confirm == JOptionPane.YES_OPTION) {
				System.exit(0);
			}
		}
		// Si le bouton Confirmer du panel Connexion est appuyé , récupération de l'email
		if (e.getSource() == this.connexion.getConnexionBtnConfirmation()) {
			String email = this.connexion.getConnexionEmailField().getText();
			// Si l'email est vide , affiche une erreur
			if (!Modele.estPasVide(email)) {
				this.connexion.getConnexionEmailField().requestFocusInWindow();	
				this.connexion.setConnexionJOptionPaneVisible(true);
			} 
			else {
				// L'email n'est pas vide
				// Si l'email ne respecte pas les conditions , affiche une erreur
				if(!Modele.isEmailValid(email)) {
					this.connexion.setConnexionJOptionPaneVisible(true);
					JOptionPane.showMessageDialog(null, "L'addresse mail n'est pas valide.\nVérifier vos informations.");
				}
				else {
					// L'email respecte les conditions
					// Si l'email est dans aucun compte , bascule sur l'inscription avec l'email déjà rempli
					if(!Modele.verifPersonneViaEmailBoolean(email)) {
						this.connexion.setConnexionJOptionPaneVisible(false);
						this.uneFenetre.getContentPane().remove(this.connexion.getVueConnexion());
						this.uneFenetre.getContentPane().repaint();
						this.uneFenetre.getContentPane().revalidate();
						new ControleurInscription(this.uneFenetre , email);
					}
					else {
						// L'email existe dans un compte , champ mot de passe ajouté afin de se connecter
						this.connexion.setConnexionJOptionPaneVisible(false);
				        this.connexion.getConnexionButtonPanel().remove(this.connexion.getConnexionBtnConfirmation());
				        this.connexion.getConnexionButtonPanel().remove(this.connexion.getConnexionBtnInscription());
				        this.connexion.getConnexionButtonPanel().remove(this.connexion.getConnexionBtnQuitter());
						this.connexion.getConnexionButtonPanel().add(this.connexion.getConnexionBtnConnexion());
				        this.connexion.getConnexionButtonPanel().add(this.connexion.getConnexionBtnQuitter());				        
				        this.connexion.getConnexionTextFieldPanel().add(this.connexion.getConnexionMdpLabel());
				        this.connexion.getConnexionTextFieldPanel().add(this.connexion.getConnexionMdpField());
				        this.uneFenetre.getContentPane().repaint();
				        this.uneFenetre.getContentPane().revalidate();
				        this.connexion.getConnexionMdpField().requestFocusInWindow();
					}
				}
			}
		}
		// Si le bouton Inscription du panel Connexion est appuyé , bascule sur l'inscription
		if(e.getSource() == this.connexion.getConnexionBtnInscription()) {
			this.uneFenetre.getContentPane().remove(this.connexion.getVueConnexion());
			this.uneFenetre.getContentPane().revalidate();
			this.uneFenetre.getContentPane().repaint();
			new ControleurInscription(this.uneFenetre);
		}
		// Si le bouton Connexion du panel Connexion , on récupère les valeurs
		if(e.getSource() == this.connexion.getConnexionBtnConnexion()) {
			String email = connexion.getConnexionEmailField().getText();
			char[] mdp = connexion.getConnexionMdpField().getPassword();
			String mdpBrut = new String(mdp);
			// Si tous les champs sont vides , affiche une erreur
			if (!Modele.estPasVide(email, mdpBrut)) {
				this.connexion.setConnexionJOptionPaneVisible(true);
			} 
			else {
				// L'email et le mot de passe ne sont pas vides
				// Si l'email ne respecte pas les conditions , affiche une erreur
				if(!Modele.isEmailValid(email)) {
					this.connexion.setConnexionJOptionPaneVisible(true);

				}
				else {
					// L'email respecte les conditions
					// Si l'email et le mot de passe fournis existent dans la base de données et correspondent à un administrateur , interface administrateur activé
					if(Modele.verificationAdmin(email, mdpBrut)) {
						JOptionPane.showMessageDialog(null, "Interface administrateur activé.");
						this.uneFenetre.getContentPane().remove(this.connexion.getVueConnexion());
						this.uneFenetre.getContentPane().repaint();
						this.uneFenetre.getContentPane().revalidate();
						new ControleurAdmin(uneFenetre);
					}
					else {
						// L'email et le mot de passe ne co rrespondent pas ou l'utilisateur n'est pas un administrateur
						// Si un utilisateur avec l'email et le mot de passe fournis existe dans la base de données , se connecter
						this.connexion.setConnexionJOptionPaneVisible(false);					
						String mdpHashBD = Modele.getPasswordByEmail(email);
						String mdpHashed = Modele.hashPassword(mdpBrut);
						if(mdpHashBD.equals(mdpHashed)) {
							String nom = Modele.getPrenomVerif(email);
							JOptionPane.showMessageDialog(null, "Bienvenue sur SIO+ " + nom);
							this.uneFenetre.getContentPane().remove(this.connexion.getVueConnexion());
							this.uneFenetre.getContentPane().repaint();
							this.uneFenetre.getContentPane().revalidate();
							new ControleurProgramme(this.uneFenetre , Modele.getUtilisateur(email));
							Modele.ajouterLogUtilisateur(Modele.getIdUtilisateur(email));
						    this.uneFenetre.setExtendedState(JFrame.MAXIMIZED_BOTH);

						}
						else {
							// L'email et/ou le mot de passe est incorrect
							// Si le compteur mot de passe est �gal ou inférieur à 0 , fermeture de la fenêtre
							if(this.connexion.getConnexionCompteurMdp() <= 0) {
								JOptionPane.showMessageDialog(null,  "Trop de tentatives effectués. \nFermeture de l'application.");
								System.exit(0);
							}
							else {
								// Affiche mot de passe incorrect avec le nombre de tentatives restantes
								JOptionPane.showMessageDialog(null,  "Mot de passe incorrect. ("+this.connexion.getConnexionCompteurMdp()+")");
								this.connexion.setConnexionCompteurMdp(this.connexion.getConnexionCompteurMdp() - 1);
								this.connexion.setConnexionJOptionPaneVisible(true);
								
							}
						}
					}
				}
			}
		}
	}
}
