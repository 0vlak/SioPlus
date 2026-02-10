package Vue;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

public class Fenetre extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JFrame uneFenetre ;
	
	public Fenetre() {
		
		this.setTitle("SIO+");
		this.setSize(1500, 850);
		this.setResizable(false);
	    this.setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
	    public void windowClosing(WindowEvent e) {
	        // Actions à effectuer lors de la fermeture de la fenêtre            
	        // Arrêter le programme
	        System.exit(0);
	    }
	});
	}
	
	public Fenetre(JFrame uneFenetre) {
		
		this.uneFenetre = uneFenetre ;
		this.uneFenetre.setResizable(false);
	    this.uneFenetre.setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
	    public void windowClosing(WindowEvent e) {
	        // Actions à effectuer lors de la fermeture de la fenêtre            
	        // Arrêter le programme
	        System.exit(0);
	    }
	});
	}


	
	
}
