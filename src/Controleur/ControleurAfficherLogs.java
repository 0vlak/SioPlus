package Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.HashMap;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Modele.Log;
import Modele.Modele;
import Vue.VueAfficherLogs;

public class ControleurAfficherLogs implements ActionListener , FocusListener {

    private JFrame fenetre;
    private VueAfficherLogs vueAfficherLogs;

    public ControleurAfficherLogs(JFrame uneFenetre) {
    	
        this.fenetre = uneFenetre;
        this.vueAfficherLogs = new VueAfficherLogs();
        this.vueAfficherLogs.getUnJtfIdUtilisateur().addFocusListener(this);
        this.vueAfficherLogs.getAfficherLogsBtnQuitter().addActionListener(this);   
        
    	HashMap<Integer, Log> logs = Modele.selectTousLesLogs();
    	
        for (Log log : logs.values()) {
            Object[] rowData = {
                    String.valueOf(log.getIdLog()),
                    log.getIdUtilisateur(),
                    log.getDateLog(),
                    log.getIpUtilisateur()
            };
            this.vueAfficherLogs.getModeleTable().addRow(rowData);
        }
        this.vueAfficherLogs.getUnJTable().setModel(this.vueAfficherLogs.getModeleTable());
        this.vueAfficherLogs.getUnJScrollPane().setViewportView(this.vueAfficherLogs.getUnJTable());
        this.fenetre.revalidate();
        this.fenetre.repaint();         
        this.fenetre.getContentPane().add(this.vueAfficherLogs.getVueAfficherLogs());
        this.fenetre.revalidate();
        this.fenetre.repaint();
        this.vueAfficherLogs.getUnJtfIdUtilisateur().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                changementNom();
            }

            public void removeUpdate(DocumentEvent e) {
                changementNom();
            }

            public void changedUpdate(DocumentEvent e) {

            }

            private void changementNom() { 
            	String id = vueAfficherLogs.getUnJtfIdUtilisateur().getText();
            	HashMap<Integer, Log> logs = Modele.rechercherLogParIPDynamique(id);
                // Effacer les lignes existantes dans le modèle
            	vueAfficherLogs.getModeleTable().setRowCount(0);
            	
                for (Log log : logs.values()) {
                    Object[] rowData = {
                            String.valueOf(log.getIdLog()),
                            log.getIdUtilisateur(),
                            log.getDateLog(),
                            log.getIpUtilisateur()
                    };
                    vueAfficherLogs.getModeleTable().addRow(rowData);
                }
                vueAfficherLogs.getUnJTable().setModel(vueAfficherLogs.getModeleTable());
                vueAfficherLogs.getUnJScrollPane().setViewportView(vueAfficherLogs.getUnJTable());
                fenetre.revalidate();
                fenetre.repaint();             
            }
            });

    }
      
	public void actionPerformed(ActionEvent e) {
		// Si le bouton Quitter du panel Admin est appuyé , demande de fermer le panel
		if(e.getSource() == this.vueAfficherLogs.getAfficherLogsBtnQuitter()) {
			int confirm = JOptionPane.showConfirmDialog(null, "\nFermer cette fenêtre ?", "Fermeture", JOptionPane.YES_NO_OPTION);     
			// Si l'utilisateur confirme la fermeture , fermeture du panel
            if (confirm == JOptionPane.YES_OPTION) {
            	this.fenetre.remove(this.vueAfficherLogs.getVueAfficherLogs());
		        this.fenetre.repaint();
		        this.fenetre.revalidate();
		        new ControleurAdmin(this.fenetre);
            }
            else {
            	// L'utilisateur ne confirme pas la fermeture
            	// Ne rien faire
            }
		}	
	}

	@Override
	public void focusGained(FocusEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void focusLost(FocusEvent e) {
		// TODO Auto-generated method stub
		
	}
}
