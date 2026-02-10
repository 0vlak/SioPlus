package Modele;

import java.util.ArrayList;

public class Programme {
	
	private int idProgramme ;
	private String nomProgramme ;
	private String anneeSortie ;
	private String description ;
	private int idActeurPrincipal ;
	private String idImage ;
	private String nomImage ;
	private String lienImage ;
	private ArrayList<String> genres;
		
	public Programme() {
		
	}
	public Programme(int unIdProgramme , String unNomProgramme , String uneAnnee , String uneDescription , int unIdActeur , String unIdImage , String unNomImage , String unLienImage) {
		this.idProgramme = unIdProgramme ;
		this.nomProgramme = unNomProgramme ;
		this.anneeSortie = uneAnnee ;
		this.description = uneDescription ;
		this.idActeurPrincipal = unIdActeur ;
		this.idImage = unIdImage ;
		this.nomImage = unNomImage ;
		this.lienImage = unLienImage ;
		
		this.genres = new ArrayList<>();
	}
	
	public int getIdProgramme() {
		return idProgramme;
	}
	public void setIdProgramme(int unIdProgramme) {
		this.idProgramme = unIdProgramme;
	}
	public String getNomProgramme() {
		return nomProgramme;
	}
	public void setNomProgramme(String unNomProgramme) {
		this.nomProgramme = unNomProgramme;
	}
	public String getAnneeSortie() {
		return anneeSortie;
	}
	public void setAnneeSortie(String uneAnnee) {
		this.anneeSortie = uneAnnee;
	}
	public int getIdActeurPrincipal() {
		return idActeurPrincipal;
	}
	public void setIdActeurPrincipal(int unIdActeur) {
		this.idActeurPrincipal = unIdActeur;
	}
		
	public String getIdImage() {
		return idImage;
	}
	public void setIdImage(String idImage) {
		this.idImage = idImage;
	}
	
	public String getNomImage() {
		return nomImage;
	}
	public String getLienImage() {
		return lienImage;
	}
	public void setNomImage(String nomImage) {
		this.nomImage = nomImage;
	}
	public void setLienImage(String lienImage) {
		this.lienImage = lienImage;
	}
		
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String afficher() {
		String rep = "" ;
		String nom = "" ;
		String anneeSortie = "" ;
		String description = "" ;
		int idActeurPrincipal = 0 ;
		String nomActeurPrincipal = "" ;
		String prenomActeurPrincipal = "";
		ArrayList<String> genresList = this.genres ;
        String genresString = String.join(", ", genresList);
		if(this.nomProgramme != null) {
			 nom = this.nomProgramme ;
		}
		if(this.anneeSortie != null) {
			 anneeSortie  = this.anneeSortie ;
		}
		if(this.description != null) {
			description = this.description ;
		}
		if(this.idActeurPrincipal != 0) {
			idActeurPrincipal = this.idActeurPrincipal ;
			nomActeurPrincipal = Modele.selectActeurById(idActeurPrincipal).getNomActeur();
			prenomActeurPrincipal = Modele.selectActeurById(idActeurPrincipal).getPrenomActeur();
		}
		int nombreSaison = Modele.getNombreSaisonsByIdProgramme(idProgramme);
		int duree = Modele.getDureeFilmByIdProgramme(this.idProgramme);
		if(duree != -1) {
			String dureeConverti = Modele.convertirDureeEnFormatHeureMinute(duree);
			 rep =  "<html>"
	                + "<style type='text/css'>"
	                + "div#test { color: red; text-align: left; font-size: 25; }"
	                + "div#description {color: white; text-align: left; font-size:12;}"
	                + "body {color: white; text-align: left; font-size:15;}"
	                + "</style>"
	                + "<body>"
	                + "<div id='test'>"
	                + "- " + nom + " -"
	                + "</div>"
	                + "Sortie en " + anneeSortie + "<br><br>"
	                + "Acteur principal : " + prenomActeurPrincipal + " " + nomActeurPrincipal + "<br><br>"
	                + "Durée du film : " + duree + "m (" + dureeConverti + ") <br><br>" 
	                + "Genres : " + genresString + "<br><br>"
	                + "<div id='description'>"
	                + description.replace("\\n", "<br>") + "<br><br>"
	                + "</div>"
	                + "</body>"
	                + "</html>";
		}
		else {
			if(idActeurPrincipal == 0) {
				rep =  "<html>"
		                + "<style type='text/css'>"
		                + "div#test { color: red; text-align: left; font-size: 25; }"
		                + "div#description {color: white; text-align: left; font-size:12;}"
		                + "body {color: white; text-align: left; font-size:15;}"
		                + "</style>"
		                + "<body>"
		                + "<div id='test'>"
		                + "- " + nom + " -"
		                + "</div>"
		                + "Sortie en " + anneeSortie + "<br><br>"               
		                + "Nombre de saisons : " + nombreSaison + "<br><br>"
		                + "Genres : " + genresString + "<br><br>"
		                + "<div id='description'>"
		                + description.replace("\\n", "<br>") + "<br><br>"
		                + "</div>"
		                + "</body>"
		                + "</html>";
			}
			else {
			rep =  "<html>"
                + "<style type='text/css'>"
                + "div#test { color: red; text-align: left; font-size: 25; }"
                + "div#description {color: white; text-align: left; font-size:12;}"
                + "body {color: white; text-align: left; font-size:15;}"
                + "</style>"
                + "<body>"
                + "<div id='test'>"
                + "- " + nom + " -"
                + "</div>"
                + "Sortie en " + anneeSortie + "<br><br>"               
                + "Acteur principal : " + prenomActeurPrincipal + " " + nomActeurPrincipal + "<br><br>"
                + "Nombre de saisons : " + nombreSaison + "<br><br>"
                + "Genres : " + genresString + "<br><br>"
                + "<div id='description'>"
                + description.replace("\\n", "<br>") + "<br><br>"
                + "</div>"
                + "</body>"
                + "</html>";
			}
		}
		return rep ;
	}
	
	public void addGenre(String unGenre) {
			this.genres.add(unGenre);
	}
	public ArrayList<String> getGenres() {
		return genres;
	}
	public void setGenres(ArrayList<String> genres) {
		this.genres = genres;
	}	
}	
