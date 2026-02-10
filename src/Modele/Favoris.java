package Modele;

public class Favoris {
	
	private int idUtilisateur ;
	private int idProgramme ;
	
	public Favoris(int unIdUtilisateur , int unIdProgramme) {
		this.idUtilisateur = unIdUtilisateur ;
		this.idProgramme = unIdProgramme ;
	}

	public int getIdUtilisateur() {
		return idUtilisateur;
	}

	public void setIdUtilisateur(int idUtilisateur) {
		this.idUtilisateur = idUtilisateur;
	}

	public int getIdProgramme() {
		return idProgramme;
	}

	public void setIdProgramme(int idProgramme) {
		this.idProgramme = idProgramme;
	}
	
	
}
