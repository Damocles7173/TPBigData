package fr.nexus.erp;

public class SystemBoot {

    public static boolean checkAccess(int level) {

        if (level >= 5) {
            System.out.println("Accréditation validée.");
            return true;
        } else {
            System.out.println("Niveau d'accréditation insuffisant.");
            return false;
        }
    }

    public static void displayPipelineSteps() {

        String[] steps = {"Initialisation", "Connexion DB", "Nettoyage", "Export"};

        System.out.println("Démarrage de l'ELT :");

        for (String step : steps) {
                System.out.println("- " + step);
        }

    }

}