package com.joysistvi.s12.activity;
import java.util.Scanner;
public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);

    static boolean running = true;


    public static void main(String[] args) {
        dialUssdCode();
    }

    static void dialUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD Code!");
            return;
        }

        promptMainMenu();

    }

    static void promptMainMenu() {
        clearScreen();
        System.out.println("\n* Load Registration *");
        System.out.println("[1] Go+");
        System.out.println("[2] Go");
        System.out.println("[3] GoEXTRA");
        System.out.println("[4] UNLI 5G");
        System.out.println("[5] ALLNET");
        System.out.println("[0] Exit");
        int mainChoice = getInput("Enter a choice: ");

        switch (mainChoice) {
            case 1 -> goPlus();
            case 2 -> goPromo();
            case 3 -> GoEXTRA();
            case 4 -> unli5G();
            case 5 -> allNet();
            case 0 -> {System.out.println("Session Ended");
                running = false;}
            default -> {
                return;
            }
        }
    }

    static void goPlus() {
        clearScreen();
        System.out.println("\n*** Go+ Promos ***");
        System.out.println("[1] Go+99");
        System.out.println("[2] Go+129");
        System.out.println("[3] Go+149");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String[] promoType = new String[] {"Go+99", "Go+129", "Go+149"};
        String[] promoDetails = new String[] {
                "-> Get 2 GB of no-expiry data for all sites and apps for 99 php",
                "-> Get 3 GB of no-expiry data for all sites and apps for 149 php",
                "-> Get 8 GB of no-expiry data for all sites and apps for 249 php"
        };
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDetails[0], promoType[0]);
            case 2 -> promoDetailsMenu(promoDetails[1], promoType[1]);
            case 3 -> promoDetailsMenu(promoDetails[2], promoType[2]);
            case 4 -> promptMainMenu();
            case 0 -> {System.out.println("Your session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void goPromo() {
        clearScreen();
        System.out.println("\n*** Go Promos ***");
        System.out.println("[1] Go50");
        System.out.println("[2] Go90");
        System.out.println("[3] Go120");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String[] promoType = new String[] {"Go50", "Go90", "Go120"};
        String[] promoDetails = new String[] {
                "-> Get Unli Surfing and Allnet Texts for 3 days.",
                "-> Get Unli Surfing and Allnet Texts for 7 days.",
                "-> Get Unli Surfing and Allnet Texts for 15 days."
        };

        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDetails[0], promoType[0]);
            case 2 -> promoDetailsMenu(promoDetails[1], promoType[1]);
            case 3 -> promoDetailsMenu(promoDetails[2], promoType[2]);
            case 4 -> promptMainMenu();
            case 0 -> {System.out.println("Your session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void GoEXTRA() {
        clearScreen();
        System.out.println("\n*** GoEXTRA Promos ***");
        System.out.println("[1] GoEXTRA99");
        System.out.println("[2] GoEXTRA129");
        System.out.println("[3] GoEXTRA149");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String[] promoType = new String[] {"GoEXTRA99", "GoEXTRA129", "GoEXTRA149"};
        String[] promoDetails = new String[] {
                "-> Get 7 GB for all sites + 4 GB free 5G data (11 GB total) 7 days.",
                "-> Get 10 GB for all sites + 6 GB free 5G data (16 GB total) 15 days.",
                "-> Get 15 GB for all sites + 10 GB free 5G data (25 GB total) 30 days."
        };
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDetails[0], promoType[0]);
            case 2 -> promoDetailsMenu(promoDetails[1], promoType[1]);
            case 3 -> promoDetailsMenu(promoDetails[2], promoType[2]);
            case 4 -> promptMainMenu();
            case 0 -> {System.out.println("Your session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void unli5G() {
        clearScreen();
        System.out.println("\n*** UNLI 5G Promos ***");
        System.out.println("[1] UNLI 5G 99");
        System.out.println("[2] UNLI 5G 149");
        System.out.println("[3] UNLI 5G 199");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String[] promoType = new String[] {"UNLI5G99", "UNLI5G149", "UNLI5G199"};
        String[] promoDetails = new String[] {
                "-> Get Unlimited access to one chosen app (Facebook, TikTok, or Instagram) 7 days.",
                "-> Get Unlimited access to one chosen app (Facebook, TikTok, or Instagram) 15 days.",
                "-> Get Unlimited access to one chosen app (Facebook, TikTok, or Instagram) 30 days."
        };

        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDetails[0], promoType[0]);
            case 2 -> promoDetailsMenu(promoDetails[1], promoType[1]);
            case 3 -> promoDetailsMenu(promoDetails[2], promoType[2]);
            case 4 -> promptMainMenu();
            case 0 -> {System.out.println("Your session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void allNet() {
        clearScreen();
        System.out.println("\n*** ALLNET Promos ***");
        System.out.println("[1] ALLNET99");
        System.out.println("[2] ALLNET149");
        System.out.println("[3] ALLNET199");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String[] promoType = new String[] {"ALLNET99", "ALLNET149", "ALLNET199"};
        String[] promoDetails = new String[] {
                "-> Get 8 GB all-access data + Unli TikTok for 7 days.",
                "-> Get 15 GB all-access data + Unli TikTok for 15 days.",
                "-> Get 30 GB all-access data + Unli TikTok for 30 days.."
        };
       switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDetails[0], promoType[0]);
            case 2 -> promoDetailsMenu(promoDetails[1], promoType[1]);
            case 3 -> promoDetailsMenu(promoDetails[2], promoType[2]);
            case 4 -> promptMainMenu();
            case 0 -> {System.out.println("Your session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void promoDetailsMenu(String loadDetails, String promoType) {
        clearScreen();
        System.out.println("\n*** " + promoType + " Promo ***");
        System.out.println(loadDetails);
        System.out.println("[1] Subscribe");
        System.out.println("[2] Exit");
        int subscribeOrExit = getInput("Enter a choice: ");
        switch (subscribeOrExit) {
            case 1 -> {
                System.out.println("\nYou are now subscribed to " + promoType + " promo.");
                running = false;
            }
            case 2 -> {System.out.println("Thank you for using Globe Services!");
                running = false;}
            default -> {return;}
        }
    }


    static int getInput(String prompt) {
        while (running) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        scanner.close();
        return 0;
    }



    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
