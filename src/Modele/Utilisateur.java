package Modele;
import java.util.Date;

public class Utilisateur {
	private int idUtilisateur ;
	private String nomUtilisateur ;
	private String prenomUtilisateur ;
	private Date dateNaissUtilisateur ;
	private String emailUtilisateur ;
	private String loginUtilisateur ;
	
	public Utilisateur() {
		
	}
	
	private String creerLogin() {
		
		return this.prenomUtilisateur.toLowerCase().substring(0 , 1) + this.nomUtilisateur.toLowerCase();
				
	}
	
	public Utilisateur(int unId , String unNom , String unPrenom , Date uneDate , String unEmail) {
		this.idUtilisateur = unId ;
		this.nomUtilisateur = unNom ;
		this.prenomUtilisateur = unPrenom ;
		this.dateNaissUtilisateur = uneDate ;
		this.emailUtilisateur = unEmail ;
		this.loginUtilisateur = creerLogin() ;
	}
		
	public String afficher() {
		String rep = "" ;
		if(this.idUtilisateur != 0) {
			rep = rep + "ID : " + this.idUtilisateur ;
		}
		if(this.nomUtilisateur!= null) {
			rep = rep + "\nNom : " + this.nomUtilisateur ;
		}
		if(this.prenomUtilisateur != null) {
			rep = rep + "\nPrénom : " + this.prenomUtilisateur ;
		}
		if(this.dateNaissUtilisateur != null) {
			rep = rep + "\nDate de naissance : " + this.dateNaissUtilisateur ;
		}
		if(this.emailUtilisateur != null) {
			rep = rep + "\nEmail : " + this.emailUtilisateur ;
		}
		if(this.prenomUtilisateur != null) {
			rep = rep + "\nLogin : " + this.loginUtilisateur ;
		}
		return rep ;
	}

	public int getIdUtilisateur() {
		return idUtilisateur;
	}

	public void setIdUtilisateur(int idUtilisateur) {
		this.idUtilisateur = idUtilisateur;
	}

	public String getNomUtilisateur() {
		return nomUtilisateur;
	}

	public void setNomUtilisateur(String nomUtilisateur) {
		this.nomUtilisateur = nomUtilisateur;
	}

	public String getPrenomUtilisateur() {
		return prenomUtilisateur;
	}

	public void setPrenomUtilisateur(String prenomUtilisateur) {
		this.prenomUtilisateur = prenomUtilisateur;
	}

	public Date getDateNaissUtilisateur() {
		return dateNaissUtilisateur;
	}

	public void setDateNaissUtilisateur(Date dateNaissUtilisateur) {
		this.dateNaissUtilisateur = dateNaissUtilisateur;
	}

	public String getEmailUtilisateur() {
		return emailUtilisateur;
	}

	public void setEmailUtilisateur(String emailUtilisateur) {
		this.emailUtilisateur = emailUtilisateur;
	}

	public String getLoginUtilisateur() {
		return loginUtilisateur;
	}

	public void setLoginUtilisateur(String loginUtilisateur) {
		this.loginUtilisateur = loginUtilisateur;
	}
	
	
}
