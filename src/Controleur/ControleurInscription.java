package Controleur;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Arrays;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Modele.Modele;
import Vue.VueConnexion;
import Vue.VueInscription;

public class ControleurInscription implements ActionListener, FocusListener {
	
	private JFrame uneFenetre ;
	private VueInscription inscription ;
	private VueConnexion connexion ;
	private boolean verif ;
	
	public ControleurInscription(JFrame uneFenetre) {
			
		this.uneFenetre = uneFenetre ;
		this.inscription = new VueInscription();
		this.connexion = new VueConnexion();
			
        this.inscription.getInscriptionJtfMail().addFocusListener(this);
        this.inscription.getInscriptionJtfNom().addFocusListener(this);
        this.inscription.getInscriptionJtfPrenom().addFocusListener(this);
        this.inscription.getInscriptionJtfMail().addFocusListener(this);
        
        this.inscription.getInscriptionBtnQuitter().addActionListener(this);
        this.inscription.getInscriptionBtnInscription().addActionListener(this);
        this.inscription.getInscriptionBtnVoirMdp().addActionListener(this);
        this.inscription.getInscriptionBtnSeConnecter().addActionListener(this);
        
        this.inscription.getInscriptionComboBoxJour().addActionListener(this);
        this.inscription.getInscriptionComboBoxMois().addActionListener(this);
        this.inscription.getInscriptionComboBoxAnnee().addActionListener(this);
			
        // Gestion de la touche Entrée pour les composants de la partie "inscription"
        this.inscription.getInscriptionJtfNom().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                }
            }
        });
        
        this.inscription.getInscriptionJtfPrenom().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionComboBoxAnnee().requestFocusInWindow();
                }
            }
        });
        
        this.inscription.getInscriptionComboBoxAnnee().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                	inscription.getInscriptionComboBoxMois().requestFocusInWindow();
                }
            }
        });
        
        this.inscription.getInscriptionComboBoxMois().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionComboBoxJour().requestFocusInWindow();
                }
            }
        });

        this.inscription.getInscriptionComboBoxJour().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                }
            }
        });


        this.inscription.getInscriptionJtfMail().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (inscription.isInscriptionJOptionPaneVisibleVoir()) {
                    	System.out.println("test");
                        inscription.getInscriptionJtfMdpAffiche().requestFocusInWindow();
                    } else {
                        inscription.getInscriptionJtfMdp().requestFocusInWindow();
                    }
                }
            }
        });

        this.inscription.getInscriptionJtfMdp().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (inscription.isInscriptionJOptionPaneVisibleVoir()) {
                        inscription.getInscriptionJtfConfirmMdpAffiche().requestFocusInWindow();
                    } else {
                        inscription.getInscriptionJtfConfirmMdp().requestFocusInWindow();
                    }
                }
            }
        });

        this.inscription.getInscriptionJtfMdpAffiche().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionJtfConfirmMdpAffiche().requestFocusInWindow();
                }
            }
        });

        this.inscription.getInscriptionJtfConfirmMdp().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (!inscription.isInscriptionJOptionPaneVisible()) {
                        inscription.getInscriptionBtnInscription().doClick();
                    } else {
                        inscription.setInscriptionJOptionPaneVisible(false);
                    }
                }
            }
        });

        this.inscription.getInscriptionJtfConfirmMdpAffiche().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (!inscription.isInscriptionJOptionPaneVisible()) {
                        inscription.getInscriptionBtnInscription().doClick();
                    } else {
                    	inscription.setInscriptionJOptionPaneVisible(false);
                    }
                }
            }
        });
        
        this.inscription.getInscriptionJtfNom().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                String nom = inscription.getInscriptionJtfNom().getText();
                if (!Modele.verifNom(nom)) {
                	 nom = inscription.getInscriptionJtfNom().getText();
                	if(nom.length() == 0) {
                		inscription.getInscriptionLblNomInvalide().setForeground(Color.RED);
                		inscription.getInscriptionLblNomInvalide().setText("Veuillez saisir un nom.");
	                    inscription.getInscriptionLblNomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfNom().requestFocusInWindow();
                	}
                	else {
                		inscription.getInscriptionLblNomInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblNomInvalide().setText("Ce nom n'est pas valide");
	                    inscription.getInscriptionLblNomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfNom().requestFocusInWindow();
                	}
                } else {
                	inscription.getInscriptionLblNomInvalide().setText("✅");
                	inscription.getInscriptionLblNomInvalide().setForeground(Color.GREEN);
                }
            }
        });
        
        this.inscription.getInscriptionJtfPrenom().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementPrenom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementPrenom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementPrenom() {
                String prenom = inscription.getInscriptionJtfPrenom().getText();
                if (!Modele.verifPrenom(prenom)) {
                	 prenom = inscription.getInscriptionJtfPrenom().getText();
                	if(prenom.length() == 0) {
                		inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
                		inscription.getInscriptionLblPrenomInvalide().setText("Veuillez saisir un prénom.");
	                    inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                	}
                	else {
                		inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblPrenomInvalide().setText("Ce prénom n'est pas valide.");
	                    inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                	}
                } else {
                	inscription.getInscriptionLblPrenomInvalide().setText("✅");
                	inscription.getInscriptionLblPrenomInvalide().setForeground(Color.GREEN);
                }
            }
        });
        
        this.inscription.getInscriptionJtfMail().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementEmail();
            }

            public void removeUpdate(DocumentEvent e) {
                changementEmail();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementEmail() {
                String email = inscription.getInscriptionJtfMail().getText();
                if (!Modele.isEmailValid(email)) {
                	 email = inscription.getInscriptionJtfMail().getText();
                	if(email.length() == 0) {
                		inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
                		inscription.getInscriptionLblMailInvalide().setText("Veuillez saisir une adresse mail.");
                		inscription.getInscriptionBtnSeConnecter().setVisible(false);
	                    inscription.getInscriptionLblMailInvalide().setVisible(true);
	                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                	}
                	else {
                		inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail n'est pas valide. (Exemple@exemple.fr)");
	                    inscription.getInscriptionLblMailInvalide().setVisible(true);
	                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                	}
                } 
                else {
                    if(Modele.verifPersonneViaEmailBoolean(email)) {
                		inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail est déjà utilisé.");
	                    inscription.getInscriptionBtnSeConnecter().setVisible(true);
	                    inscription.getInscriptionLblMailInvalide().setVisible(true);
	                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                    }
                    else {
                    	inscription.getInscriptionLblMailInvalide().setText("✅");
                    	inscription.getInscriptionBtnSeConnecter().setVisible(false);
                    	inscription.getInscriptionLblMailInvalide().setForeground(Color.GREEN);
                    }
                }
            }
        });
        
        this.inscription.getInscriptionJtfMdp().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void removeUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementMdp() {
            	String mdp = new String(inscription.getInscriptionJtfMdp().getPassword());
            	String confirmMdp = new String(inscription.getInscriptionJtfConfirmMdp().getPassword());
                if (!Modele.isStrongPassword(inscription , mdp)) {
                	inscription.getInscriptionStringMdp().setForeground(Color.RED);
                	inscription.getInscriptionStringMdp().setVisible(true);
                } 
                else {
                    if(!Modele.correspondMotDePasse(inscription , mdp , confirmMdp)) {      		
                    }
                    else {
                        inscription.getInscriptionStringMdp().setText("✅");
                        inscription.getInscriptionStringMdp().setForeground(Color.GREEN);
                	}
                }
            }
        });
        
        this.inscription.getInscriptionJtfMdpAffiche().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void removeUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementMdp() {
            	String mdp = new String(inscription.getInscriptionJtfMdpAffiche().getText());
            	String confirmMdp = new String(inscription.getInscriptionJtfConfirmMdpAffiche().getText());
                if (!Modele.isStrongPassword(inscription , mdp)) {
                	inscription.getInscriptionStringMdp().setForeground(Color.RED);
                	inscription.getInscriptionStringMdp().setVisible(true);
                } 
                else {
                    if(!Modele.correspondMotDePasse(inscription , mdp , confirmMdp)) {      		
                    }
                    else {
                        inscription.getInscriptionStringMdp().setText("✅");
                        inscription.getInscriptionStringMdp().setForeground(Color.GREEN);
                	}
                }
            }
        });
        
        this.inscription.getInscriptionJtfConfirmMdp().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void removeUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementMdp() {
            	String mdp = new String(inscription.getInscriptionJtfMdp().getPassword());
            	String confirmMdp = new String(inscription.getInscriptionJtfConfirmMdp().getPassword());
                if (!Modele.isStrongPassword(inscription , mdp)) {
                	inscription.getInscriptionStringMdp().setForeground(Color.RED);
                	inscription.getInscriptionStringMdp().setVisible(true);
                } 
                else {
                    if(!Modele.correspondMotDePasse(inscription , mdp , confirmMdp)) {      		
                    }
                    else {
                        inscription.getInscriptionStringMdp().setText("✅");
                        inscription.getInscriptionStringMdp().setForeground(Color.GREEN);
                	}
                }
            }
        });
        
        this.inscription.getInscriptionJtfConfirmMdpAffiche().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void removeUpdate(DocumentEvent e) {
                changementMdp();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementMdp() {
            	String mdp = new String(inscription.getInscriptionJtfMdpAffiche().getText());
            	String confirmMdp = new String(inscription.getInscriptionJtfConfirmMdpAffiche().getText());
                if (!Modele.isStrongPassword(inscription , mdp)) {
                	inscription.getInscriptionStringMdp().setForeground(Color.RED);
                	inscription.getInscriptionStringMdp().setVisible(true);
                } 
                else {
                    if(!Modele.correspondMotDePasse(inscription , mdp , confirmMdp)) {      		
                    }
                    else {
                        inscription.getInscriptionStringMdp().setText("✅");
                        inscription.getInscriptionStringMdp().setForeground(Color.GREEN);
                	}
                }
            }
        });
        
        this.uneFenetre.add(this.inscription.getVueInscription());
        this.inscription.getInscriptionJtfNom().requestFocusInWindow();
        this.uneFenetre.validate();
        this.uneFenetre.repaint();
	}
			
	public ControleurInscription(JFrame uneFenetre , String unEmail) {
		
		this.uneFenetre = uneFenetre ;
		this.inscription = new VueInscription();
		this.connexion = new VueConnexion();
		
		this.inscription.getInscriptionJtfMail().setText(unEmail);
		this.inscription.getInscriptionJtfMail().setForeground(Color.BLACK);
		this.inscription.getInscriptionJtfMail().setEnabled(false);
			
        this.inscription.getInscriptionJtfMail().addFocusListener(this);
        this.inscription.getInscriptionJtfNom().addFocusListener(this);
        this.inscription.getInscriptionJtfPrenom().addFocusListener(this);
        this.inscription.getInscriptionJtfMail().addFocusListener(this);
        
        this.inscription.getInscriptionBtnQuitter().addActionListener(this);
        this.inscription.getInscriptionBtnInscription().addActionListener(this);
        this.inscription.getInscriptionBtnVoirMdp().addActionListener(this);
        this.inscription.getInscriptionComboBoxJour().addActionListener(this);
        this.inscription.getInscriptionComboBoxMois().addActionListener(this);
        this.inscription.getInscriptionComboBoxAnnee().addActionListener(this);
		
        this.uneFenetre.add(this.inscription.getVueInscription());
        this.uneFenetre.validate();
        this.uneFenetre.repaint();
        this.inscription.getInscriptionJtfNom().requestFocusInWindow();
		
        // Gestion de la touche Entrée pour les composants de la partie "inscription"
        this.inscription.getInscriptionJtfNom().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                }
            }
        });
        
        this.inscription.getInscriptionJtfPrenom().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionComboBoxJour().requestFocusInWindow();
                }
            }
        });

        this.inscription.getInscriptionComboBoxJour().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionComboBoxMois().requestFocusInWindow();
                }
            }
        });

        this.inscription.getInscriptionComboBoxMois().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionComboBoxAnnee().requestFocusInWindow();
                }
            }
        });

        this.inscription.getInscriptionComboBoxAnnee().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (inscription.isInscriptionJOptionPaneVisibleVoir()) {
                        inscription.getInscriptionJtfMdpAffiche().requestFocusInWindow();
                    } else {
                        inscription.getInscriptionJtfMdp().requestFocusInWindow();
                    }
                }
            }
        });

        this.inscription.getInscriptionJtfMdp().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (inscription.isInscriptionJOptionPaneVisibleVoir()) {
                        inscription.getInscriptionJtfConfirmMdpAffiche().requestFocusInWindow();
                    } else {
                        inscription.getInscriptionJtfConfirmMdp().requestFocusInWindow();
                    }
                }
            }
        });

        this.inscription.getInscriptionJtfMdpAffiche().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    inscription.getInscriptionJtfConfirmMdpAffiche().requestFocusInWindow();
                }
            }
        });

        this.inscription.getInscriptionJtfConfirmMdp().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (!inscription.isInscriptionJOptionPaneVisible()) {
                        inscription.getInscriptionBtnInscription().doClick();
                    } else {
                        inscription.setInscriptionJOptionPaneVisible(false);
                    }
                }
            }
        });

        this.inscription.getInscriptionJtfConfirmMdpAffiche().addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (!inscription.isInscriptionJOptionPaneVisible()) {
                        inscription.getInscriptionBtnInscription().doClick();
                    } else {
                    	inscription.setInscriptionJOptionPaneVisible(false);
                    }
                }
            }
        });
        
        this.inscription.getInscriptionJtfNom().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                String nom = inscription.getInscriptionJtfNom().getText();
                if (!Modele.verifNom(nom)) {
                	 nom = inscription.getInscriptionJtfNom().getText();
                	if(nom.length() == 0) {
                		inscription.getInscriptionLblNomInvalide().setForeground(Color.RED);
                		inscription.getInscriptionLblNomInvalide().setText("Veuillez saisir un nom.");
	                    inscription.getInscriptionLblNomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfNom().requestFocusInWindow();
                	}
                	else {
                		inscription.getInscriptionLblNomInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblNomInvalide().setText("Ce nom n'est pas valide");
	                    inscription.getInscriptionLblNomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfNom().requestFocusInWindow();
                	}
                } else {
                	inscription.getInscriptionLblNomInvalide().setText("✅");
                	inscription.getInscriptionLblNomInvalide().setForeground(Color.GREEN);
                }
            }
        });
        
        this.inscription.getInscriptionJtfPrenom().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementPrenom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementPrenom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementPrenom() {
                String prenom = inscription.getInscriptionJtfPrenom().getText();
                if (!Modele.verifPrenom(prenom)) {
                	 prenom = inscription.getInscriptionJtfPrenom().getText();
                	if(prenom.length() == 0) {
                		inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
                		inscription.getInscriptionLblPrenomInvalide().setText("Veuillez saisir un prénom.");
	                    inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                	}
                	else {
                		inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblPrenomInvalide().setText("Ce prénom n'est pas valide.");
	                    inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                	}
                } else {
                	inscription.getInscriptionLblPrenomInvalide().setText("✅");
                	inscription.getInscriptionLblPrenomInvalide().setForeground(Color.GREEN);
                }
            }
        });
        
        this.inscription.getInscriptionJtfMail().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementEmail();
            }

            public void removeUpdate(DocumentEvent e) {
                changementEmail();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementEmail() {
                String email = inscription.getInscriptionJtfMail().getText();
                if (!Modele.isEmailValid(email)) {
                	 email = inscription.getInscriptionJtfMail().getText();
                	if(email.length() == 0) {
                		inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
                		inscription.getInscriptionLblMailInvalide().setText("Veuillez saisir une adresse mail.");
	                    inscription.getInscriptionLblMailInvalide().setVisible(true);
	                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                	}
                	else {
                		inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail n'est pas valide. (Exemple@exemple.fr)");
	                    inscription.getInscriptionLblMailInvalide().setVisible(true);
	                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                	}
                } 
                else {
                    if(Modele.verifPersonneViaEmailBoolean(email)) {
                		inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
	                    inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail est déjà utilisé.");
	                    inscription.getInscriptionLblMailInvalide().setVisible(true);
	                    inscription.getInscriptionJtfMail().requestFocusInWindow();
                    }
                    else {
                    	inscription.getInscriptionLblMailInvalide().setText("✅");
                    	inscription.getInscriptionLblMailInvalide().setForeground(Color.GREEN);
                    }
                }
            }
        });
	}
	
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Inscription est appuyé, demande de fermer l'inscription
		if(e.getSource() == this.inscription.getInscriptionBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fenêtre ?", "Fermeture", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture de la fenêtre et bascule sur la connexion
            if (confirm == JOptionPane.YES_OPTION) {
            	this.uneFenetre.getContentPane().remove(this.inscription.getVueInscription());
            	this.uneFenetre.getContentPane().revalidate();
            	this.uneFenetre.getContentPane().repaint();
		        new ControleurConnexion(this.uneFenetre);
		        
            }
            else {
            	// Ne rien faire
            }
		}
		// Si le ComboBox annee du panel Inscription est appuyé , récupération de la valeur Année
		if (e.getSource() == this.inscription.getInscriptionComboBoxAnnee()) {
		    String anneeSelectionne = (String) this.inscription.getInscriptionComboBoxAnnee().getSelectedItem();
		    int annee = Integer.parseInt(anneeSelectionne);
		    // Si l'Année est différente de l'année actuelle , mois avec 31 jours et Année avec 12 mois
		    if (annee != this.inscription.getInscriptionAnneeAujourdhui()) {
		        String[] jourString = new String[31];
		        for (int i = 1; i <= 31; i++) {
		            jourString[i - 1] = Integer.toString(i);
		        }
		        this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		        String[] moisString = new String[12];
		        for (int i = 1; i <= 12; i++) {
		            moisString[i - 1] = Integer.toString(i);
		        }
		        this.inscription.getInscriptionComboBoxMois().setModel(new DefaultComboBoxModel<>(moisString));

		        this.inscription.getVueInscription().revalidate();
		    } 
		    else {
		        // Année �gale � l'Année actuelle , Année avec le nombre actuel de mois
		        String[] moisString = new String[this.inscription.getInscriptionMoisAujourdhui()];
		        for (int i = 1; i <= this.inscription.getInscriptionMoisAujourdhui(); i++) {
		            moisString[i - 1] = Integer.toString(i);
		        }
		        this.inscription.getInscriptionComboBoxMois().setModel(new DefaultComboBoxModel<>(moisString));
		        this.inscription.getVueInscription().repaint();
		    }
		}
		// Si le ComboBox mois du panel Inscription est appuyé , récupération des valeurs Année et mois
		if (e.getSource() == this.inscription.getInscriptionComboBoxMois()) {
		    String anneeSelectionne = (String) this.inscription.getInscriptionComboBoxAnnee().getSelectedItem();
		    String moisSelectionne = (String) this.inscription.getInscriptionComboBoxMois().getSelectedItem();
		    int annee = Integer.parseInt(anneeSelectionne);
		    int mois = Integer.parseInt(moisSelectionne);
		    // Si l'année est égal à l'Année actuelle
		    if (annee == this.inscription.getInscriptionAnneeAujourdhui()) {
		    	// Si le mois est inf�rieur au mois actuelle
		        if (mois < this.inscription.getInscriptionMoisAujourdhui()) {
		        	// Si le mois est avril , juin , septembre ou novembre , mois avec 30 jours
		            if (mois == 4 || mois == 6 || mois == 9 || mois == 11) {
		                String[] jourString = new String[30];
		                for (int i = 1; i <= 30; i++) {
		                    jourString[i - 1] = Integer.toString(i);
		                }
		                this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		                // Sinon si le mois est février
		            } else if (mois == 2) {
		            	// Si c'est une Année bissextile , février avec 29 jours
		                if ((annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0)) {
		                    String[] jourString = new String[29];
		                    for (int i = 1; i <= 29; i++) {
		                        jourString[i - 1] = Integer.toString(i);
		                    }
		                    this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		                } 
		                else {
		                    // Année non bissextile, février avec 28 jours
		                    String[] jourString = new String[28];
		                    for (int i = 1; i <= 28; i++) {
		                        jourString[i - 1] = Integer.toString(i);
		                    }
		                    this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		                }
		            } else {
		                // Mois avec 31 jours
		                String[] jourString = new String[31];
		                for (int i = 1; i <= 31; i++) {
		                    jourString[i - 1] = Integer.toString(i);
		                }
		                this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		            }
		            // Sinon si le mois est �gal au mois actuelle , jours jusqu'� au jour actuelle
		        } else if (mois == this.inscription.getInscriptionMoisAujourdhui()) {
		            String[] jourString = new String[this.inscription.getInscriptionJourAujourdhui()];
		            for (int i = 1; i <= this.inscription.getInscriptionJourAujourdhui(); i++) {
		                jourString[i - 1] = Integer.toString(i);
		            }
		            this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		        }
		    } else {
		        // Année différente de l'Année actuelle
		    	// Si le mois est avril , juin , septembre ou novembre , mois avec 30 jours
		        if (mois == 4 || mois == 6 || mois == 9 || mois == 11) {
		            String[] jourString = new String[30];
		            for (int i = 1; i <= 30; i++) {
		                jourString[i - 1] = Integer.toString(i);
		            }
		            this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		            // Si le mois est février
		        } else if (mois == 2) {
		        	// Si c'est une Année bissextile , février avec 29 jours
		            if ((annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0)) {
		                String[] jourString = new String[29];
		                for (int i = 1; i <= 29; i++) {
		                    jourString[i - 1] = Integer.toString(i);
		                }
		                this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		            } else {
		                // Année non bissextile, février avec 28 jours
		                String[] jourString = new String[28];
		                for (int i = 1; i <= 28; i++) {
		                    jourString[i - 1] = Integer.toString(i);
		                }
		                this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		            }
		        } else {
		            // Mois avec 31 jours
		            String[] jourString = new String[31];
		            for (int i = 1; i <= 31; i++) {
		                jourString[i - 1] = Integer.toString(i);
		            }
		            this.inscription.getInscriptionComboBoxJour().setModel(new DefaultComboBoxModel<>(jourString));
		        }
		    }
		    this.inscription.getVueInscription().revalidate();
		}
		// Si le bouton Valider du panel Inscription est appuyé , récupération des valeurs
		if (e.getSource() == this.inscription.getInscriptionBtnInscription()) {
		    String nom = this.inscription.getInscriptionJtfNom().getText();
		    String prenom = this.inscription.getInscriptionJtfPrenom().getText();
		    String email = this.inscription.getInscriptionJtfMail().getText();
		    String jour = (String) this.inscription.getInscriptionComboBoxJour().getSelectedItem();
		    String mois = (String) this.inscription.getInscriptionComboBoxMois().getSelectedItem();
		    String annee = (String) this.inscription.getInscriptionComboBoxAnnee().getSelectedItem();
		    String dateNaiss = annee + "-" + mois + "-" + jour ;
		    String dateNaissAffichage = jour + "/" + mois + "/" + annee ;
		    // Si le compteur inscription est égal à 0 , afficher mot de passe caché
		    if (this.inscription.getInscriptionCompteur() == 0) {
		        this.inscription.setInscriptionMdp(new String(inscription.getInscriptionJtfMdp().getPassword()));
		        this.inscription.setInscriptionConfirmMdp(new String(inscription.getInscriptionJtfConfirmMdp().getPassword()));
		    } 
		    else {
		    	// Afficher mot de passe en clair
		        this.inscription.setInscriptionMdp(new String(inscription.getInscriptionJtfMdpAffiche().getText()));
		        this.inscription.setInscriptionConfirmMdp(new String(inscription.getInscriptionJtfConfirmMdpAffiche().getText()));
		    }
		    // Si un des champs est vides , affiche une erreur
		    if (!Modele.estPasVide(nom, prenom, email, this.inscription.getInscriptionMdp(), this.inscription.getInscriptionConfirmMdp())) {
		    } 
		    else {
		    	// Tous les champs sont remplies
		    	// Si le nom et le prénom ne sont pas conformes
		        if (!Modele.verifNomPrenom(nom , prenom)) {
		        	// Affiche un erreur
		        } 
		        else {
		        	// Le nom et le pr�nom sont conformes
		            nom = Modele.changerPremiereLettre(nom);
		            prenom = Modele.changerPremiereLettre(prenom);
		            // Si l'email ne respecte pas les conditions , affiche une erreur
		            if(!Modele.isEmailValid(email)) {
		            }     
		            // L'email respecte les conditions
		            // Sinon si le mot de passe et la confirmation du mot de passe ne correspondent pas , affiche une erreur
		            else if (!Modele.correspondMotDePasse(this.inscription , this.inscription.getInscriptionMdp(),this.inscription.getInscriptionConfirmMdp())) {
		            } 
		            // Le mot de passe et la confirmation du mot de passe correspondent
		            // Si le mot de passe n'est pas un mot de passe fort , affiche une erreur
		            else if (!Modele.isStrongPassword(this.inscription , this.inscription.getInscriptionMdp())) {
		            } 
		            // Le mot de passe est fort
		            // Sinon si l'email est déjà utilis� , affiche une erreur
		            else if (Modele.verifPersonneViaEmailBoolean(email)) {
		                JOptionPane.showMessageDialog(null, "Cet e-mail est déjà utilisée.");
		                int confirm = JOptionPane.showConfirmDialog(null, "Se connecter avec cet e-mail ?", "Confirmation", JOptionPane.YES_NO_OPTION);
		                // Si l'utilisateur confirme la connexion avec l'e-mail
		                if (confirm == JOptionPane.YES_OPTION) {
					        this.connexion.setConnexionCompteurMdp(3) ;
					        // this.inscriptionToConnexion = 1 ;
		                	this.uneFenetre.getContentPane().remove(this.inscription.getVueInscription());
		                	this.uneFenetre.getContentPane().add(this.connexion.getVueConnexion());
					        this.connexion.getConnexionEmailField().setText(email);
					        this.uneFenetre.getContentPane().repaint();
					        this.uneFenetre.getContentPane().revalidate();
					        this.connexion.getConnexionMdpField().requestFocusInWindow();           	
		                }
		                else {
		                	// L'utilisateur annule la connexion avec l'e-mail
		                	this.inscription.getInscriptionJtfMail().requestFocusInWindow();
		                }
		            } 
		            else {
		                // Toutes les conditions sont respectées
		                String message = "Nom : " + nom + "\nPrénom : " + prenom + "\nDate de Naissance : " + dateNaissAffichage + "\nEmail : " + email;
		                int confirm = JOptionPane.showConfirmDialog(null, message + "\n\nVérifiez que vos informations sont valides.", "Confirmation", JOptionPane.YES_NO_OPTION);

		                // Si l'utilisateur confirme ses informations, se connecter
		                if (confirm == JOptionPane.YES_OPTION) {
		                    System.out.println(this.inscription.getInscriptionMdp());
		                    // Hacher le mot de passe
		                    String motDePasseHash = Modele.hashPassword(this.inscription.getInscriptionMdp());
		                    System.out.println(motDePasseHash);
		                    // Insérer l'utilisateur dans la base de données
		                    if (Modele.insertInto(nom, prenom, dateNaiss, email, motDePasseHash)) {
		                        JOptionPane.showMessageDialog(null, "Bienvenue sur SIO+ " + prenom + " !");
		                        this.uneFenetre.getContentPane().remove(this.inscription.getVueInscription());
		                        this.uneFenetre.getContentPane().repaint();
		                        this.uneFenetre.getContentPane().revalidate(); 
								Modele.ajouterLogUtilisateur(Modele.getIdUtilisateur(email));
		                        new ControleurProgramme(this.uneFenetre , Modele.getUtilisateur(email));
		                        this.uneFenetre.setExtendedState(JFrame.MAXIMIZED_BOTH);
		                    } else {
		                        // Problème avec la requête SQL
		                        JOptionPane.showMessageDialog(null, "Un problème est survenu. Vérifiez vos informations saisies.");
		                    }
		                }
		            }

		        }
		    }
		}
		// Si le bouton Afficher du panel Inscription est appuyé
        if (e.getSource() == this.inscription.getInscriptionBtnVoirMdp()) {
        	this.inscription.setInscriptionJOptionPaneVisibleVoir(true);
        	// Si le compteur inscription est égal à 0 , c'est un JPasswordField qui est affiché
            if (this.inscription.getInscriptionCompteur() == 0) {
    		    this.inscription.setInscriptionMdp(new String(this.inscription.getInscriptionJtfMdp().getPassword()));
    		    this.inscription.setInscriptionConfirmMdp(new String(this.inscription.getInscriptionJtfConfirmMdp().getPassword()));
    		    this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionJtfMdp());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionLblConfirmMdp());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionJtfConfirmMdp());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionButtonPanel());
    			this.inscription.getInscriptionJtfMdpAffiche().setText(this.inscription.getInscriptionMdp());
    		    this.inscription.getInscriptionJtfConfirmMdpAffiche().setText(this.inscription.getInscriptionConfirmMdp());
    		    this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionJtfMdpAffiche());
    			this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionLblConfirmMdp());
    			this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionJtfConfirmMdpAffiche());
    			this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionButtonPanel());
    		    this.inscription.getVueInscription().revalidate();
    		    this.inscription.getVueInscription().repaint();
    		    this.inscription.setInscriptionCompteur(1);
    		    this.inscription.getInscriptionJtfMdpAffiche().requestFocusInWindow();
            }
            else {
            	// c'est un JTextField qui est affiché
            	this.inscription.setInscriptionJOptionPaneVisibleVoir(false);
            	String mdp = this.inscription.getInscriptionJtfMdpAffiche().getText();
            	String mdpConfirm = this.inscription.getInscriptionJtfConfirmMdpAffiche().getText();
    		    this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionJtfMdpAffiche());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionLblConfirmMdp());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionJtfConfirmMdpAffiche());
    		    this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionJtfMdp());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionJtfConfirmMdp());
    			this.inscription.getInscriptionMainPanel().remove(this.inscription.getInscriptionButtonPanel());
    			this.inscription.getInscriptionJtfMdpAffiche().setText(this.inscription.getInscriptionMdp());
    		    this.inscription.getInscriptionJtfConfirmMdpAffiche().setText(this.inscription.getInscriptionConfirmMdp());
    		    this.inscription.getInscriptionJtfMdp().setText(mdp);
    		    this.inscription.getInscriptionJtfConfirmMdp().setText(mdpConfirm);
    		    this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionJtfMdp());
    			this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionLblConfirmMdp());
    			this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionJtfConfirmMdp());
    			this.inscription.getInscriptionMainPanel().add(this.inscription.getInscriptionButtonPanel());
    		    this.inscription.getInscriptionMainPanel().revalidate();
    		    this.inscription.getInscriptionMainPanel().repaint();
    		    this.inscription.setInscriptionCompteur(0);
    		    this.inscription.getInscriptionJtfMdp().requestFocusInWindow();
            }
        }
        if(e.getSource() == this.inscription.getInscriptionBtnSeConnecter()) {
        	String email = this.inscription.getInscriptionJtfMail().getText();
	        this.connexion.getConnexionEmailField().setText(email);
	        this.connexion.setConnexionCompteurMdp(3) ;
        	this.uneFenetre.getContentPane().remove(this.inscription.getVueInscription());
        	this.uneFenetre.getContentPane().add(this.connexion.getVueConnexion());
	        this.uneFenetre.getContentPane().repaint();
	        this.uneFenetre.getContentPane().revalidate();
	        this.connexion.getConnexionMdpField().requestFocusInWindow();
        	
        }
	}
	public void focusGained(FocusEvent e) {
		String nom = this.inscription.getInscriptionJtfNom().getText();
		String prenom = this.inscription.getInscriptionJtfPrenom().getText();
		if(!Modele.verifNom(nom)) {
			if(nom.length() == 0) {
        		this.inscription.getInscriptionLblNomInvalide().setText("Veuillez entrer un nom.");
        		this.inscription.getInscriptionJtfNom().requestFocusInWindow();
        	}
		}
		else {
			if(e.getSource() == this.inscription.getInscriptionJtfPrenom()) {
	            if (!Modele.verifPrenom(prenom)) {
	            	if(prenom.length() == 0) {
	            		this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
	            		this.inscription.getInscriptionLblPrenomInvalide().setText("Veuillez entrer un prénom.");
	                    this.inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
	            	}
	            	else {
	            		this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
	                    this.inscription.getInscriptionLblPrenomInvalide().setText("Ce prénom n'est pas valide.");
	                    this.inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
	            	}
	            } else {
	            	this.inscription.getInscriptionLblPrenomInvalide().setText("✅");
	            	this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.GREEN);
	            	this.inscription.getInscriptionLblPrenomInvalide();
	            }
			}
			else {
				if(!Modele.verifPrenom(prenom)) {
					if(nom.length() == 0) {
		        		this.inscription.getInscriptionLblPrenomInvalide().setText("Veuillez entrer un nom.");
		        		this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
		        	}
				}
				else {
					if(e.getSource() == this.inscription.getInscriptionJtfMail()) {
		                String email = this.inscription.getInscriptionJtfMail().getText();
		                if (!Modele.isEmailValid(email)) {
		                	if(email.length() == 0) {
		                		this.inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
		                		this.inscription.getInscriptionLblMailInvalide().setText("Veuillez saisir une adresse mail.");
		                        this.inscription.getInscriptionLblMailInvalide().setVisible(true);
		                        this.inscription.getInscriptionJtfMail().requestFocusInWindow();
		                	}
		                	else {
		                		this.inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
			                    this.inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail n'est pas valide. (Exemple@exemple.fr)");
			                    this.inscription.getInscriptionLblMailInvalide().setVisible(true);
			                    this.inscription.getInscriptionJtfMail().requestFocusInWindow();
		                	}
		                } 
		                else {
		                    if(Modele.verifPersonneViaEmailBoolean(email)) {
		                    	this.inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
			                    this.inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail est déjà utilisé.");
			                    this.inscription.getInscriptionBtnSeConnecter().setVisible(true);
			                    this.inscription.getInscriptionLblMailInvalide().setVisible(true);
			                    this.inscription.getInscriptionJtfMail().requestFocusInWindow();
		                    }
		                    else {
		                    	this.inscription.getInscriptionLblMailInvalide().setText("✅");
		                    	this.inscription.getInscriptionBtnSeConnecter().setVisible(false);
		                    	this.inscription.getInscriptionLblMailInvalide().setForeground(Color.GREEN);
		                    }
		                }
					}
				}
			}
		}
	}
						
	public void focusLost(FocusEvent e) {	
		String nom = this.inscription.getInscriptionJtfNom().getText();
        String prenom = this.inscription.getInscriptionJtfPrenom().getText();
        String email = this.inscription.getInscriptionJtfMail().getText();
		if(e.getSource() == this.inscription.getInscriptionJtfNom()) {
            if(!Modele.verifNom(nom)) {
            	this.inscription.getInscriptionLblNomInvalide().setForeground(Color.RED);
            	this.inscription.getInscriptionLblNomInvalide().setText("Ce nom n'est pas valide.");
                this.inscription.getInscriptionLblNomInvalide().setVisible(true);
                this.inscription.getInscriptionJtfNom().requestFocusInWindow();
            }
            else {
        		this.inscription.getInscriptionJtfNom().setForeground(Color.BLACK);
        		this.inscription.getInscriptionJtfNom().setEnabled(false);
            	this.inscription.getInscriptionLblNomInvalide().setText("✅");
            	this.inscription.getInscriptionLblNomInvalide().setForeground(Color.GREEN);
            	if(!Modele.verifPrenom(prenom)) {
                	if(prenom.length() == 0) {
                		this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
                		this.inscription.getInscriptionLblPrenomInvalide().setText("Veuillez entrer un prénom.");
                        this.inscription.getInscriptionLblPrenomInvalide().setVisible(true);
                        this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                	}
                	else {
	                	this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
	                    this.inscription.getInscriptionLblPrenomInvalide().setText("Ce prénom n'est pas valide.");
	                    this.inscription.getInscriptionLblPrenomInvalide().setVisible(true);
	                    this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
                	}
            	}
            	else {
            		this.inscription.getInscriptionJtfPrenom().setForeground(Color.DARK_GRAY);
            		this.inscription.getInscriptionJtfPrenom().setEnabled(false);
                	this.inscription.getInscriptionLblPrenomInvalide().setText("✅");
                	this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.GREEN);
            	}
            }
		}
		else {
			if(!Modele.verifNom(nom)) {
				if(nom.length() == 0) {
            		this.inscription.getInscriptionLblNomInvalide().setText("Veuillez entrer un nom.");
            		this.inscription.getInscriptionJtfNom().requestFocusInWindow();
            	}
			}
			else {
				if(e.getSource() == this.inscription.getInscriptionJtfPrenom()) {
	                if (!Modele.verifPrenom(prenom)) {
	                	if(prenom.length() == 0) {
	                		this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
	                		this.inscription.getInscriptionLblPrenomInvalide().setText("Veuillez entrer un prénom.");
		                    this.inscription.getInscriptionLblPrenomInvalide().setVisible(true);
		                    this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
	                	}
	                	else {
	                		this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.RED);
		                    this.inscription.getInscriptionLblPrenomInvalide().setText("Ce prénom n'est pas valide.");
		                    this.inscription.getInscriptionLblPrenomInvalide().setVisible(true);
		                    this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
	                	}
	                } 
	                else {                	
	            		this.inscription.getInscriptionJtfPrenom().setForeground(Color.DARK_GRAY);
	            		this.inscription.getInscriptionJtfPrenom().setEnabled(false);
                    	this.inscription.getInscriptionLblPrenomInvalide().setText("✅");
                    	this.inscription.getInscriptionLblPrenomInvalide().setForeground(Color.GREEN);
	                }
				}
				else {
					if(!Modele.verifNom(nom)) {
						if(nom.length() == 0) {
		            		this.inscription.getInscriptionLblNomInvalide().setText("Veuillez entrer un nom.");
		            		this.inscription.getInscriptionJtfNom().requestFocusInWindow();
		            	}
					}
					else {
						if(!Modele.verifPrenom(prenom)) {
							if(prenom.length() == 0) {
			            		this.inscription.getInscriptionLblPrenomInvalide().setText("Veuillez entrer un prénom.");
			            		this.inscription.getInscriptionJtfPrenom().requestFocusInWindow();
			            	}
						}
						else {
							if(e.getSource() == this.inscription.getInscriptionJtfMail()) {
				                if (!Modele.isEmailValid(email)) {
				                	if(email.length() == 0) {
				                		this.inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
				                		this.inscription.getInscriptionLblMailInvalide().setText("Veuillez saisir une adresse mail.");
					                    this.inscription.getInscriptionLblMailInvalide().setVisible(true);
				                	}
				                	else {
				                		this.inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
					                    this.inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail n'est pas valide. (Exemple@exemple.fr)");
					                    this.inscription.getInscriptionLblMailInvalide().setVisible(true);
					                    this.inscription.getInscriptionJtfMail().requestFocusInWindow();
				                	}
				                } else {
				                    if(Modele.verifPersonneViaEmailBoolean(email)) {
				                    	this.inscription.getInscriptionLblMailInvalide().setForeground(Color.RED);
					                    this.inscription.getInscriptionLblMailInvalide().setText("Cette adresse mail est déjà utilisé.");
					                    this.inscription.getInscriptionLblMailInvalide().setVisible(true);
					                    this.inscription.getInscriptionBtnSeConnecter().setVisible(true);
					                    this.inscription.getInscriptionJtfMail().requestFocusInWindow();
				                    }
				                    else {     	
				                    	this.inscription.getInscriptionLblMailInvalide().setText("✅");
				                    	this.inscription.getInscriptionBtnSeConnecter().setVisible(false);
				                    	this.inscription.getInscriptionLblMailInvalide().setForeground(Color.GREEN);
				                    	this.inscription.getInscriptionJtfMail().setEnabled(false);
				                    }
				                }
							}
						}
					}
				}
			}
		}
	}
}
