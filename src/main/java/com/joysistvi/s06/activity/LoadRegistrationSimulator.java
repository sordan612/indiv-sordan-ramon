package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator {

    public static void main(String[] args) {
        System.out.println("Dial *143# to access Globe Services");

        Scanner scanner = new Scanner(System.in);

        boolean ussdCodeValid = false;
//        int mainMenuCode = 0;

        String goPlus = "";
        String goPlain = "";
        String goExtra = "\n*** GoEXTRA Promos ***";
        String goUnli = "\n*** UNLI 5G Promos ***";
        String goAllnet = "\n*** ALLNET Promos ***";
        boolean userSubscribed = false;
        String typeOfPromoSubscribed = "";

        while (!ussdCodeValid) {

            System.out.print("Enter USSD Code: ");
            String guess = scanner.nextLine();

            if (guess.equals("*143#")) {
                System.out.println("\n* Load Registration *");
                System.out.println("[1] Go+");
                System.out.println("[2] Go");
                System.out.println("[3] GoEXTRA");
                System.out.println("[4] UNLI 5G");
                System.out.println("[5] ALLNET");
                System.out.print("Enter a choice: ");
                int mainMenuCode = scanner.nextInt();

                switch (mainMenuCode) {
                    case 1:
                        System.out.println("\n*** Go+ Promos ***");
                        System.out.println("[1] Go+99");
                        System.out.println("[2] Go+129");
                        System.out.println("[3] Go+149");
                        System.out.print("Enter a choice: ");
                        int promoMenusCode1 = scanner.nextInt();
                        switch (promoMenusCode1) {
                            case 1:
                                System.out.println("\n*** Go+99 ***");
                                System.out.println("-> Get 20GB of Data for 7 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails1 = scanner.nextInt();
                                switch (promoDetails1) {
                                    case 1:
                                        typeOfPromoSubscribed = "Go+99";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 2:
                                System.out.println("\n*** Go+129 ***");
                                System.out.println("-> Get 35GB of Data for 15 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails2 = scanner.nextInt();
                                switch (promoDetails2) {
                                    case 1:
                                        typeOfPromoSubscribed = "Go+129";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 3:
                                System.out.println("\n*** Go+149 ***");
                                System.out.println("-> Get 50GB of Data for 30 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails3 = scanner.nextInt();
                                switch (promoDetails3) {
                                    case 1:
                                        typeOfPromoSubscribed = "Go+149";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            default:
                                System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                return;
                        }
                    case 2:
                        System.out.println("\n*** Go Promos ***");
                        System.out.println("[1] Go50");
                        System.out.println("[2] Go90");
                        System.out.println("[3] Go120");
                        System.out.print("Enter a choice: ");
                        int promoMenusCode2 = scanner.nextInt();
                        switch (promoMenusCode2) {
                            case 1:
                                System.out.println("\n*** Go50 ***");
                                System.out.println("-> Get Unli Surfing and Allnet Texts for 3 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails1 = scanner.nextInt();
                                switch (promoDetails1) {
                                    case 1:
                                        typeOfPromoSubscribed = "Go50";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 2:
                                System.out.println("\n*** Go90 ***");
                                System.out.println("-> Get Unli Surfing and Allnet Texts for 7 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails2 = scanner.nextInt();
                                switch (promoDetails2) {
                                    case 1:
                                        typeOfPromoSubscribed = "Go90";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 3:
                                System.out.println("\n*** Go120 ***");
                                System.out.println("-> Get Unli Surfing and Allnet Texts for 15 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails3 = scanner.nextInt();
                                switch (promoDetails3) {
                                    case 1:
                                        typeOfPromoSubscribed = "Go120";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            default:
                                System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                return;
                        }
                    case 3:
                        System.out.println("\n*** GoEXTRA Promos ***");
                        System.out.println("[1] GoEXTRA99");
                        System.out.println("[2] GoEXTRA129");
                        System.out.println("[3] GoEXTRA149");
                        System.out.print("Enter a choice: ");
                        int promoMenusCode3 = scanner.nextInt();
                        switch (promoMenusCode3) {
                            case 1:
                                System.out.println("\n*** GoEXTRA99 ***");
                                System.out.println("-> Get 7 GB for all sites + 4 GB free 5G data (11 GB total) 7 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails1 = scanner.nextInt();
                                switch (promoDetails1) {
                                    case 1:
                                        typeOfPromoSubscribed = "GoEXTRA99";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 2:
                                System.out.println("\n*** GoEXTRA129 ***");
                                System.out.println("-> Get 10 GB for all sites + 6 GB free 5G data (16 GB total) 15 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails2 = scanner.nextInt();
                                switch (promoDetails2) {
                                    case 1:
                                        typeOfPromoSubscribed = "GoEXTRA129";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 3:
                                System.out.println("\n*** GoEXTRA149 ***");
                                System.out.println("-> Get 15 GB for all sites + 10 GB free 5G data (25 GB total) 30 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails3 = scanner.nextInt();
                                switch (promoDetails3) {
                                    case 1:
                                        typeOfPromoSubscribed = "GoEXTRA149";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            default:
                                System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                return;
                        }
                    case 4:
                        System.out.println("\n*** UNLI 5G Promos ***");
                        System.out.println("[1] UNLI 5G 99");
                        System.out.println("[2] UNLI 5G 149");
                        System.out.println("[3] UNLI 5G 199");
                        System.out.print("Enter a choice: ");
                        int promoMenusCode4 = scanner.nextInt();
                        switch (promoMenusCode4) {
                            case 1:
                                System.out.println("\n*** UNLI 5G 99 ***");
                                System.out.println("-> Get Unlimited access to one chosen app (Facebook, TikTok, or Instagram) 7 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails1 = scanner.nextInt();
                                switch (promoDetails1) {
                                    case 1:
                                        typeOfPromoSubscribed = "UNLI 5G 99";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 2:
                                System.out.println("\n*** UNLI 5G 149 ***");
                                System.out.println("-> Get Unlimited access to one chosen app (Facebook, TikTok, or Instagram) 15 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails2 = scanner.nextInt();
                                switch (promoDetails2) {
                                    case 1:
                                        typeOfPromoSubscribed = "UNLI 5G 149";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 3:
                                System.out.println("\n*** UNLI 5G 199 ***");
                                System.out.println("-> Get Unlimited access to one chosen app (Facebook, TikTok, or Instagram) 30 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails3 = scanner.nextInt();
                                switch (promoDetails3) {
                                    case 1:
                                        typeOfPromoSubscribed = "UNLI 5G 199";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            default:
                                System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                return;
                        }
                    case 5:
                        System.out.println("\n*** ALLNET Promos ***");
                        System.out.println("[1] ALLNET99");
                        System.out.println("[2] ALLNET149");
                        System.out.println("[3] ALLNET199");
                        System.out.print("Enter a choice: ");
                        int promoMenusCode5 = scanner.nextInt();
                        switch (promoMenusCode5) {
                            case 1:
                                System.out.println("\n*** ALLNET99 ***");
                                System.out.println("-> Get 8 GB all-access data + Unli TikTok for 7 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails1 = scanner.nextInt();
                                switch (promoDetails1) {
                                    case 1:
                                        typeOfPromoSubscribed = "ALLNET99";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 2:
                                System.out.println("\n*** ALLNET149 ***");
                                System.out.println("-> Get 15 GB all-access data + Unli TikTok for 15 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails2 = scanner.nextInt();
                                switch (promoDetails2) {
                                    case 1:
                                        typeOfPromoSubscribed = "ALLNET149";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            case 3:
                                System.out.println("\n*** ALLNET199 ***");
                                System.out.println("-> Get 30 GB all-access data + Unli TikTok for 30 days.");
                                System.out.println("[1] Subscribe");
                                System.out.println("[2] Exit");
                                System.out.print("Enter a choice: ");
                                int promoDetails3 = scanner.nextInt();
                                switch (promoDetails3) {
                                    case 1:
                                        typeOfPromoSubscribed = "ALLNET199";
                                        userSubscribed = true;
                                        ussdCodeValid = true;
                                        continue;
                                    case 2:
                                        ussdCodeValid = true;
                                        continue;
                                    default:
                                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                        return;
                                }
                            default:
                                System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                                return;
                        }
                    default:
                        System.out.println("\nInvalid Code. This session will now stop. Please try again, thank you.");
                        return;



                }

            } else {
                System.out.println("Invalid USSD Code, Please try again.");
            }
        }
        if (userSubscribed) {
            System.out.println(" > > > You are now subscribed to " + typeOfPromoSubscribed + ". < < < ");
        } else {
            System.out.println(" > > > Session ended. < < < ");
        }

        scanner.close();

    }
}
