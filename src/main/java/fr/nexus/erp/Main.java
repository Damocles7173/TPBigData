package fr.nexus.erp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int userLevel = 5;

        if (!SystemBoot.checkAccess(userLevel)) {
            System.out.println("Accès refusé. Arrêt du système.");
            return;
        }

        SystemBoot.displayPipelineSteps();
        DataEngine.runPipeline();
    }
}