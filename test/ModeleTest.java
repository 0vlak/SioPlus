import org.junit.Assert;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Modele.Modele;



class ModeleTest {
	
	
	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}
	
	@Test
	void testconnexionBD() {
		
		Assert.assertNotNull("Echec de la connexion à la base de données" ,Modele.connexionBD());

	}
	
	@Test
	void testdeconnexionBD() {
		Assert.assertNotNull("Echec de la déconnexion à la base de données" , Modele.deconnexionBD());
	}
	
	
	
	@Test
	void testisEmailValid() {
		
		// Tester si l'email ne contient pas de @ et de . 
		assert !Modele.isEmailValid("maxence") : "�chec du test (1) ";
		
		// Tester si l'email ne contient pas de .
		assert !Modele.isEmailValid("maxence@outlookfr") : "�chec du test (2) ";
		
		// Tester si l'email ne contient pas de @
		assert !Modele.isEmailValid("maxenceoutlook.fr") : "�chec du test (3) ";
		
		// Tester si l'email ne contient pas de nom de domaine
		assert !Modele.isEmailValid("maxence@.fr") : "�chec du test (4) ";
		
		// Tester si l'email ne contient pas de nom de domaine
		assert !Modele.isEmailValid("maxence@outlook.") : "�chec du test (5) ";
		
		// Tester si l'email contient deux .
		assert !Modele.isEmailValid("maxence@outlook..fr") : "�chec du test (6) ";
			
		// Tester si l'email contient deux @
		assert !Modele.isEmailValid("maxence@@outlook.fr") : "�chec du test (7) ";
				
		// Tester si l'email contient un espace
		assert !Modele.isEmailValid("maxence @outlook.fr") : "�chec du test (8) ";
		
		// Tester si l'email est valide
		assert Modele.isEmailValid("maxence@outlook.fr") : "�chec du test (9) ";
	}
		
	@Test
    void testisStrongPassword() {
		// Tester si le mot de passe � moins de 8 caract�res
        assert !Modele.isStrongPassword(null, "test") : "�chec du test (1)" ;
        
		// Tester si le mot de passe � juste que 8 caract�res
        assert !Modele.isStrongPassword(null,"testtest") : "�chec du test (2)" ;
        
		// Tester si le mot de passe � 8 caract�res , et un chiffre
        assert !Modele.isStrongPassword(null,"testtest1") : "�chec du test (3)" ;
        
		// Tester si le mot de passe � 8 caract�res , et un caract�re sp�cial
        assert !Modele.isStrongPassword(null,"testtest/") : "�chec du test (4)" ;
        
		// Tester si le mot de passe � 8 caract�res , un caract�re chiffre et un caract�re sp�cial 
        assert Modele.isStrongPassword(null,"testtest1/") : "�chec du test (5)" ;
    }
	
	@Test
    void testverifNomPrenom() {
        // Tester un cas o� les deux noms et pr�noms sont valides
        assert !Modele.verifNomPrenom("N", "P") : "�chec du test (1)";

        // Tester un cas o� le nom est valide, mais le pr�nom ne l'est pas
        assert !Modele.verifNomPrenom("NomValide", "123") : "�chec du test (2)";

        // Tester un cas o� le nom n'est pas valide, mais le pr�nom l'est
        assert !Modele.verifNomPrenom("123", "PrenomValide") : "�chec du test (3)";

        // Tester un cas o� les deux noms et pr�noms ne sont pas valides
        assert !Modele.verifNomPrenom("123", "456") : "�chec du test (4)";
              
        // Tester un cas o� les deux noms et pr�noms ont des espaces
        assert !Modele.verifNomPrenom(" Calvo ", " Maxence-Henry ") : "�chec du test (5)";
              
        // Tester un cas o� les deux noms et pr�noms ont des caract�res sp�ciaux non autoris�s
        assert !Modele.verifNomPrenom("*Maxence/", "#Calvo_") : "�chec du test (6)";
        
        // Tester un cas o� les deux noms et pr�noms ont des tirets
        assert Modele.verifNomPrenom("Calvo-Saint", "Maxence-Henry") : "�chec du test (7)";
        
        // Tester un cas o� les deux noms et pr�noms ont des accents
        assert Modele.verifNomPrenom("Jos�", "Henr�") : "�chec du test (8)";
        
        // Tester un cas o� les deux noms et pr�noms sont valides
        assert Modele.verifNomPrenom("NomValide", "PrenomValide") : "�chec du test (9)";
               
    }
	
	@Test
	void estPasVide() {
		assert Modele.estPasVide("Calvo", "Maxence", "calvomaxence@outlook.fr", "test", "test");
	}

}
