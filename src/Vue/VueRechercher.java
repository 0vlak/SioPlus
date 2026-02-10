package Vue;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VueRechercher extends JPanel {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private Font mainFont;

    // Panel Recherche
    private JPanel rechercherMainPanel;
    private JPanel rechercherPanel1;
    private JPanel rechercherPanel2;
    private JPanel rechercherPanel3;
    private JTextField rechercherJtfEmail;
    private JLabel rechercherLblMessage;
    private JLabel rechercherLblEmail;
    private JButton rechercherBtnRechercher;
    private JButton rechercherBtnQuitter;

    public VueRechercher() {

        // Initialisation de la partie Recherche
        this.rechercherMainPanel = new JPanel();
        this.rechercherPanel1 = new JPanel();
        this.rechercherPanel2 = new JPanel();
        this.rechercherPanel3 = new JPanel();
        this.rechercherLblMessage = new JLabel("RECHERCHER UTILISATEUR");
        this.rechercherLblEmail = new JLabel("Email :");
        this.rechercherJtfEmail = new JTextField();
        this.rechercherBtnRechercher = new JButton("Rechercher");
        this.rechercherBtnQuitter = new JButton("Quitter");

        // Style pour Recherche
        this.rechercherPanel3.setLayout(new GridLayout(0, 1));
        this.rechercherMainPanel.setBackground(Color.DARK_GRAY);
        this.rechercherPanel1.setBackground(Color.DARK_GRAY);
        this.rechercherPanel2.setBackground(Color.DARK_GRAY);
        this.rechercherPanel3.setBackground(Color.DARK_GRAY);
        this.rechercherLblMessage.setForeground(Color.RED);
        this.rechercherLblEmail.setForeground(Color.WHITE);
        this.rechercherLblMessage.setFont(mainFont);

        // Ajout des composants pour Recherche
        this.rechercherPanel1.add(this.rechercherLblMessage);
        this.rechercherPanel2.add(this.rechercherBtnRechercher);
        this.rechercherPanel2.add(this.rechercherBtnQuitter);
        this.rechercherPanel3.add(this.rechercherPanel1);
        this.rechercherPanel3.add(this.rechercherLblEmail);
        this.rechercherPanel3.add(this.rechercherJtfEmail);
        this.rechercherPanel3.add(this.rechercherPanel2);
        this.rechercherMainPanel.add(this.rechercherPanel3);
    }

    public JPanel getVueRechercher() {
        return rechercherMainPanel;
    }

    public Font getMainFont() {
        return mainFont;
    }

    public JPanel getRechercherMainPanel() {
        return rechercherMainPanel;
    }

    public JPanel getRechercherPanel1() {
        return rechercherPanel1;
    }

    public JPanel getRechercherPanel2() {
        return rechercherPanel2;
    }

    public JPanel getRechercherPanel3() {
        return rechercherPanel3;
    }

    public JTextField getRechercherJtfEmail() {
        return rechercherJtfEmail;
    }

    public JLabel getRechercherLblMessage() {
        return rechercherLblMessage;
    }

    public JLabel getRechercherLblEmail() {
        return rechercherLblEmail;
    }

    public JButton getRechercherBtnRechercher() {
        return rechercherBtnRechercher;
    }

    public JButton getRechercherBtnQuitter() {
        return rechercherBtnQuitter;
    }
}

