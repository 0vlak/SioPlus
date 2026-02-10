package Vue;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JToolBar;


public class VueProgramme {

    private JPanel mainProgrammePanel;
    private JPanel unPanel ;
	private JLabel labelIDProgramme ;
	private JLabel labelNomProgramme ;
	private JLabel labelAnneeSortie ;
	private JButton btnQuitter;
	
	private JMenuBar menuBar ;
	private JMenu menuProgramme ;
	private JMenu genreProgramme ;
	private JMenuItem allItem ;
	private JMenuItem favorisItem ;
	private JMenuItem filmItem ;
	private JMenuItem serieItem ;
	private JMenuItem quitterItem ;
	private JMenuItem rechercheNomItem ;
	private JMenuItem rechercheGenreItem ;	
	private JToolBar toolbar ;
	private JTextField jtfToolbar ;

	public VueProgramme() {
    	
        this.mainProgrammePanel = new JPanel();
        this.unPanel = new JPanel();
        this.labelIDProgramme = new JLabel();
        this.labelNomProgramme = new JLabel();
        this.labelAnneeSortie = new JLabel();
        this.btnQuitter = new JButton("Quitter");
        
        this.toolbar = new JToolBar();
        this.jtfToolbar = new JTextField();
        this.toolbar.add(jtfToolbar );
       
        this.menuBar = new JMenuBar();
        this.menuProgramme = new JMenu("Menu");
        this.genreProgramme = new JMenu("Genre");
        
        this.allItem = new JMenuItem("Tous les programmes");
        this.favorisItem = new JMenuItem("Vos favoris");
        this.filmItem = new JMenuItem("Tous les Films");
        this.serieItem = new JMenuItem("Toutes les Series");
        this.rechercheNomItem = new JMenuItem("Rechercher par nom");
        this.rechercheGenreItem = new JMenuItem("Rechercher par genre");
        this.quitterItem = new JMenuItem("Se déconnecter");
        
        this.menuProgramme.add(this.allItem);
        this.menuProgramme.add(this.favorisItem);
        this.menuProgramme.add(this.filmItem);
        this.menuProgramme.add(this.serieItem);
        this.menuProgramme.add(this.rechercheNomItem);
        this.menuProgramme.add(this.rechercheGenreItem);
        this.menuProgramme.add(this.quitterItem);
        this.menuBar.add(this.menuProgramme);
        
        this.mainProgrammePanel.setLayout(new GridLayout(0 , 1));
        this.mainProgrammePanel.setBackground(Color.DARK_GRAY);
        this.unPanel.setForeground(Color.WHITE);
        this.unPanel.setBackground(Color.DARK_GRAY);
        
        this.mainProgrammePanel.add(this.menuBar);

    }

	public JPanel getVueProgramme() {
		return mainProgrammePanel ;
	}


	public JPanel getUnPanel() {
		return unPanel;
	}


	public JLabel getLabelIDProgramme() {
		return labelIDProgramme;
	}


	public JLabel getLabelNomProgramme() {
		return labelNomProgramme;
	}


	public JLabel getLabelAnneeSortie() {
		return labelAnneeSortie;
	}


	public JButton getBtnQuitter() {
		return btnQuitter;
	}


	public void setMainPanel(JPanel mainPanel) {
		this.mainProgrammePanel = mainPanel;
	}


	public void setUnPanel(JPanel unPanel) {
		this.unPanel = unPanel;
	}


	public void setLabelIDProgramme(JLabel labelIDProgramme) {
		this.labelIDProgramme = labelIDProgramme;
	}


	public void setLabelNomProgramme(JLabel labelNomProgramme) {
		this.labelNomProgramme = labelNomProgramme;
	}


	public void setLabelAnneeSortie(JLabel labelAnneeSortie) {
		this.labelAnneeSortie = labelAnneeSortie;
	}


	public void setBtnQuitter(JButton btnQuitter) {
		this.btnQuitter = btnQuitter;
	}

	public JMenuBar getMenuBar() {
		return menuBar;
	}

	public JMenuItem getMenuProgramme() {
		return menuProgramme;
	}

	public JMenuItem getSerieItem() {
		return serieItem;
	}

	public void setMenuBar(JMenuBar menuBar) {
		this.menuBar = menuBar;
	}

	public void setMenuProgramme(JMenu menuProgramme) {
		this.menuProgramme = menuProgramme;
	}

	public void setSerieItem(JMenuItem serieItem) {
		this.serieItem = serieItem;
	}

	public JMenuItem getFilmItem() {
		return filmItem;
	}

	public void setFilmItem(JMenuItem filmItem) {
		this.filmItem = filmItem;
	}

	public JMenuItem getAllItem() {
		return allItem;
	}

	public void setAllItem(JMenuItem allItem) {
		this.allItem = allItem;
	}

	public JMenuItem getQuitterItem() {
		return quitterItem;
	}

	public void setQuitterItem(JMenuItem quitterItem) {
		this.quitterItem = quitterItem;
	}

	public JMenuItem getFavorisItem() {
		return favorisItem;
	}

	public void setFavorisItem(JMenuItem favorisItem) {
		this.favorisItem = favorisItem;
	}

	public JMenuItem getRechercheNomItem() {
		return rechercheNomItem;
	}

	public void setRechercheNomItem(JMenuItem rechercheItem) {
		this.rechercheNomItem = rechercheItem;
	}

	public JMenu getGenreProgramme() {
		return genreProgramme;
	}

	public void setGenreProgramme(JMenu genreProgramme) {
		this.genreProgramme = genreProgramme;
	}

	public JToolBar getToolbar() {
		return toolbar;
	}

	public void setToolbar(JToolBar toolbar) {
		this.toolbar = toolbar;
	}

	public JTextField getJtfToolbar() {
		return jtfToolbar;
	}

	public void setJtfToolbar(JTextField jtfToolbar) {
		this.jtfToolbar = jtfToolbar;
	}

	public JMenuItem getRechercheGenreItem() {
		return rechercheGenreItem;
	}

	public void setRechercheGenreItem(JMenuItem rechercheGenreItem) {
		this.rechercheGenreItem = rechercheGenreItem;
	}
	
	
				
}
