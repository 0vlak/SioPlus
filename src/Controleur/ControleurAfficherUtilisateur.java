package Controleur;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Modele.Utilisateur;
import Modele.Modele;
import Vue.VueAfficherUtilisateur;

public class ControleurAfficherUtilisateur implements ActionListener {

    private JFrame fenetre;
    private VueAfficherUtilisateur vueAfficherUtilisateur;

    public ControleurAfficherUtilisateur(JFrame uneFenetre) {
    	
        this.fenetre = uneFenetre;
        this.vueAfficherUtilisateur = new VueAfficherUtilisateur();
    	String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
    	String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
    	if(this.vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
        	if(nom.length() <= 0) {
                for (Utilisateur unUtilisateur : Modele.getLesUtilisateurs()) {
                    Object[] rowData = {
                            String.valueOf(unUtilisateur.getIdUtilisateur()),
                            unUtilisateur.getNomUtilisateur(),
                            unUtilisateur.getPrenomUtilisateur(),
                            unUtilisateur.getDateNaissUtilisateur(),
                            unUtilisateur.getEmailUtilisateur()
                    };
                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
                }
                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
        	}
    	}
    	else {
    		for (Utilisateur unUtilisateur : Modele.rechercherUtilisateurParNomDynamique(nom , prenom)) {
                Object[] rowData = {
                        String.valueOf(unUtilisateur.getIdUtilisateur()),
                        unUtilisateur.getNomUtilisateur(),
                        unUtilisateur.getPrenomUtilisateur(),
                        unUtilisateur.getDateNaissUtilisateur(),
                        unUtilisateur.getEmailUtilisateur()
                };
                vueAfficherUtilisateur.getModeleTable().addRow(rowData);
            }
            vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
            vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
    	}
    	if(this.vueAfficherUtilisateur.getAfficherUtilisateurAjouter() == true) {
			this.vueAfficherUtilisateur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherUtilisateur.getUneRecherche().setText("Utilisateur ajouté avec succés.");
    		this.vueAfficherUtilisateur.getUneRecherche().setVisible(true);
    		this.vueAfficherUtilisateur.setAfficherUtilisateurAjouter(false);
    	}
    	if(this.vueAfficherUtilisateur.getAfficherUtilisateurSupprimer() == true) {
			this.vueAfficherUtilisateur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherUtilisateur.getUneRecherche().setText("Utilisateur supprimé avec succés.");
    		this.vueAfficherUtilisateur.getUneRecherche().setVisible(true);
    		this.vueAfficherUtilisateur.setAfficherUtilisateurSupprimer(false);
    	}
		this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher().addActionListener(this);
		this.vueAfficherUtilisateur.getAfficherUtilisateurBtnSupprimer().addActionListener(this);
        this.vueAfficherUtilisateur.getAfficherUtilisateurBtnQuitter().addActionListener(this);       
        
        this.fenetre.getContentPane().add(this.vueAfficherUtilisateur.getVueAfficherUtilisateur());
        this.fenetre.revalidate();
        this.fenetre.repaint();
        this.vueAfficherUtilisateur.getUnJtfNomUtilisateur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
                String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
                String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
     
                // Effacer les lignes existantes dans le modèle
                vueAfficherUtilisateur.getModeleTable().setRowCount(0);

                // Ajouter les lignes mises à jour au modèle de tableau
                for (Utilisateur unUtilisateur : Modele.rechercherUtilisateurParNomDynamique(nom , prenom)) {
                    Object[] rowData = {
                            String.valueOf(unUtilisateur.getIdUtilisateur()),
                            unUtilisateur.getNomUtilisateur(),
                            unUtilisateur.getPrenomUtilisateur(),
                            unUtilisateur.getDateNaissUtilisateur(),
                            unUtilisateur.getEmailUtilisateur()
                    };
                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
                }
                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
                fenetre.revalidate();
                fenetre.repaint();              
                }
                else {
                    String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
                    String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
                    if(nom.length() != 0) {
                    	if (!Modele.verifNom(nom)) {
                    			if (!Modele.verifNom(prenom)) {
                    				if (prenom.length() != 0) {
	                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce nom et ce prénom ne sont pas valides.");
	                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
	                	            } 
                    				else {
	                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce nom n'est pas valide.");
	                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
                    				}
                    			}
                    			else {
                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce nom n'est pas valide.");
                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                    			}
                    	} 
                    	else {
                	    vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du nom
                	    if (!Modele.verifNom(prenom)) {
                	        if (prenom.length() != 0) {
                	            vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
                	            vueAfficherUtilisateur.getUneRecherche().setText("Ce prénom n'est pas valide.");
                	            vueAfficherUtilisateur.getUneRecherche().setVisible(true);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                	    } else {
                	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
                	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
                	        fenetre.revalidate();
                	        fenetre.repaint();
                	    }
                	}


                }
                    else {
                    	if(prenom.length() != 0) {
                	        if (!Modele.verifNom(prenom)) {
                	            if (prenom.length() != 0) {
                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce prénom n'est valide.");
                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            } else {
        	            	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
        	            	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            }
                	        }
                	        else {
    	            	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
    	            	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                    	}
                    	else {
	            	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
	            	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
	                        fenetre.revalidate();
	                        fenetre.repaint();   
                    	}
                    }
                }
            }      
        });
        this.vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
	                String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
	                String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
	     
	                // Effacer les lignes existantes dans le modèle
	                vueAfficherUtilisateur.getModeleTable().setRowCount(0);
	
	                // Ajouter les lignes mises à jour au modèle de tableau
	                for (Utilisateur unUtilisateur : Modele.rechercherUtilisateurParNomDynamique(nom , prenom)) {
	                    Object[] rowData = {
	                            String.valueOf(unUtilisateur.getIdUtilisateur()),
	                            unUtilisateur.getNomUtilisateur(),
	                            unUtilisateur.getPrenomUtilisateur(),
	                            unUtilisateur.getDateNaissUtilisateur(),
	                            unUtilisateur.getEmailUtilisateur()
	                    };
	                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
	                }
	                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
	                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
	                fenetre.revalidate();
	                fenetre.repaint();              
	            }
                else {
                    String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
                    String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
                    if(nom.length() != 0) {
                    	if (!Modele.verifNom(nom)) {
                    			if (!Modele.verifNom(prenom)) {
                    				if (prenom.length() != 0) {
	                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce nom et ce prénom ne sont pas valides.");
	                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
	                	            } 
                    				else {
	                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce nom n'est pas valide.");
	                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
                    				}
                    			}
                    			else {
                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce nom n'est pas valide.");
                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                    			}
                    	} 
                    	else {
                	    vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du nom
                	    if (!Modele.verifNom(prenom)) {
                	        if (prenom.length() != 0) {
                	            vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
                	            vueAfficherUtilisateur.getUneRecherche().setText("Ce prénom n'est pas valide.");
                	            vueAfficherUtilisateur.getUneRecherche().setVisible(true);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                	    } else {
                	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
                	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
                	        fenetre.revalidate();
                	        fenetre.repaint();
                	    }
                	}


                }
                    else {
                    	if(prenom.length() != 0) {
                	        if (!Modele.verifNom(prenom)) {
                	            if (prenom.length() != 0) {
                	                vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherUtilisateur.getUneRecherche().setText("Ce prénom n'est valide.");
                	                vueAfficherUtilisateur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            } else {
        	            	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
        	            	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            }
                	        }
                	        else {
    	            	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
    	            	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                    	}
                    	else {
	            	        vueAfficherUtilisateur.getUneRecherche().setText("");  // Effacer le texte du prénom
	            	        vueAfficherUtilisateur.getUneRecherche().setVisible(false);
	                        fenetre.revalidate();
	                        fenetre.repaint();   
                    	}
                    }
                }
            }         
        });
    }
    
