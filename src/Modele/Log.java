package Modele;

import java.sql.Timestamp;

public class Log {
    private int idLog;
    private int idUtilisateur;
    private Timestamp dateLog;
    private String ipUtilisateur;

    public Log(int unIdLog, int unIdUtilisateur, Timestamp uneDateLog, String uneIpUtilisateur) {
        this.idLog = unIdLog;
        this.idUtilisateur = unIdUtilisateur;
        this.dateLog = uneDateLog;
        this.ipUtilisateur = uneIpUtilisateur;
    }

	public int getIdLog() {
		return idLog;
	}

	public int getIdUtilisateur() {
		return idUtilisateur;
	}

	public Timestamp getDateLog() {
		return dateLog;
	}

	public String getIpUtilisateur() {
		return ipUtilisateur;
	}

	public void setIdLog(int unIdLog) {
		this.idLog = unIdLog;
	}

	public void setIdUtilisateur(int unIdUtilisateur) {
		this.idUtilisateur = unIdUtilisateur;
	}

	public void setDateLog(Timestamp uneDateLog) {
		this.dateLog = uneDateLog;
	}

	public void setIpUtilisateur(String uneIpUtilisateur) {
		this.ipUtilisateur = uneIpUtilisateur;
	}

   
}
