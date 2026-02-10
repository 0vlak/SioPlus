package Modele;

public class Genre {
	private int idGenre ;
	private String nomGenre ;
	
	public Genre(int unId , String unNom) {
		this.idGenre = unId ;
		this.nomGenre = unNom ;
	}

	public int getIdGenre() {
		return idGenre;
	}

	public void setIdGenre(int idGenre) {
		this.idGenre = idGenre;
	}

	public String getNomGenre() {
		return nomGenre;
	}

	public void setNomGenre(String nomGenre) {
		this.nomGenre = nomGenre;
	}
	
	
}
