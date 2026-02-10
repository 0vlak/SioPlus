package Modele;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class LogWriter {

    private static final String CSV_HEADER = "idLog,idUtilisateur,dateLog,ipUtilisateur";

    public static void writeLogsToCSV(HashMap<Integer ,Log> logs, String cheminFichierCSV) {
        try (FileWriter writer = new FileWriter(cheminFichierCSV)) {
            // Écrire l'en-tête CSV
            writer.append(CSV_HEADER);
            writer.append("\n");

            // Écrire chaque log dans le fichier CSV
            for (Log log : logs.values()) {
                writer.append(String.valueOf(log.getIdLog()));
                writer.append(",");
                writer.append(String.valueOf(log.getIdUtilisateur()));
                writer.append(",");
                writer.append(String.valueOf(log.getDateLog()));
                writer.append(",");
                writer.append(log.getIpUtilisateur());
                writer.append("\n");
            }

            System.out.println("Écriture des logs dans le fichier CSV réussie : " + cheminFichierCSV);
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture des logs dans le fichier CSV : " + e.getMessage());
        }
    }
}