public ControleurAfficherUtilisateur(JFrame uneFenetre , boolean rep) {
    	
        this.fenetre = uneFenetre;
        this.vueAfficherUtilisateur = new VueAfficherUtilisateur();
    	String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
    	String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
    	if(this.vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
        	if(nom.length() <= 0) {
                for (Utilisateur unUtilisateur : Modele.getLesUtilisateurs()) {
                    Object[] rowData = {
                            String.valueOf(unUtilisateur.getIdUtilisateur()),
                            unUtilisateur.getNomUtilisateur(),
                            unUtilisateur.getPrenomUtilisateur()
                    };
                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
                }
                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
        	}
    	}
    	else {
    		for (Utilisateur unUtilisateur : Modele.rechercherUtilisateurParNomDynamique(nom , prenom)) {
                Object[] rowData = {
                        String.valueOf(unUtilisateur.getIdUtilisateur()),
                        unUtilisateur.getNomUtilisateur(),
                        unUtilisateur.getPrenomUtilisateur(),
                        unUtilisateur.getDateNaissUtilisateur(),
                        unUtilisateur.getEmailUtilisateur()
                };
                vueAfficherUtilisateur.getModeleTable().addRow(rowData);
            }
            vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
            vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
    	}
    	if(rep == true) {
			this.vueAfficherUtilisateur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherUtilisateur.getUneRecherche().setText("Utilisateur ajouté avec succés.");
    		this.vueAfficherUtilisateur.getUneRecherche().setVisible(true);
    		this.vueAfficherUtilisateur.setAfficherUtilisateurAjouter(false);
    	}
    	else {
			this.vueAfficherUtilisateur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherUtilisateur.getUneRecherche().setText("Utilisateur supprimé avec succés.");
    		this.vueAfficherUtilisateur.getUneRecherche().setVisible(true);
    		this.vueAfficherUtilisateur.setAfficherUtilisateurSupprimer(false);
    	}
		this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher().addActionListener(this);
		this.vueAfficherUtilisateur.getAfficherUtilisateurBtnSupprimer().addActionListener(this);
        this.vueAfficherUtilisateur.getAfficherUtilisateurBtnQuitter().addActionListener(this);       
        
        this.fenetre.getContentPane().add(this.vueAfficherUtilisateur.getVueAfficherUtilisateur());
        this.fenetre.revalidate();
        this.fenetre.repaint();
        this.vueAfficherUtilisateur.getUnJtfNomUtilisateur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
                String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
                String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
     
                // Effacer les lignes existantes dans le modèle
                vueAfficherUtilisateur.getModeleTable().setRowCount(0);

                // Ajouter les lignes mises à jour au modèle de tableau
                for (Utilisateur unUtilisateur : Modele.rechercherUtilisateurParNomDynamique(nom , prenom)) {
                    Object[] rowData = {
                            String.valueOf(unUtilisateur.getIdUtilisateur()),
                            unUtilisateur.getNomUtilisateur(),
                            unUtilisateur.getPrenomUtilisateur(),
                            unUtilisateur.getDateNaissUtilisateur(),
                            unUtilisateur.getEmailUtilisateur()
                    };
                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
                }
                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
                fenetre.revalidate();
                fenetre.repaint();              
            }
            }      
        });
        this.vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
	                String nom = vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
	                String prenom = vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
	     
	                // Effacer les lignes existantes dans le modèle
	                vueAfficherUtilisateur.getModeleTable().setRowCount(0);
	
	                // Ajouter les lignes mises à jour au modèle de tableau
	                for (Utilisateur unUtilisateur : Modele.rechercherUtilisateurParNomDynamique(nom , prenom)) {
	                    Object[] rowData = {
	                            String.valueOf(unUtilisateur.getIdUtilisateur()),
	                            unUtilisateur.getNomUtilisateur(),
	                            unUtilisateur.getPrenomUtilisateur(),
	                            unUtilisateur.getDateNaissUtilisateur(),
	                            unUtilisateur.getEmailUtilisateur()
	                    };
	                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
	                }
	                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
	                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
	                fenetre.revalidate();
	                fenetre.repaint();              
	            }
            }         
        });
    }
    
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Admin est appuyé , demande de fermer le panel
		if(e.getSource() == this.vueAfficherUtilisateur.getAfficherUtilisateurBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fenêtre ?", "Fermeture", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture du panel
            if (confirm == JOptionPane.YES_OPTION) {
            	this.fenetre.remove(this.vueAfficherUtilisateur.getVueAfficherUtilisateur());
		        this.fenetre.repaint();
		        this.fenetre.revalidate();
		        new ControleurAdmin(this.fenetre);
            }
            else {
            	// L'utilisateur ne confirme pas la fermeture
            	// Ne rien faire
            }
		}
		if(e.getSource() == this.vueAfficherUtilisateur.getAfficherUtilisateurBtnSupprimer()) {
			String nom = this.vueAfficherUtilisateur.getUnJtfNomUtilisateur().getText();
			String prenom = this.vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().getText();
			// Si les champs sont vides
			if(!Modele.estPasVide(nom, prenom)) {
				// Afficher une erreur
			}
			else {
				// Si le nom et le prénom n'est pas conforme
				if(!Modele.verifNomPrenom(nom, prenom)) {
					// Afficher une erreur
				}
				else {
					if(!Modele.utilisateurExiste(nom, prenom)) {
						JOptionPane.showMessageDialog(null,"L'Utilisateur n'existe pas.");
					}
					else {
						Modele.supprimerUtilisateur(nom, prenom);
						this.fenetre.getContentPane().remove(this.vueAfficherUtilisateur.getVueAfficherUtilisateur());
						this.vueAfficherUtilisateur.getUnJtfNomUtilisateur().setText("");
						this.vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().setText("");
						this.vueAfficherUtilisateur.setAfficherUtilisateurSupprimer(true);
						new ControleurAfficherUtilisateur(this.fenetre , this.vueAfficherUtilisateur.getAfficherUtilisateurSupprimer());
						this.fenetre.repaint();
						this.fenetre.revalidate();
					}
				}
			}
		}
		if(e.getSource() == this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher()) {
			if(this.vueAfficherUtilisateur.getAfficherUtilisateurRecherche() == true) {
				this.vueAfficherUtilisateur.setAfficherUtilisateurRecherche(false);
				this.vueAfficherUtilisateur.getModeleTable().setRowCount(0);
				this.vueAfficherUtilisateur.getUnJtfNomUtilisateur().setText("");
				this.vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().setText("");
				this.vueAfficherUtilisateur.getUneRecherche().setVisible(false);
				this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher().setBackground(Color.GRAY);
				this.vueAfficherUtilisateur.getLesBoutons().setBackground(Color.DARK_GRAY);
				this.vueAfficherUtilisateur.getLesChamps().setBackground(Color.DARK_GRAY);
				this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher().setForeground(Color.WHITE);
                for (Utilisateur unUtilisateur : Modele.getLesUtilisateurs()) {
                    Object[] rowData = {
                            String.valueOf(unUtilisateur.getIdUtilisateur()),
                            unUtilisateur.getNomUtilisateur(),
                            unUtilisateur.getPrenomUtilisateur(),
                            unUtilisateur.getDateNaissUtilisateur(),
                            unUtilisateur.getEmailUtilisateur()
                    };
                    vueAfficherUtilisateur.getModeleTable().addRow(rowData);
                }
                vueAfficherUtilisateur.getUnJTable().setModel(vueAfficherUtilisateur.getModeleTable());
                vueAfficherUtilisateur.getUnJScrollPane().setViewportView(vueAfficherUtilisateur.getUnJTable());
				this.fenetre.repaint();
				this.fenetre.revalidate();
			}
			else {
				this.vueAfficherUtilisateur.setAfficherUtilisateurRecherche(true);
				this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher().setBackground(Color.RED);
				this.vueAfficherUtilisateur.getAfficherUtilisateurBtnRechercher().setForeground(Color.BLACK);
				this.vueAfficherUtilisateur.getUnJtfNomUtilisateur().setText("");
				this.vueAfficherUtilisateur.getUnJtfPrenomUtilisateur().setText("");
				this.vueAfficherUtilisateur.getUneRecherche().setForeground(Color.RED);
				this.vueAfficherUtilisateur.getUneRecherche().setText("Recherche activé.");
				this.vueAfficherUtilisateur.getUneRecherche().setVisible(true);
				this.fenetre.repaint();
				this.fenetre.revalidate();
			}
		}
		
	}

}
