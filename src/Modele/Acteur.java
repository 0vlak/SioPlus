package Modele;

public class Acteur {
	
	private int idActeur ;
	private String nomActeur ;
	private String prenomActeur ;
	
	public Acteur() {
		
	}
	
	public Acteur(int unId , String unNom , String unPrenom) {
		this.idActeur = unId ;
		this.nomActeur = unNom ;
		this.prenomActeur = unPrenom ;
	}

	public int getIdActeur() {
		return idActeur;
	}

	public void setIdActeur(int unId) {
		this.idActeur = unId;
	}

	public String getNomActeur() {
		return nomActeur;
	}

	public void setNomActeur(String unNom) {
		this.nomActeur =  unNom;
	}

	public String getPrenomActeur() {
		return prenomActeur;
	}

	public void setPrenomActeur(String unPrenom) {
		this.prenomActeur = unPrenom;
	}
	
	public String afficher() {
		String rep = "";
		if(this.idActeur != 0) {
			rep = rep + "ID acteur : " + this.idActeur ;
		}
		if(this.nomActeur != null) {
			rep = rep + "\nNom de l'acteur : " + this.nomActeur ;
		}
		if(this.prenomActeur != null) {
			rep = rep + "\nPreom de l'acteur : " + this.prenomActeur ;
		}
		return rep ;
	}
	
}
