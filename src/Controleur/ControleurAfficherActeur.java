package Controleur;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Modele.Acteur;
import Modele.Modele;
import Vue.VueAfficherActeur;

public class ControleurAfficherActeur implements ActionListener {

    private JFrame fenetre;
    private VueAfficherActeur vueAfficherActeur;

    public ControleurAfficherActeur(JFrame uneFenetre) {
    	
        this.fenetre = uneFenetre;
        this.vueAfficherActeur = new VueAfficherActeur();
    	String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
    	String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
    	if(this.vueAfficherActeur.getAfficherActeurRecherche() == true) {
        	if(nom.length() <= 0) {
                for (Acteur unActeur : Modele.getLesActeurs()) {
                    Object[] rowData = {
                            String.valueOf(unActeur.getIdActeur()),
                            unActeur.getNomActeur(),
                            unActeur.getPrenomActeur()
                    };
                    vueAfficherActeur.getModeleTable().addRow(rowData);
                }
                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
        	}
    	}
    	else {
    		for (Acteur unActeur : Modele.rechercherActeurParNomDynamique(nom , prenom)) {
                Object[] rowData = {
                        String.valueOf(unActeur.getIdActeur()),
                        unActeur.getNomActeur(),
                        unActeur.getPrenomActeur()
                };
                vueAfficherActeur.getModeleTable().addRow(rowData);
            }
            vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
            vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
    	}
    	if(this.vueAfficherActeur.getAfficherActeurAjouter() == true) {
			this.vueAfficherActeur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherActeur.getUneRecherche().setText("Acteur ajouté avec succés.");
    		this.vueAfficherActeur.getUneRecherche().setVisible(true);
    		this.vueAfficherActeur.setAfficherActeurAjouter(false);
    	}
    	if(this.vueAfficherActeur.getAfficherActeurSupprimer() == true) {
			this.vueAfficherActeur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherActeur.getUneRecherche().setText("Acteur supprimé avec succés.");
    		this.vueAfficherActeur.getUneRecherche().setVisible(true);
    		this.vueAfficherActeur.setAfficherActeurSupprimer(false);
    	}
		this.vueAfficherActeur.getAfficherActeurBtnAjouter().addActionListener(this);
		this.vueAfficherActeur.getAfficherActeurBtnRechercher().addActionListener(this);
		this.vueAfficherActeur.getAfficherActeurBtnSupprimer().addActionListener(this);
        this.vueAfficherActeur.getAfficherActeurBtnQuitter().addActionListener(this);       
        
        this.fenetre.getContentPane().add(this.vueAfficherActeur.getVueAfficherActeur());
        this.fenetre.revalidate();
        this.fenetre.repaint();
        this.vueAfficherActeur.getUnJtfNomActeur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherActeur.getAfficherActeurRecherche() == true) {
                String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
                String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
     
                // Effacer les lignes existantes dans le modèle
                vueAfficherActeur.getModeleTable().setRowCount(0);

                // Ajouter les lignes mises à jour au modèle de tableau
                for (Acteur unActeur : Modele.rechercherActeurParNomDynamique(nom , prenom)) {
                    Object[] rowData = {
                            String.valueOf(unActeur.getIdActeur()),
                            unActeur.getNomActeur(),
                            unActeur.getPrenomActeur()
                    };
                    vueAfficherActeur.getModeleTable().addRow(rowData);
                }
                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
                fenetre.revalidate();
                fenetre.repaint();              
                }
                else {
                    String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
                    String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
                    if(nom.length() != 0) {
                    	if (!Modele.verifNom(nom)) {
                    			if (!Modele.verifNom(prenom)) {
                    				if (prenom.length() != 0) {
	                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherActeur.getUneRecherche().setText("Ce nom et ce prénom ne sont pas valides.");
	                	                vueAfficherActeur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
	                	            } 
                    				else {
	                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherActeur.getUneRecherche().setText("Ce nom n'est pas valide.");
	                	                vueAfficherActeur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
                    				}
                    			}
                    			else {
                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherActeur.getUneRecherche().setText("Ce nom n'est pas valide.");
                	                vueAfficherActeur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                    			}
                    	} 
                    	else {
                	    vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du nom
                	    if (!Modele.verifNom(prenom)) {
                	        if (prenom.length() != 0) {
                	            vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
                	            vueAfficherActeur.getUneRecherche().setText("Ce prénom n'est pas valide.");
                	            vueAfficherActeur.getUneRecherche().setVisible(true);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                	    } else {
                	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
                	        vueAfficherActeur.getUneRecherche().setVisible(false);
                	        fenetre.revalidate();
                	        fenetre.repaint();
                	    }
                	}


                }
                    else {
                    	if(prenom.length() != 0) {
                	        if (!Modele.verifNom(prenom)) {
                	            if (prenom.length() != 0) {
                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherActeur.getUneRecherche().setText("Ce prénom n'est valide.");
                	                vueAfficherActeur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            } else {
        	            	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
        	            	        vueAfficherActeur.getUneRecherche().setVisible(false);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            }
                	        }
                	        else {
    	            	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
    	            	        vueAfficherActeur.getUneRecherche().setVisible(false);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                    	}
                    	else {
	            	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
	            	        vueAfficherActeur.getUneRecherche().setVisible(false);
	                        fenetre.revalidate();
	                        fenetre.repaint();   
                    	}
                    }
                }
            }      
        });
        this.vueAfficherActeur.getUnJtfPrenomActeur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherActeur.getAfficherActeurRecherche() == true) {
	                String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
	                String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
	     
	                // Effacer les lignes existantes dans le modèle
	                vueAfficherActeur.getModeleTable().setRowCount(0);
	
	                // Ajouter les lignes mises à jour au modèle de tableau
	                for (Acteur unActeur : Modele.rechercherActeurParNomDynamique(nom , prenom)) {
	                    Object[] rowData = {
	                            String.valueOf(unActeur.getIdActeur()),
	                            unActeur.getNomActeur(),
	                            unActeur.getPrenomActeur()
	                    };
	                    vueAfficherActeur.getModeleTable().addRow(rowData);
	                }
	                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
	                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
	                fenetre.revalidate();
	                fenetre.repaint();              
	            }
                else {
                    String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
                    String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
                    if(nom.length() != 0) {
                    	if (!Modele.verifNom(nom)) {
                    			if (!Modele.verifNom(prenom)) {
                    				if (prenom.length() != 0) {
	                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherActeur.getUneRecherche().setText("Ce nom et ce prénom ne sont pas valides.");
	                	                vueAfficherActeur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
	                	            } 
                    				else {
	                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
	                	                vueAfficherActeur.getUneRecherche().setText("Ce nom n'est pas valide.");
	                	                vueAfficherActeur.getUneRecherche().setVisible(true);
	        	                        fenetre.revalidate();
	        	                        fenetre.repaint();  
                    				}
                    			}
                    			else {
                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherActeur.getUneRecherche().setText("Ce nom n'est pas valide.");
                	                vueAfficherActeur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                    			}
                    	} 
                    	else {
                	    vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du nom
                	    if (!Modele.verifNom(prenom)) {
                	        if (prenom.length() != 0) {
                	            vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
                	            vueAfficherActeur.getUneRecherche().setText("Ce prénom n'est pas valide.");
                	            vueAfficherActeur.getUneRecherche().setVisible(true);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                	    } else {
                	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
                	        vueAfficherActeur.getUneRecherche().setVisible(false);
                	        fenetre.revalidate();
                	        fenetre.repaint();
                	    }
                	}


                }
                    else {
                    	if(prenom.length() != 0) {
                	        if (!Modele.verifNom(prenom)) {
                	            if (prenom.length() != 0) {
                	                vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
                	                vueAfficherActeur.getUneRecherche().setText("Ce prénom n'est valide.");
                	                vueAfficherActeur.getUneRecherche().setVisible(true);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            } else {
        	            	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
        	            	        vueAfficherActeur.getUneRecherche().setVisible(false);
        	                        fenetre.revalidate();
        	                        fenetre.repaint();  
                	            }
                	        }
                	        else {
    	            	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
    	            	        vueAfficherActeur.getUneRecherche().setVisible(false);
    	                        fenetre.revalidate();
    	                        fenetre.repaint();  
                	        }
                    	}
                    	else {
	            	        vueAfficherActeur.getUneRecherche().setText("");  // Effacer le texte du prénom
	            	        vueAfficherActeur.getUneRecherche().setVisible(false);
	                        fenetre.revalidate();
	                        fenetre.repaint();   
                    	}
                    }
                }
            }         
        });
    }
    
public ControleurAfficherActeur(JFrame uneFenetre , boolean rep) {
    	
        this.fenetre = uneFenetre;
        this.vueAfficherActeur = new VueAfficherActeur();
    	String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
    	String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
    	if(this.vueAfficherActeur.getAfficherActeurRecherche() == true) {
        	if(nom.length() <= 0) {
                for (Acteur unActeur : Modele.getLesActeurs()) {
                    Object[] rowData = {
                            String.valueOf(unActeur.getIdActeur()),
                            unActeur.getNomActeur(),
                            unActeur.getPrenomActeur()
                    };
                    vueAfficherActeur.getModeleTable().addRow(rowData);
                }
                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
        	}
    	}
    	else {
    		for (Acteur unActeur : Modele.rechercherActeurParNomDynamique(nom , prenom)) {
                Object[] rowData = {
                        String.valueOf(unActeur.getIdActeur()),
                        unActeur.getNomActeur(),
                        unActeur.getPrenomActeur()
                };
                vueAfficherActeur.getModeleTable().addRow(rowData);
            }
            vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
            vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
    	}
    	if(rep == true) {
			this.vueAfficherActeur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherActeur.getUneRecherche().setText("Acteur ajouté avec succés.");
    		this.vueAfficherActeur.getUneRecherche().setVisible(true);
    		this.vueAfficherActeur.setAfficherActeurAjouter(false);
    	}
    	else {
			this.vueAfficherActeur.getUneRecherche().setForeground(Color.GREEN);
			this.vueAfficherActeur.getUneRecherche().setText("Acteur supprimé avec succés.");
    		this.vueAfficherActeur.getUneRecherche().setVisible(true);
    		this.vueAfficherActeur.setAfficherActeurSupprimer(false);
    	}
		this.vueAfficherActeur.getAfficherActeurBtnAjouter().addActionListener(this);
		this.vueAfficherActeur.getAfficherActeurBtnRechercher().addActionListener(this);
		this.vueAfficherActeur.getAfficherActeurBtnSupprimer().addActionListener(this);
        this.vueAfficherActeur.getAfficherActeurBtnQuitter().addActionListener(this);       
        
        this.fenetre.getContentPane().add(this.vueAfficherActeur.getVueAfficherActeur());
        this.fenetre.revalidate();
        this.fenetre.repaint();
        this.vueAfficherActeur.getUnJtfNomActeur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherActeur.getAfficherActeurRecherche() == true) {
                String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
                String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
     
                // Effacer les lignes existantes dans le modèle
                vueAfficherActeur.getModeleTable().setRowCount(0);

                // Ajouter les lignes mises à jour au modèle de tableau
                for (Acteur unActeur : Modele.rechercherActeurParNomDynamique(nom , prenom)) {
                    Object[] rowData = {
                            String.valueOf(unActeur.getIdActeur()),
                            unActeur.getNomActeur(),
                            unActeur.getPrenomActeur()
                    };
                    vueAfficherActeur.getModeleTable().addRow(rowData);
                }
                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
                fenetre.revalidate();
                fenetre.repaint();              
            }
            }      
        });
        this.vueAfficherActeur.getUnJtfPrenomActeur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() {
                if(vueAfficherActeur.getAfficherActeurRecherche() == true) {
	                String nom = vueAfficherActeur.getUnJtfNomActeur().getText();
	                String prenom = vueAfficherActeur.getUnJtfPrenomActeur().getText();
	     
	                // Effacer les lignes existantes dans le modèle
	                vueAfficherActeur.getModeleTable().setRowCount(0);
	
	                // Ajouter les lignes mises à jour au modèle de tableau
	                for (Acteur unActeur : Modele.rechercherActeurParNomDynamique(nom , prenom)) {
	                    Object[] rowData = {
	                            String.valueOf(unActeur.getIdActeur()),
	                            unActeur.getNomActeur(),
	                            unActeur.getPrenomActeur()
	                    };
	                    vueAfficherActeur.getModeleTable().addRow(rowData);
	                }
	                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
	                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
	                fenetre.revalidate();
	                fenetre.repaint();              
	            }
            }         
        });
    }
    
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Admin est appuyé , demande de fermer le panel
		if(e.getSource() == this.vueAfficherActeur.getAfficherActeurBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fenêtre ?", "Fermeture", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture du panel
            if (confirm == JOptionPane.YES_OPTION) {
            	this.fenetre.remove(this.vueAfficherActeur.getVueAfficherActeur());
		        this.fenetre.repaint();
		        this.fenetre.revalidate();
		        new ControleurAdmin(this.fenetre);
            }
            else {
            	// L'utilisateur ne confirme pas la fermeture
            	// Ne rien faire
            }
		}
		if(e.getSource() == this.vueAfficherActeur.getAfficherActeurBtnAjouter()) {
			String nom = this.vueAfficherActeur.getUnJtfNomActeur().getText();
			String prenom = this.vueAfficherActeur.getUnJtfPrenomActeur().getText();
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
					if(Modele.acteurExiste(nom, prenom)) {
						JOptionPane.showMessageDialog(null,"L'acteur existe déjà.");
					}
					else {
						Modele.ajouterActeur(nom, prenom);
						this.fenetre.getContentPane().remove(this.vueAfficherActeur.getVueAfficherActeur());
						this.vueAfficherActeur.getUnJtfNomActeur().setText("");
						this.vueAfficherActeur.getUnJtfPrenomActeur().setText("");
						this.vueAfficherActeur.setAfficherActeurAjouter(true);
						new ControleurAfficherActeur(this.fenetre , this.vueAfficherActeur.getAfficherActeurAjouter());
						this.fenetre.repaint();
						this.fenetre.revalidate();
					}
				}
			}
		}
		if(e.getSource() == this.vueAfficherActeur.getAfficherActeurBtnSupprimer()) {
			String nom = this.vueAfficherActeur.getUnJtfNomActeur().getText();
			String prenom = this.vueAfficherActeur.getUnJtfPrenomActeur().getText();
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
					if(!Modele.acteurExiste(nom, prenom)) {
						JOptionPane.showMessageDialog(null,"L'acteur n'existe pas.");
					}
					else {
						Modele.supprimerActeur(nom, prenom);
						this.fenetre.getContentPane().remove(this.vueAfficherActeur.getVueAfficherActeur());
						this.vueAfficherActeur.getUnJtfNomActeur().setText("");
						this.vueAfficherActeur.getUnJtfPrenomActeur().setText("");
						this.vueAfficherActeur.setAfficherActeurSupprimer(true);
						new ControleurAfficherActeur(this.fenetre , this.vueAfficherActeur.getAfficherActeurSupprimer());
						this.fenetre.repaint();
						this.fenetre.revalidate();
					}
				}
			}
		}
		if(e.getSource() == this.vueAfficherActeur.getAfficherActeurBtnRechercher()) {
			if(this.vueAfficherActeur.getAfficherActeurRecherche() == true) {
				this.vueAfficherActeur.setAfficherActeurRecherche(false);
				this.vueAfficherActeur.getModeleTable().setRowCount(0);
				this.vueAfficherActeur.getUnJtfNomActeur().setText("");
				this.vueAfficherActeur.getUnJtfPrenomActeur().setText("");
				this.vueAfficherActeur.getUneRecherche().setVisible(false);
				this.vueAfficherActeur.getAfficherActeurBtnRechercher().setBackground(Color.GRAY);
				this.vueAfficherActeur.getLesBoutons().setBackground(Color.DARK_GRAY);
				this.vueAfficherActeur.getLesChamps().setBackground(Color.DARK_GRAY);
				this.vueAfficherActeur.getAfficherActeurBtnRechercher().setForeground(Color.WHITE);
                for (Acteur unActeur : Modele.getLesActeurs()) {
                    Object[] rowData = {
                            String.valueOf(unActeur.getIdActeur()),
                            unActeur.getNomActeur(),
                            unActeur.getPrenomActeur()
                    };
                    vueAfficherActeur.getModeleTable().addRow(rowData);
                }
                vueAfficherActeur.getUnJTable().setModel(vueAfficherActeur.getModeleTable());
                vueAfficherActeur.getUnJScrollPane().setViewportView(vueAfficherActeur.getUnJTable());
				this.fenetre.repaint();
				this.fenetre.revalidate();
			}
			else {
				this.vueAfficherActeur.setAfficherActeurRecherche(true);
				this.vueAfficherActeur.getAfficherActeurBtnRechercher().setBackground(Color.RED);
				this.vueAfficherActeur.getAfficherActeurBtnRechercher().setForeground(Color.BLACK);
				this.vueAfficherActeur.getUnJtfNomActeur().setText("");
				this.vueAfficherActeur.getUnJtfPrenomActeur().setText("");
				this.vueAfficherActeur.getUneRecherche().setForeground(Color.RED);
				this.vueAfficherActeur.getUneRecherche().setText("Recherche activé.");
				this.vueAfficherActeur.getUneRecherche().setVisible(true);
				this.fenetre.repaint();
				this.fenetre.revalidate();
			}
		}
		
	}

}
